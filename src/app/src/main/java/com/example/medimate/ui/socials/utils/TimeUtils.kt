package com.example.medimate.ui.socials.utils

fun timeAgoString(timeMillis: Long): String {
    val now = System.currentTimeMillis()
    val diff = now - timeMillis
    
    return when {
        diff < 60_000 -> "Just now"
        diff < 3600_000 -> "${diff / 60_000}m ago"
        diff < 86400_000 -> "${diff / 3600_000}h ago"
        else -> "${diff / 86400_000}d ago"
    }
} 