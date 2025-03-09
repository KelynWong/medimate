package com.example.medimate.ui.chat

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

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
        // Initial bot greeting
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

        // Decide how to respond (for now, no OpenAI calls)
        if (content.contains("pharmacy", ignoreCase = true)) {
            handlePharmacyQuery()
        } else {
            handleDefaultResponse()
        }
    }

    private fun handlePharmacyQuery() {
        _isLoading.value = true
        // Simulate a bot response
        val botResponse = ChatMessage(
            content = "I've got you covered! Here it is:",
            isFromUser = false,
            pharmacyInfo = PharmacyInfo(
                name = "Guardian Health & Beauty, ION Orchard",
                phone = "6884 5956",
                closingTime = "10:00pm"
            )
        )
        _messages.value = _messages.value + botResponse
        _isLoading.value = false
    }

    private fun handleDefaultResponse() {
        _isLoading.value = true
        // Generic fallback
        val botResponse = ChatMessage(
            content = "Thanks for your message! I'm here to help.",
            isFromUser = false
        )
        _messages.value = _messages.value + botResponse
        _isLoading.value = false
    }
}
