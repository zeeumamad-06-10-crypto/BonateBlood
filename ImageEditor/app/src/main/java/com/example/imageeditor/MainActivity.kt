package com.example.imageeditor

import android.content.Context
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.asAndroidBitmap
import androidx.compose.ui.graphics.asImageBitmap
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.imageeditor.ui.MaskPainter
import com.example.imageeditor.utils.ApiConstants
import com.example.imageeditor.utils.ImageUtils
import kotlinx.coroutines.launch
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.RequestBody.Companion.asRequestBody
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.scalars.ScalarsConverterFactory
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Query
import retrofit2.Response
import okhttp3.logging.HttpLoggingInterceptor
import java.io.File

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ImageEditorScreen()
        }
    }
}

// Retrofit API for Google AI Studio
interface GoogleAiApi {
    @Multipart
    @POST("v1beta2/images:edit")
    suspend fun editImage(
        @Query("key") apiKey: String,
        @Part image: MultipartBody.Part,
        @Part mask: MultipartBody.Part?,
        @Part("prompt") prompt: RequestBody
    ): Response<okhttp3.ResponseBody>
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImageEditorScreen() {
    val context = LocalContext.current
    var selectedImageBitmap by remember { mutableStateOf<ImageBitmap?>(null) }
    var maskBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var prompt by remember { mutableStateOf("") }
    var editedImageBitmap by remember { mutableStateOf<Bitmap?>(null) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val coroutineScope = rememberCoroutineScope()
    val scrollState = rememberScrollState()

    val pickImageLauncher =
        rememberLauncherForActivityResult(ActivityResultContracts.GetContent()) { uri: Uri? ->
            uri?.let {
                val bitmap = uriToBitmap(context, it)
                selectedImageBitmap = bitmap?.asImageBitmap()
                editedImageBitmap = null
                errorMessage = null
            }
        }

    // Retrofit setup - moved to remember for better performance
    val apiService = remember {
        val logging = HttpLoggingInterceptor().apply { level = HttpLoggingInterceptor.Level.BODY }
        val client = OkHttpClient.Builder().addInterceptor(logging).build()
        val retrofit = Retrofit.Builder()
            .baseUrl(ApiConstants.BASE_URL)
            .client(client)
            .addConverterFactory(ScalarsConverterFactory.create())
            .build()
        retrofit.create(GoogleAiApi::class.java)
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(scrollState)
    ) {
        // Header
        Text(
            text = "AI Image Editor",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.fillMaxWidth(),
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Pick Image Button
        Button(
            onClick = { pickImageLauncher.launch("image/*") },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Pick Image")
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Selected Image with Mask Painter
        selectedImageBitmap?.let { bitmap ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp),
                    contentAlignment = Alignment.Center
                ) {
                    MaskPainter(
                        imageBitmap = bitmap,
                        onMaskChanged = { maskBitmap = it }
                    )
                }
            }
        } ?: run {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No image selected",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Prompt Input
        OutlinedTextField(
            value = prompt,
            onValueChange = { 
                prompt = it
                errorMessage = null
            },
            label = { Text("Prompt for AI edit") },
            placeholder = { Text("e.g., make the sky more blue") },
            modifier = Modifier.fillMaxWidth(),
            maxLines = 3,
            enabled = !isLoading && selectedImageBitmap != null
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Error Message
        errorMessage?.let { error ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.errorContainer
                )
            ) {
                Text(
                    text = error,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                    modifier = Modifier.padding(16.dp),
                    style = MaterialTheme.typography.bodyMedium
                )
            }
            Spacer(modifier = Modifier.height(8.dp))
        }

        // Apply AI Edit Button
        Button(
            onClick = {
                println("Apply AI Edit button clicked")
                selectedImageBitmap?.let { bitmap ->
                    if (prompt.isNotBlank()) {
                        println("Starting AI edit with prompt: $prompt")
                        isLoading = true
                        errorMessage = null
                        coroutineScope.launch {
                            try {
                                println("Making API call...")
                                // Convert selected image to file
                                val imageFile = ImageUtils.bitmapToFile(
                                    context,
                                    bitmap.asAndroidBitmap(),
                                    "upload.png"
                                )
                                val imagePart = MultipartBody.Part.createFormData(
                                    "image",
                                    imageFile.name,
                                    imageFile.asRequestBody("image/png".toMediaType())
                                )

                                val maskPart = maskBitmap?.let {
                                    val maskFile = ImageUtils.bitmapToFile(context, it, "mask.png")
                                    MultipartBody.Part.createFormData(
                                        "mask",
                                        maskFile.name,
                                        maskFile.asRequestBody("image/png".toMediaType())
                                    )
                                }

                                val promptPart = prompt.toRequestBody("text/plain".toMediaType())

                                println("API Key: ${ApiConstants.GOOGLE_API_KEY.take(10)}...")
                                println("Image file size: ${imageFile.length()} bytes")
                                println("Mask: ${if (maskPart != null) "provided" else "not provided"}")
                                println("Prompt: $prompt")

                                val response = apiService.editImage(
                                    apiKey = ApiConstants.GOOGLE_API_KEY,
                                    image = imagePart,
                                    mask = maskPart,
                                    prompt = promptPart
                                )
                                
                                println("Response code: ${response.code()}")
                                println("Response message: ${response.message()}")

                                if (response.isSuccessful) {
                                    response.body()?.byteStream()?.let { stream ->
                                        editedImageBitmap = BitmapFactory.decodeStream(stream)
                                        errorMessage = null
                                    } ?: run {
                                        errorMessage = "Failed to decode response image"
                                    }
                                } else {
                                    // Read error body for detailed error message
                                    val errorBody = response.errorBody()?.string()
                                    val errorMsg = if (errorBody.isNullOrEmpty()) {
                                        "Error: ${response.code()} - ${response.message()}"
                                    } else {
                                        "Error ${response.code()}: $errorBody"
                                    }
                                    errorMessage = errorMsg
                                    println("API Error: $errorMsg")
                                }
                            } catch (e: Exception) {
                                errorMessage = "Error: ${e.message ?: "Unknown error occurred"}"
                                e.printStackTrace()
                            } finally {
                                isLoading = false
                            }
                        }
                    } else {
                        errorMessage = "Please enter a prompt"
                    }
                }
            },
            modifier = Modifier.fillMaxWidth(),
            enabled = !isLoading && selectedImageBitmap != null && prompt.isNotBlank()
        ) {
            if (isLoading) {
                CircularProgressIndicator(
                    modifier = Modifier.size(20.dp),
                    color = MaterialTheme.colorScheme.onPrimary
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text("Processing...")
            } else {
                Text("Apply AI Edit")
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Edited Image Result
        editedImageBitmap?.let { bitmap ->
            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
            ) {
                Column(modifier = Modifier.padding(8.dp)) {
                    Text(
                        text = "Edited Image",
                        style = MaterialTheme.typography.titleMedium,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )
                    Image(
                        bitmap = bitmap.asImageBitmap(),
                        contentDescription = "Edited image",
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(400.dp)
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { ImageUtils.saveBitmapToGallery(context, bitmap) },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("Save Edited Image")
                    }
                }
            }
        }
    }
}

// Helper function
fun uriToBitmap(context: Context, uri: Uri): Bitmap? {
    return context.contentResolver.openInputStream(uri)?.use {
        BitmapFactory.decodeStream(it)
    }
}
