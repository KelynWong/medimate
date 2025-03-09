package com.example.medimate.ui.chat

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.aallam.openai.api.chat.ChatCompletionRequest
import com.aallam.openai.api.chat.ChatMessage as OpenAIChatMessage
import com.aallam.openai.api.chat.ChatRole
import com.aallam.openai.api.model.ModelId
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ChatViewModel : ViewModel() {

    private val _messages = MutableStateFlow<List<ChatMessage>>(emptyList())
    val messages: StateFlow<List<ChatMessage>> = _messages.asStateFlow()

    private val _quickReplies = MutableStateFlow<List<String>>(emptyList())
    val quickReplies: StateFlow<List<String>> = _quickReplies.asStateFlow()

    private val _inputText = MutableStateFlow("")
    val inputText: StateFlow<String> = _inputText.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val openAIRepository = OpenAIRepository()

    private val conversationHistory = mutableListOf<OpenAIChatMessage>()

    init {
        val initialMessage = ChatMessage(
            content = "Hello, I'm Medibot! 👋 I'm your personal health assistant. How can I help you?",
            isFromUser = false
        )

        _messages.value = listOf(initialMessage)

        conversationHistory.add(
            OpenAIChatMessage(
                role = ChatRole.System,
                content = "You are Medibot, a helpful medical assistant chatbot. Provide concise, accurate health information. For pharmacy queries, include specific details. Always maintain a friendly, professional tone. Never provide dangerous medical advice and recommend consulting a doctor for serious issues."
            )
        )

        conversationHistory.add(
            OpenAIChatMessage(
                role = ChatRole.Assistant,
                content = initialMessage.content
            )
        )

        _quickReplies.value = listOf(
            "Track my medication schedule",
            "Where is the nearest pharmacy?"
        )
    }

    fun updateInputText(text: String) {
        _inputText.value = text
    }

    fun sendMessage(content: String) {
        val userMessage = ChatMessage(
            content = content,
            isFromUser = true
        )

        _messages.value = _messages.value + userMessage
        _inputText.value = ""
        _quickReplies.value = emptyList()

        conversationHistory.add(
            OpenAIChatMessage(
                role = ChatRole.User,
                content = content
            )
        )

        if (content.contains("pharmacy", ignoreCase = true)) {
            handlePharmacyQuery()
        } else {
            getResponseFromOpenAI()
        }
    }

    private fun handlePharmacyQuery() {
        viewModelScope.launch {
            _isLoading.value = true

            try {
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

                conversationHistory.add(
                    OpenAIChatMessage(
                        role = ChatRole.Assistant,
                        content = botResponse.content
                    )
                )
            } catch (e: Exception) {
                handleError(e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun getResponseFromOpenAI() {
        viewModelScope.launch {
            _isLoading.value = true

            try {
                val response = openAIRepository.getChatCompletion(conversationHistory)

                val botResponse = ChatMessage(
                    content = response,
                    isFromUser = false
                )

                _messages.value = _messages.value + botResponse

                conversationHistory.add(
                    OpenAIChatMessage(
                        role = ChatRole.Assistant,
                        content = response
                    )
                )

                if (response.contains("medication", ignoreCase = true) ||
                    response.contains("how can I help", ignoreCase = true)) {
                    _quickReplies.value = listOf(
                        "I need help with my medication",
                        "Find a doctor near me"
                    )
                }
            } catch (e: Exception) {
                handleError(e)
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun handleError(e: Exception) {
        val errorMessage = ChatMessage(
            content = "Sorry, I encountered an error. Please try again later.",
            isFromUser = false
        )
        _messages.value = _messages.value + errorMessage
    }
}

