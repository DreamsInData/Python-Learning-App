package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "badges")
data class Badge(
    @PrimaryKey
    val id: String,
    val name: String,
    val description: String,
    val iconUrl: String?,
    val color: String, // Hex color code
    val category: String, // LEARNING, CODING, QUIZ, STREAK
    val requirement: Int, // Number needed to unlock
    val currentProgress: Int = 0,
    val isEarned: Boolean = false,
    val earnedAt: Long? = null,
    val order: Int,
    val createdAt: Long = System.currentTimeMillis()
)
