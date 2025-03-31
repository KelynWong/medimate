package com.example.medimate.network

// Ensure these imports are present:
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import com.example.medimate.ui.chat.OpenAiChatRequest
import com.example.medimate.ui.chat.OpenAiChatResponse
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

object OpenAiApi {
    private val client = OkHttpClient()

    // We configure JSON to ignore unknown keys in responses
    private val json = Json {
        ignoreUnknownKeys = true
    }

    // ############## PLACE YOUR OPENAI API KEY IN local.properties ##############
    // e.g. OPENAI_API_KEY="sk-..."
    // Then it becomes BuildConfig.OPENAI_API_KEY
    // ############## DO NOT CHECK IN REAL KEYS! ##############

    suspend fun getChatCompletion(requestBody: OpenAiChatRequest, apiKey: String): OpenAiChatResponse? {
        return withContext(Dispatchers.IO) {
            val mediaType = "application/json; charset=utf-8".toMediaType()
            val jsonString = json.encodeToString(requestBody)
            val body = jsonString.toRequestBody(mediaType)

            val request = Request.Builder()
                .url("https://api.openai.com/v1/chat/completions")
                .header("Content-Type", "application/json")
                .header("Authorization", "Bearer $apiKey")
                .post(body)
                .build()

            val response = client.newCall(request).execute()
            if (response.isSuccessful) {
                response.body?.string()?.let { jsonStringResponse ->
                    json.decodeFromString<OpenAiChatResponse>(jsonStringResponse)
                }
            } else {
                null
            }
        }
    }
}
