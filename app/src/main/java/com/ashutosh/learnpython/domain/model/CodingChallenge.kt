package com.ashutosh.learnpython.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "coding_challenges")
data class CodingChallenge(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val difficulty: String, // BEGINNER, INTERMEDIATE, ADVANCED
    val category: String,
    val template: String, // Starting code template
    val solution: String, // Reference solution
    val hints: List<String>,
    val testCases: List<TestCase>,
    val timeLimit: Int, // in seconds
    val memoryLimit: Int, // in MB
    val xpReward: Int,
    val isCompleted: Boolean = false,
    val completedAt: Long? = null,
    val createdAt: Long = System.currentTimeMillis()
)

data class TestCase(
    val id: String,
    val input: String,
    val expectedOutput: String,
    val isHidden: Boolean = false // Some test cases might be hidden from user
)
