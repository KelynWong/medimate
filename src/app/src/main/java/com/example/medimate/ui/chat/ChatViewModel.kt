package com.example.medimate.ui.chat

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.medimate.BuildConfig
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

data class ChatMessage(
    val content: String,
    val isFromUser: Boolean,
    val pharmacyInfo: PharmacyInfo? = null,
    val type: MessageType = MessageType.TEXT,
    val timestamp: String? = null,
    val isTyping: Boolean = false
)

enum class MessageType {
    TEXT,
    LOCATION,
    MEDICAL_ADVICE,
    ERROR,
    PHARMACY_INFO,
    SCHEDULE,
    TYPING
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

    private val _isTyping = MutableStateFlow(false)
    val isTyping: StateFlow<Boolean> = _isTyping.asStateFlow()

    private val formatter = DateTimeFormatter.ofPattern("EEE h:mm a")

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
        val currentTime = LocalDateTime.now().format(formatter)
        val initialMessage = ChatMessage(
            content = "Hello, I'm Medibot! 👋 I'm your personal health assistant. How can I help you?",
            isFromUser = false,
            timestamp = currentTime
        )
        _messages.value = listOf(initialMessage)

        _quickReplies.value = listOf(
            "Track my medication schedule",
            "Where is the nearest pharmacy?",
            "Set a medication reminder",
            "Find health tips"
        )
    }

    fun updateInputText(text: String) {
        _inputText.value = text
    }

    private fun getCurrentTimestamp(): String {
        return LocalDateTime.now().format(formatter)
    }

    private fun showTypingIndicator() {
        _isTyping.value = true
        val typingMessage = ChatMessage(
            content = "Typing...",
            isFromUser = false,
            type = MessageType.TYPING,
            isTyping = true
        )
        _messages.value = _messages.value + typingMessage
    }

    private fun removeTypingIndicator() {
        _isTyping.value = false
        _messages.value = _messages.value.filterNot { it.isTyping }
    }

    fun sendMessage(content: String) {
        if (content.isBlank()) return

        val currentTime = getCurrentTimestamp()
        val userMessage = ChatMessage(
            content = content,
            isFromUser = true,
            timestamp = currentTime
        )
        _messages.value = _messages.value + userMessage
        _inputText.value = ""

        // Show typing indicator
        showTypingIndicator()

        when {
            content.lowercase().contains("pharmacy") -> {
                handlePharmacyQuery()
            }
            content.lowercase().contains("schedule") || content.lowercase().contains("reminder") -> {
                handleScheduleQuery(content)
            }
            containsMedicalAdviceQuery(content) -> {
                handleMedicalAdviceQuery()
            }
            else -> {
                // Call OpenAI for other queries
                viewModelScope.launch {
                    val botResponse = callOpenAiApi()
                    removeTypingIndicator()
                    
                    if (botResponse != null) {
                        val assistantMessage = ChatMessage(
                            content = botResponse,
                            isFromUser = false,
                            timestamp = getCurrentTimestamp()
                        )
                        _messages.value = _messages.value + assistantMessage
                    }
                }
            }
        }
    }

    private fun handleMedicalAdviceQuery() {
        removeTypingIndicator()
        val responseMessage = ChatMessage(
            content = healthResources,
            isFromUser = false,
            type = MessageType.MEDICAL_ADVICE,
            timestamp = getCurrentTimestamp()
        )
        _messages.value = _messages.value + responseMessage
    }

    private fun handleScheduleQuery(query: String) {
        removeTypingIndicator()
        val response = """
            I can help you manage your medication schedule. Would you like to:
            
            1. Set up a new medication reminder
            2. View your current schedule
            3. Get medication adherence tips
            
            Just tap one of the options or type your preference.
        """.trimIndent()

        val scheduleMessage = ChatMessage(
            content = response,
            isFromUser = false,
            type = MessageType.SCHEDULE,
            timestamp = getCurrentTimestamp()
        )
        _messages.value = _messages.value + scheduleMessage

        _quickReplies.value = listOf(
            "Set up new reminder",
            "View schedule",
            "Get adherence tips"
        )
    }

    private fun handlePharmacyQuery() {
        removeTypingIndicator()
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
            timestamp = getCurrentTimestamp()
        )

        _messages.value = _messages.value + responseMessage
    }

    private fun containsMedicalAdviceQuery(text: String): Boolean {
        return medicalKeywords.any { keyword ->
            text.lowercase().contains(keyword.lowercase())
        }
    }

    private suspend fun callOpenAiApi(): String? {
        val openAiMessages = mutableListOf<OpenAiMessage>()

        openAiMessages.add(
            OpenAiMessage(
                role = "system",
                content = """
                    You are Medibot, a friendly and helpful healthcare assistant. Your responses should be:
                    1. Concise and clear
                    2. Empathetic and supportive
                    3. Focused on general wellness and lifestyle
                    4. Always defer medical questions to healthcare professionals
                    5. Use emojis occasionally to be more engaging
                """.trimIndent()
            )
        )

        for (msg in _messages.value.filterNot { it.isTyping }) {
            val role = if (msg.isFromUser) "user" else "assistant"
            openAiMessages.add(OpenAiMessage(role, msg.content))
        }

        val requestBody = OpenAiChatRequest(
            model = "gpt-4-mini",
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
