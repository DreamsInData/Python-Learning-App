package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "lessons",
    foreignKeys = [
        ForeignKey(
            entity = Chapter::class,
            parentColumns = ["id"],
            childColumns = ["chapterId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Lesson(
    @PrimaryKey
    val id: String,
    val chapterId: String,
    val title: String,
    val content: String, // Markdown content
    val type: String, // TEXT, VIDEO, INTERACTIVE, CODE_EXAMPLE
    val order: Int,
    val estimatedDuration: Int, // in minutes
    val codeExamples: List<String> = emptyList(),
    val keyPoints: List<String> = emptyList(),
    val isCompleted: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
