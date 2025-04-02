package com.example.medimate.ui.chat

import android.util.Log  // ############################# Added import for logging #############################
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.medimate.BuildConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class ChatMessage(
    val content: String,
    val isFromUser: Boolean,
    val pharmacyInfo: PharmacyInfo? = null
)

data class PharmacyInfo(
    val name: String,
    val phone: String,
    val closingTime: String
)

class ChatViewModel : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private val _quickReplies = MutableStateFlow<List<String>>(emptyList())
    val quickReplies: StateFlow<List<String>> = _quickReplies.asStateFlow()

    private val _inputText = MutableStateFlow("")
    val inputText: StateFlow<String> = _inputText.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        // Initial greeting from "system" or "assistant" role
        val initialMessage = ChatMessage(
            content = "Hello, I'm Medibot! 👋 I'm your personal health assistant. How can I help you?",
            isFromUser = false
        )
        _messages.value = listOf(initialMessage)

        // Example quick replies
        _quickReplies.value = listOf(
            "Track my medication schedule",
            "Where is the nearest pharmacy?"
        )
    }

    fun updateInputText(text: String) {
        _inputText.value = text
    }

    fun sendMessage(content: String) {
        // Add user message
        val userMessage = ChatMessage(
            content = content,
            isFromUser = true
        )
        _messages.value = _messages.value + userMessage

        // Clear input and any quick replies
        _inputText.value = ""
        _quickReplies.value = emptyList()

        // Call OpenAI to respond
        viewModelScope.launch {
            _isLoading.value = true
            val botResponse = callOpenAiApi()
            _isLoading.value = false

            if (botResponse != null) {
                // Add assistant message
                val assistantMessage = ChatMessage(
                    content = botResponse,
                    isFromUser = false
                )
                _messages.value = _messages.value + assistantMessage
            } else {
                // Fallback if error
                val errorMessage = ChatMessage(
                    content = "Sorry, I'm having trouble right now. Please try again later.",
                    isFromUser = false
                )
                _messages.value = _messages.value + errorMessage
            }
        }
    }

    /**
     * Convert the conversation into OpenAI's format and call the API.
     */
    private suspend fun callOpenAiApi(): String? {
        // Build a list of messages in OpenAI's required format
        val openAiMessages = mutableListOf<OpenAiMessage>()

        // Optionally, add a system message at the start
        openAiMessages.add(
            OpenAiMessage(
                role = "system",
                content = "You are a helpful medical assistant named Medibot. Answer user questions helpfully but concisely."
            )
        )

        // Convert each ChatMessage to OpenAI's message format
        for (msg in _messages.value) {
            val role = if (msg.isFromUser) "user" else "assistant"
            openAiMessages.add(OpenAiMessage(role, msg.content))
        }

        // Build the request body
        val requestBody = OpenAiChatRequest(
            model = "gpt-3.5-turbo",
            messages = openAiMessages,
            temperature = 0.7
        )

        val apiKey = BuildConfig.OPENAI_API_KEY
        Log.d("ChatViewModel", "API Key length: ${apiKey.length}")
        Log.d("ChatViewModel", "API Key starts with: ${apiKey.take(4)}...")
        
        if (apiKey.isEmpty()) {
            Log.e("ChatViewModel", "OpenAI API key is empty!")
            return "Configuration error: API key is not set."
        }

        if (!apiKey.startsWith("sk-")) {
            Log.e("ChatViewModel", "OpenAI API key does not start with 'sk-'")
            return "Configuration error: Invalid API key format."
        }

        // Call the API
        val result = OpenAiApi.getChatCompletion(requestBody, apiKey)
        return when {
            result.data != null -> result.data.choices.firstOrNull()?.message?.content
            result.error != null -> result.error
            else -> "An unexpected error occurred."
        }
    }
}
