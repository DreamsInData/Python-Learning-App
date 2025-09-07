package com.ashutosh.learnpython.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_achievements")
data class UserAchievement(
    @PrimaryKey
    val id: String,
    val achievementId: String,
    val userId: String = "default",
    val isUnlocked: Boolean = false,
    val progress: Int = 0,
    val unlockedAt: Long? = null,
    val notified: Boolean = false
)
