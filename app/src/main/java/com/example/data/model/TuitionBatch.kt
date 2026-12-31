package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tuition_batches")
data class TuitionBatch(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String,
    val subject: String,
    val gradeTarget: String,
    val timing: String,
    val daysOfWeek: String, // e.g. "Mon, Wed, Fri"
    val roomOrBatchCode: String,
    val teacherName: String,
    val currentTopic: String,
    val studentCount: Int = 15
)
