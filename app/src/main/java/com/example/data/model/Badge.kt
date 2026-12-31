package com.example.data.model

data class AchievementBadge(
    val id: String,
    val title: String,
    val description: String,
    val iconEmoji: String,
    val requiredProgress: Int,
    val currentProgress: Int,
    val isUnlocked: Boolean,
    val category: String // "GAMES", "TUITION", "STREAK", "KNOWLEDGE"
)
