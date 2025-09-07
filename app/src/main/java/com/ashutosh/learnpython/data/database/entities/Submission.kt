package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "submissions",
    foreignKeys = [
        ForeignKey(
            entity = CodeChallenge::class,
            parentColumns = ["id"],
            childColumns = ["challengeId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class Submission(
    @PrimaryKey
    val id: String,
    val challengeId: String,
    val userId: String = "default_user",
    val code: String,
    val status: String, // PENDING, RUNNING, PASSED, FAILED, ERROR
    val output: String? = null,
    val errorMessage: String? = null,
    val executionTime: Long = 0, // in milliseconds
    val testCasesPassed: Int = 0,
    val totalTestCases: Int = 0,
    val score: Int = 0,
    val submittedAt: Long = System.currentTimeMillis()
)
