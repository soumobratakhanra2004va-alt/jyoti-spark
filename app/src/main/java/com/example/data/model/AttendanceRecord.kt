package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "attendance_records")
data class AttendanceRecord(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val dateString: String, // e.g. "2026-09-26"
    val dayOfWeek: String, // e.g. "Saturday"
    val batchName: String,
    val status: String, // "PRESENT", "ABSENT", "LATE", "EXCUSED"
    val topicCovered: String = "Algebraic Expressions & Identities",
    val remarks: String = "Excellent participation in quiz!"
)
