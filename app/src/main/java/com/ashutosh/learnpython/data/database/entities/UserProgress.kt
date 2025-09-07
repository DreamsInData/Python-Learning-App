package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_progress")
data class UserProgress(
    @PrimaryKey
    val id: String,
    val userId: String = "default_user", // For future multi-user support
    val chapterId: String? = null,
    val lessonId: String? = null,
    val quizId: String? = null,
    val challengeId: String? = null,
    val type: String, // CHAPTER, LESSON, QUIZ, CHALLENGE
    val status: String, // NOT_STARTED, IN_PROGRESS, COMPLETED
    val score: Int = 0,
    val timeSpent: Long = 0, // in milliseconds
    val completedAt: Long? = null,
    val lastAccessedAt: Long = System.currentTimeMillis(),
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
