package com.example.viewmodel.api.model

data class GeminiRequest(
    val contents: List<ContentItem>
)

data class ContentItem(
    val parts: List<Part>
)

data class Part(
    val text: String
)
data class AIResponse(
    val candidates: List<Candidate>
)

data class Candidate(
    val content: List<ContentItem>
)




