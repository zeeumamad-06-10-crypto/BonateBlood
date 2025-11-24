package com.example.viewmodel.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.State
import com.example.viewmodel.api.ApiClient
import com.example.viewmodel.api.model.AIResponse
import com.example.viewmodel.api.model.ContentItem
import com.example.viewmodel.api.model.GeminiRequest
import com.example.viewmodel.api.model.Part
import kotlinx.coroutines.launch

class AIViewModel : ViewModel() {

    private val _response = mutableStateOf("")
    val response: State<String> = _response

    fun sendMessage(userMessage: String) {
        viewModelScope.launch {
            try {
                // Build the GeminiRequest
                val request = GeminiRequest(
                    contents = listOf(
                        ContentItem(parts = listOf(Part(text = userMessage)))
                    )
                )

                // Call the API
                val result: AIResponse = ApiClient.service.generateText(request)

                // Get first candidate text
                val responseText = result.candidates.firstOrNull()
                    ?.content?.firstOrNull()
                    ?.parts?.firstOrNull()?.text ?: "No response"

                _response.value = responseText

            } catch (e: Exception) {
                _response.value = "Error: ${e.message}"
            }
        }
    }

}
