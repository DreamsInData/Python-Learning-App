package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "options",
    foreignKeys = [
        ForeignKey(
            entity = Question::class,
            parentColumns = ["id"],
            childColumns = ["questionId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Option(
    @PrimaryKey
    val id: String,
    val questionId: String,
    val optionText: String,
    val isCorrect: Boolean,
    val order: Int,
    val explanation: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
