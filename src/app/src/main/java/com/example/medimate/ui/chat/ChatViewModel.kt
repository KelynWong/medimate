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
    val id: String = java.util.UUID.randomUUID().toString(),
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

        _isLoading.value = true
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

        // Process all messages through OpenAI with appropriate context
        viewModelScope.launch {
            val messageType = when {
                content.lowercase().contains("pharmacy") -> MessageType.PHARMACY_INFO
                content.lowercase().contains("schedule") || content.lowercase().contains("reminder") -> MessageType.SCHEDULE
                containsMedicalAdviceQuery(content) -> MessageType.MEDICAL_ADVICE
                else -> MessageType.TEXT
            }

            val systemPrompt = when (messageType) {
                MessageType.PHARMACY_INFO -> """
                    You are Medibot, a healthcare assistant. For pharmacy-related queries:
                    1. Provide information about nearby pharmacies and their services
                    2. Help users locate pharmacies based on their needs
                    3. Provide information about opening hours and prescription requirements
                    4. Be friendly and helpful while providing accurate information
                """.trimIndent()

                MessageType.SCHEDULE -> """
                    You are Medibot, a healthcare assistant. For medication schedules and reminders:
                    1. Help users set up and manage their medication schedules
                    2. Provide personalized medication adherence strategies
                    3. Offer practical tips for medication management
                    4. Guide users through the reminder setup process
                    5. Be friendly and helpful while ensuring medication safety
                """.trimIndent()

                MessageType.MEDICAL_ADVICE -> """
                    You are Medibot, a healthcare assistant. For medical queries:
                    1. Provide evidence-based health information
                    2. Guide users to appropriate healthcare resources
                    3. Share reliable wellness information from WHO, CDC, and other reputable sources
                    4. Recommend consulting healthcare professionals when needed
                    5. Be empathetic while maintaining professional standards
                """.trimIndent()

                else -> """
                    You are Medibot, a friendly and helpful healthcare assistant. Your responses should be:
                    1. Clear and actionable
                    2. Empathetic and supportive
                    3. Focused on personalized health management
                    4. Professional and evidence-based
                    5. Use appropriate formatting for emphasis (*bold* for important points)
                    6. Use emojis occasionally to be engaging
                """.trimIndent()
            }

            val botResponse = callOpenAiApi(systemPrompt)
            removeTypingIndicator()
            _isLoading.value = false
            
            if (botResponse != null) {
                val assistantMessage = ChatMessage(
                    content = botResponse,
                    isFromUser = false,
                    timestamp = getCurrentTimestamp(),
                    type = messageType
                )
                _messages.value = _messages.value + assistantMessage

                // Update quick replies based on context
                updateQuickReplies(messageType)
            }
        }
    }

    private fun updateQuickReplies(messageType: MessageType) {
        _quickReplies.value = when (messageType) {
            MessageType.PHARMACY_INFO -> listOf(
                "What are pharmacy opening hours?",
                "Do I need a prescription?",
                "Find 24-hour pharmacies",
                "Back to main menu"
            )
            MessageType.SCHEDULE -> listOf(
                "How to track medications?",
                "Tips for medication adherence",
                "Set up medication alerts",
                "Back to main menu"
            )
            MessageType.MEDICAL_ADVICE -> listOf(
                "Find health resources",
                "Contact healthcare provider",
                "General wellness tips",
                "Back to main menu"
            )
            else -> listOf(
                "Track my medication schedule",
                "Where is the nearest pharmacy?",
                "Set a medication reminder",
                "Find health tips"
            )
        }
    }

    private fun containsMedicalAdviceQuery(text: String): Boolean {
        return medicalKeywords.any { keyword ->
            text.lowercase().contains(keyword.lowercase())
        }
    }

    private suspend fun callOpenAiApi(systemPrompt: String): String? {
        val openAiMessages = mutableListOf<OpenAiMessage>()

        // Add system prompt
        openAiMessages.add(OpenAiMessage(role = "system", content = systemPrompt))

        // Add conversation history
        for (msg in _messages.value.filterNot { it.isTyping }) {
            val role = if (msg.isFromUser) "user" else "assistant"
            openAiMessages.add(OpenAiMessage(role, msg.content))
        }

        val requestBody = OpenAiChatRequest(
            model = "gpt-4o-mini",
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
