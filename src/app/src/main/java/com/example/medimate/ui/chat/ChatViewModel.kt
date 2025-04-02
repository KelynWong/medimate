package com.example.medimate.ui.chat

import android.util.Log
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
    val pharmacyInfo: PharmacyInfo? = null,
    val type: MessageType = MessageType.TEXT,
    val timestamp: String? = null
)

enum class MessageType {
    TEXT,
    LOCATION,
    MEDICAL_ADVICE,
    ERROR,
    PHARMACY_INFO
}

data class PharmacyInfo(
    val name: String,
    val phone: String,
    val closingTime: String,
    val latitude: Double? = null,
    val longitude: Double? = null,
    val categories: List<String> = listOf()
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

    private val medicalKeywords = listOf(
        "symptoms", "diagnosis", "treatment", "medicine", "prescription", "disease",
        "pain", "doctor", "medical", "health", "condition", "sick", "illness",
        "medication", "drug", "cure", "therapy", "healing", "remedy"
    )

    private val healthResources = """
        Please consult a healthcare professional for medical advice. Here are some reliable resources:
        
        1. WHO Health Topics: https://www.who.int/health-topics
        2. MedlinePlus: https://medlineplus.gov
        3. CDC Health Information: https://www.cdc.gov/health
        4. NHS Health A-Z: https://www.nhs.uk/conditions
        
        Remember: Online information is not a substitute for professional medical advice.
    """.trimIndent()

    init {
        // Initial greeting from "system" or "assistant" role
        val initialMessage = ChatMessage(
            content = "Hello, I'm Medibot! 👋 I'm your personal health assistant. How can I help you?",
            isFromUser = false,
            timestamp = "Wed 8:21 AM"
        )
        _messages.value = listOf(initialMessage)

        // Initial quick replies
        _quickReplies.value = listOf(
            "Track my medication schedule",
            "Where is the nearest pharmacy?"
        )
    }

    fun updateInputText(text: String) {
        _inputText.value = text
    }

    private fun containsMedicalAdviceQuery(text: String): Boolean {
        return medicalKeywords.any { keyword ->
            text.lowercase().contains(keyword.lowercase())
        }
    }

    fun sendMessage(content: String) {
        // Add user message
        val userMessage = ChatMessage(
            content = content,
            isFromUser = true,
            timestamp = "Wed 8:21 AM"  // You should implement proper timestamp generation
        )
        _messages.value = _messages.value + userMessage

        // Clear input
        _inputText.value = ""

        // Handle pharmacy-related queries
        if (content.lowercase().contains("pharmacy")) {
            handlePharmacyQuery()
            return
        }

        // Call OpenAI for other queries
        viewModelScope.launch {
            _isLoading.value = true
            val botResponse = callOpenAiApi()
            _isLoading.value = false

            if (botResponse != null) {
                val assistantMessage = ChatMessage(
                    content = botResponse,
                    isFromUser = false,
                    timestamp = "Wed 8:21 AM"  // You should implement proper timestamp generation
                )
                _messages.value = _messages.value + assistantMessage
            }
        }
    }

    private fun handlePharmacyQuery() {
        val pharmacyInfo = PharmacyInfo(
            name = "Guardian Health & Beauty, ION Orchard",
            phone = "6884 5956",
            closingTime = "10:00pm",
            categories = listOf("Health", "Nutrition")
        )

        val responseMessage = ChatMessage(
            content = "I've got you covered! Here it is:",
            isFromUser = false,
            pharmacyInfo = pharmacyInfo,
            type = MessageType.PHARMACY_INFO,
            timestamp = "Wed 8:21 AM"
        )

        _messages.value = _messages.value + responseMessage
    }

    private suspend fun callOpenAiApi(): String? {
        val openAiMessages = mutableListOf<OpenAiMessage>()

        openAiMessages.add(
            OpenAiMessage(
                role = "system",
                content = "You are a helpful medical assistant named Medibot. Answer user questions helpfully but concisely."
            )
        )

        for (msg in _messages.value) {
            val role = if (msg.isFromUser) "user" else "assistant"
            openAiMessages.add(OpenAiMessage(role, msg.content))
        }

        val requestBody = OpenAiChatRequest(
            model = "gpt-4",  // Updated to GPT-4
            messages = openAiMessages,
            temperature = 0.7
        )

        val apiKey = BuildConfig.OPENAI_API_KEY
        if (apiKey.isEmpty() || !apiKey.startsWith("sk-")) {
            return "Configuration error: Invalid API key"
        }

        val result = OpenAiApi.getChatCompletion(requestBody, apiKey)
        return when {
            result.data != null -> result.data.choices.firstOrNull()?.message?.content
            result.error != null -> result.error
            else -> "An unexpected error occurred."
        }
    }
}
