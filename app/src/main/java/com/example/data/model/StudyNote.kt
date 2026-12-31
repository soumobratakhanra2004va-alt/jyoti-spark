package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "study_notes")
data class StudyNote(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val subject: String,
    val category: String, // "Formulas", "Rules", "CheatSheet", "Summary"
    val content: String,
    val keyPoints: String, // pipe separated key takeaway points
    val isBookmarked: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)
