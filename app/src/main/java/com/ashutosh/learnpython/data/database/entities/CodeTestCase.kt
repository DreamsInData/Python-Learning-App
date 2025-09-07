package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.ForeignKey

@Entity(
    tableName = "code_test_cases",
    foreignKeys = [
        ForeignKey(
            entity = CodeChallenge::class,
            parentColumns = ["id"],
            childColumns = ["challengeId"],
            onDelete = ForeignKey.CASCADE
        )
    ]
)
data class CodeTestCase(
    @PrimaryKey
    val id: String,
    val challengeId: String,
    val input: String,
    val expectedOutput: String,
    val isHidden: Boolean = false, // Hidden test cases for validation
    val description: String? = null,
    val order: Int,
    val createdAt: Long = System.currentTimeMillis()
)
