package com.example.medimate.ui.chat

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OpenAiChatRequest(
    @SerialName("model")
    val model: String,
    @SerialName("messages")
    val messages: List<OpenAiMessage>,
    @SerialName("temperature")
    val temperature: Double = 0.7
)

@Serializable
data class OpenAiMessage(
    @SerialName("role")
    val role: String, // "system", "user", or "assistant"
    @SerialName("content")
    val content: String
)

@Serializable
data class OpenAiChatResponse(
    @SerialName("choices")
    val choices: List<OpenAiChoice> = emptyList()
)

@Serializable
data class OpenAiChoice(
    @SerialName("message")
    val message: OpenAiMessage? = null
)
