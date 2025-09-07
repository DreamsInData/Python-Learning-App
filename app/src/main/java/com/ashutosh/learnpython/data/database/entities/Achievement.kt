package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "achievements")
data class Achievement(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val type: String, // PROGRESS, SCORE, STREAK, CHALLENGE, TIME
    val rarity: String, // COMMON, RARE, EPIC, LEGENDARY
    val points: Int,
    val iconRes: String,
    val isUnlocked: Boolean = false,
    val unlockedAt: Long? = null,
    val order: Int = 0,
    val requirement: String, // JSON string of requirements
    val progress: Int = 0,
    val target: Int = 1
)
