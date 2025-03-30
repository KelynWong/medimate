package com.example.medimate.ui.chat

import kotlinx.serialization.Serializable

@Serializable
data class OpenAiChatRequest(
    val model: String = "gpt-3.5-turbo",
    val messages: List<OpenAiMessage>,
    val temperature: Double = 0.7
)

@Serializable
data class OpenAiMessage(
    val role: String, // "system", "user", or "assistant"
    val content: String
)

@Serializable
data class OpenAiChatResponse(
    val choices: List<OpenAiChoice> = emptyList()
)

@Serializable
data class OpenAiChoice(
    val message: OpenAiMessage? = null
)
