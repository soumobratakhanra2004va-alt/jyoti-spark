package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "student_profile")
data class StudentProfile(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 1,
    val name: String = "Aarav Sharma",
    val grade: String = "Class 8",
    val avatarEmoji: String = "🚀",
    val sparkCoins: Int = 340,
    val streakDays: Int = 6,
    val lastActiveDate: String = "2026-09-26",
    val totalGamesPlayed: Int = 18,
    val homeworkDoneCount: Int = 12
)
