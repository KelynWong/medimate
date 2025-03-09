package com.example.medimate.ui.chat

import com.aallam.openai.api.chat.ChatCompletionRequest
import com.aallam.openai.api.chat.ChatMessage
import com.aallam.openai.api.model.ModelId
import com.aallam.openai.client.OpenAI
import com.aallam.openai.client.OpenAIConfig

class OpenAIRepository {

    private val apiKey = BuildConfig.OPENAI_API_KEY

    private val openAI = OpenAI(
        config = OpenAIConfig(
            token = apiKey
        )
    )

    suspend fun getChatCompletion(messages: List<ChatMessage>): String {
        val chatCompletionRequest = ChatCompletionRequest(
            model = ModelId("gpt-4o"),
            messages = messages
        )

        val completion = openAI.chatCompletion(chatCompletionRequest)
        return completion.choices.first().message.content ?: "I'm not sure how to respond to that."
    }
}

