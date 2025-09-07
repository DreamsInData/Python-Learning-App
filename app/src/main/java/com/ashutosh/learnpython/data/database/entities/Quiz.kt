package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "quizzes",
    foreignKeys = [
        ForeignKey(
            entity = Chapter::class,
            parentColumns = ["id"],
            childColumns = ["chapterId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Quiz(
    @PrimaryKey
    val id: String,
    val chapterId: String,
    val title: String,
    val description: String,
    val totalQuestions: Int,
    val passingScore: Int, // percentage
    val timeLimit: Int? = null, // in minutes, null for unlimited
    val difficulty: String, // EASY, MEDIUM, HARD
    val isCompleted: Boolean = false,
    val bestScore: Int = 0,
    val attempts: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
