package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "doubt_items")
data class DoubtItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val subject: String,
    val topic: String,
    val question: String,
    val solutionExplanation: String = "",
    val isResolved: Boolean = false,
    val askedBy: String = "Aarav Sharma",
    val answeredBy: String = "Teacher Jyoti",
    val timestamp: Long = System.currentTimeMillis()
)
