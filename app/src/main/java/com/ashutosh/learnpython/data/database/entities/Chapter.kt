package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "chapters")
data class Chapter(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val difficulty: String, // BEGINNER, INTERMEDIATE, ADVANCED
    val estimatedDuration: Int, // in minutes
    val iconUrl: String?,
    val order: Int,
    val isLocked: Boolean = false,
    val prerequisites: List<String> = emptyList(), // List of chapter IDs
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)
