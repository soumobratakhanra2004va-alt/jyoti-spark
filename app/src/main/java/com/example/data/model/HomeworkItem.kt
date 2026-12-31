package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "homework_items")
data class HomeworkItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val title: String,
    val subject: String,
    val description: String,
    val dueDate: String,
    val isCompleted: Boolean = false,
    val sparkReward: Int = 50,
    val teacherName: String = "Mrs. Jyoti Sen",
    val completedAt: Long? = null
)
