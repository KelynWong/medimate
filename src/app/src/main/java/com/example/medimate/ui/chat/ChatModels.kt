package com.example.medimate.ui.chat

/**
 * Represents a message in the chat
 */
data class ChatMessage(
    val content: String,
    val isFromUser: Boolean,
    val pharmacyInfo: PharmacyInfo? = null
)

/**
 * Represents pharmacy information to be displayed in a card
 */
data class PharmacyInfo(
    val name: String,
    val phone: String,
    val closingTime: String
)

