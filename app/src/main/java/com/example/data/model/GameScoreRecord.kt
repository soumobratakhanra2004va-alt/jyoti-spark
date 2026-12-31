package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "game_scores")
data class GameScoreRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val gameType: String, // "MATH_RUSH", "WORD_SPARK", "SCIENCE_LAB", "MEMORY_SPARK"
    val score: Int,
    val accuracy: Int, // percentage 0-100
    val maxStreak: Int,
    val stars: Int, // 1 to 3 stars
    val sparkCoinsEarned: Int,
    val timestamp: Long = System.currentTimeMillis()
)
