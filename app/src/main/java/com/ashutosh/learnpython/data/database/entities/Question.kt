package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "questions",
    foreignKeys = [
        ForeignKey(
            entity = Quiz::class,
            parentColumns = ["id"],
            childColumns = ["quizId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Question(
    @PrimaryKey
    val id: String,
    val quizId: String,
    val questionText: String,
    val type: String, // MULTIPLE_CHOICE, TRUE_FALSE, CODE_OUTPUT, FILL_BLANK
    val codeSnippet: String? = null,
    val explanation: String,
    val points: Int = 1,
    val order: Int,
    val createdAt: Long = System.currentTimeMillis()
)
