package com.example.viewmodel.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory



object ApiClient {
    // Base URL for Google Generative Language API
    private const val BASE_URL = " https://generativelanguage.googleapis.com/"



    // Retrofit instance
    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    // Service instance for your AI API
    val service: GoogleAIService = retrofit.create(GoogleAIService::class.java)
}

