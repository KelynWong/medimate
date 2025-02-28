package com.example.medimate.ui.chat

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ChatViewModel : ViewModel() {

    // Messages in the chat
    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    // Quick reply suggestions
    private val _quickReplies = MutableStateFlow<List<String>>(emptyList())
    val quickReplies: StateFlow<List<String>> = _quickReplies.asStateFlow()

    init {
        // Initialize with sample data to match the screenshot
        val initialMessages = listOf(
            ChatMessage(
                content = "Hello, I'm Medibot! 👋 I'm your personal health assistant. How can I help you?",
                isFromUser = false
            )
        )

        _messages.value = initialMessages

        // Set initial quick replies
        _quickReplies.value = listOf(
            "Track my medication schedule",
            "Where is the nearest pharmacy?"
        )
    }

    fun sendMessage(content: String) {
        // Add user message
        val userMessage = ChatMessage(
            content = content,
            isFromUser = true
        )
        _messages.value = _messages.value + userMessage

        // Clear quick replies when user sends a message
        _quickReplies.value = emptyList()

        // Process the message and generate a response
        processUserMessage(content)
    }

    private fun processUserMessage(content: String) {
        // This is a simple implementation to match the screenshot
        // In a real app, you would have more sophisticated logic or API calls

        when {
            content.contains("pharmacy", ignoreCase = true) -> {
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
            }
            content.contains("medication", ignoreCase = true) -> {
                val botResponse = ChatMessage(
                    content = "I definitely can! Can you please describe the name of your medication and what you're taking it for?",
                    isFromUser = false
                )
                _messages.value = _messages.value + botResponse
            }
            else -> {
                val botResponse = ChatMessage(
                    content = "How can I assist you with your health needs today?",
                    isFromUser = false
                )
                _messages.value = _messages.value + botResponse

                // Provide new quick replies
                _quickReplies.value = listOf(
                    "I need help with my medication",
                    "Find a doctor near me"
                )
            }
        }
    }
}

