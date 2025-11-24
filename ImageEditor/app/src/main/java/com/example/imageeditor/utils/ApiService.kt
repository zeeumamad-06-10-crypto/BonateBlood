package com.example.imageeditor.utils

import okhttp3.MultipartBody
import okhttp3.RequestBody
import okhttp3.ResponseBody
import retrofit2.Response
import retrofit2.http.Multipart
import retrofit2.http.POST
import retrofit2.http.Part

interface ApiService {
    @Multipart
    @POST("http://YOUR_BACKEND_IP:3000/edit-image")
    suspend fun editImage(
        @Part image: MultipartBody.Part,
        @Part mask: MultipartBody.Part?,
        @Part("prompt") prompt: RequestBody
    ): Response<ResponseBody>
}
