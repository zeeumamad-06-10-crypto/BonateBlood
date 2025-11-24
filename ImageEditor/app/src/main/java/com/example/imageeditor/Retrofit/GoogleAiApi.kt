import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part
import retrofit2.http.Header

interface GoogleAiApi {
    @Multipart
    @POST("v1beta2/images:edit")
    suspend fun editImage(
        @Header("Authorization") apiKey: String,
        @Part image: MultipartBody.Part,
        @Part mask: MultipartBody.Part?,
        @Part("prompt") prompt: RequestBody
    ): Response<ResponseBody>   // <-- Retrofit Response
}
