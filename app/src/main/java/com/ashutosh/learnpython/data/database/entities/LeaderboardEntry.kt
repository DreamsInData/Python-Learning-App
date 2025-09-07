package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "leaderboard")
data class LeaderboardEntry(
    @PrimaryKey
    val userId: String,
    val username: String,
    val avatarUrl: String?,
    val totalXp: Int,
    val level: Int,
    val achievementCount: Int,
    val currentStreak: Int,
    val rank: Int = 0,
    val updatedAt: Long = System.currentTimeMillis()
)
