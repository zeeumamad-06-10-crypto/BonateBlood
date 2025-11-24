package com.example.viewmodel.api

import com.example.viewmodel.api.model.AIResponse
import com.example.viewmodel.api.model.GeminiRequest
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface GoogleAIService {
    @Headers(
        "Authorization: Bearer AIzaSyCIRMd3QNNDmj2sIdzznoMc4Ef7OmIjORE",
        "Content-Type: application/json"
    )
    @POST("v1beta/projects/76598246705/models/gemini-2.5-flash:generateContent")
    suspend fun generateText(@Body request: GeminiRequest): AIResponse
}

