package com.ashutosh.learnpython.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "interview_categories")
data class InterviewCategory(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val type: String,
    val difficulty: String,
    val questionCount: Int,
    val iconUrl: String? = null,
    val color: String? = null
)

@Entity(tableName = "interview_questions")
data class InterviewQuestion(
    @PrimaryKey
    val id: String,
    val question: String,
    val answer: String,
    val category: String,
    val difficulty: String,
    val tags: List<String>,
    val codeExample: String? = null,
    val timeEstimate: Int = 5, // in minutes
    val isBookmarked: Boolean = false,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
