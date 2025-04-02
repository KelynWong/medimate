package com.example.medimate.ui.chat

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import kotlinx.serialization.decodeFromString
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import kotlinx.serialization.json.JsonObject
import kotlinx.serialization.json.jsonObject
import kotlinx.serialization.json.jsonPrimitive
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody

data class ApiResult<T>(
    val data: T? = null,
    val error: String? = null
)

object OpenAiApi {
    private val client = OkHttpClient()
    private const val TAG = "OpenAiApi"

    // We configure JSON to ignore unknown keys in responses
    private val json = Json {
        ignoreUnknownKeys = true
        prettyPrint = true  // Makes the JSON more readable in logs
    }

    // ############## PLACE YOUR OPENAI API KEY IN local.properties ##############
    // e.g. OPENAI_API_KEY="sk-..."
    // Then it becomes BuildConfig.OPENAI_API_KEY
    // ############## DO NOT CHECK IN REAL KEYS! ##############

    suspend fun getChatCompletion(requestBody: OpenAiChatRequest, apiKey: String): ApiResult<OpenAiChatResponse> {
        return withContext(Dispatchers.IO) {
            try {
                val mediaType = "application/json; charset=utf-8".toMediaType()
                val jsonString = json.encodeToString(requestBody)
                Log.d(TAG, "Request JSON: $jsonString")
                val body = jsonString.toRequestBody(mediaType)

                val request = Request.Builder()
                    .url("https://api.openai.com/v1/chat/completions")
                    .header("Content-Type", "application/json")
                    .header("Authorization", "Bearer $apiKey")
                    .post(body)
                    .build()

                Log.d(TAG, "Making API request with key length: ${apiKey.length}")
                Log.d(TAG, "Request URL: ${request.url}")
                Log.d(TAG, "Request headers: ${request.headers}")
                
                val response = client.newCall(request).execute()
                
                if (response.isSuccessful) {
                    response.body?.string()?.let { jsonStringResponse ->
                        Log.d(TAG, "Received successful response: $jsonStringResponse")
                        ApiResult(data = json.decodeFromString(jsonStringResponse))
                    } ?: ApiResult(error = "Empty response body")
                } else {
                    val errorBody = response.body?.string()
                    Log.e(TAG, "API call failed with code: ${response.code}")
                    Log.e(TAG, "Error body: $errorBody")
                    Log.e(TAG, "Response headers: ${response.headers}")
                    
                    val errorMessage = when (response.code) {
                        429 -> "API quota exceeded. Please try again later or contact support."
                        401 -> "Invalid API key. Please check your configuration."
                        400 -> "Invalid request. Please try again."
                        else -> "An error occurred: ${response.code}"
                    }
                    
                    ApiResult(error = errorMessage)
                }
            } catch (e: Exception) {
                Log.e(TAG, "Exception during API call", e)
                ApiResult(error = "Network error: ${e.message}")
            }
        }
    }
}
