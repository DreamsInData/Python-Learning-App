package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "code_challenges",
    foreignKeys = [
        ForeignKey(
            entity = Chapter::class,
            parentColumns = ["id"],
            childColumns = ["chapterId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class CodeChallenge(
    @PrimaryKey
    val id: String,
    val chapterId: String,
    val title: String,
    val description: String,
    val difficulty: String, // EASY, MEDIUM, HARD
    val starterCode: String,
    val solution: String,
    val hints: List<String> = emptyList(),
    val tags: List<String> = emptyList(),
    val estimatedTime: Int, // in minutes
    val points: Int = 10,
    val isCompleted: Boolean = false,
    val bestScore: Int = 0,
    val attempts: Int = 0,
    val successRate: Int = 0, // Success rate percentage
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
