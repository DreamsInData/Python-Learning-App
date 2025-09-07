package com.ashutosh.learnpython.domain.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "achievements")
data class Achievement(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val iconUrl: String,
    val category: AchievementCategory,
    val rarity: AchievementRarity,
    val xpReward: Int,
    val badgeUrl: String?,
    val requirements: AchievementRequirements,
    val isUnlocked: Boolean = false,
    val unlockedAt: Long? = null,
    val progress: Int = 0,
    val maxProgress: Int = 1
)

enum class AchievementCategory {
    LEARNING,
    PRACTICE,
    QUIZ,
    STREAK,
    CHALLENGE,
    SOCIAL,
    MILESTONE
}

enum class AchievementRarity {
    COMMON,
    RARE,
    EPIC,
    LEGENDARY
}

data class AchievementRequirements(
    val type: RequirementType,
    val target: Int,
    val metadata: Map<String, String> = emptyMap()
)

enum class RequirementType {
    COMPLETE_LESSONS,
    COMPLETE_QUIZZES,
    SOLVE_CHALLENGES,
    STUDY_STREAK_DAYS,
    SCORE_PERCENTAGE,
    TIME_SPENT_MINUTES,
    PERFECT_QUIZ_STREAK,
    INTERVIEW_QUESTIONS_SOLVED,
    CODE_LINES_WRITTEN,
    MODULES_COMPLETED
}

// User progress tracking
@Entity(tableName = "user_progress")
data class UserProgress(
    @PrimaryKey
    val userId: String = "default",
    val totalXp: Int = 0,
    val level: Int = 1,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val lastStudyDate: Long? = null,
    val lessonsCompleted: Int = 0,
    val quizzesCompleted: Int = 0,
    val challengesSolved: Int = 0,
    val interviewQuestionsSolved: Int = 0,
    val totalStudyTimeMinutes: Long = 0,
    val perfectQuizStreak: Int = 0,
    val codeLinesPracticed: Long = 0,
    val achievementsUnlocked: Int = 0,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis()
)

// Achievement progress tracking
@Entity(tableName = "user_achievements")
data class UserAchievement(
    @PrimaryKey
    val id: String,
    val achievementId: String,
    val isUnlocked: Boolean = false,
    val progress: Int = 0,
    val unlockedAt: Long? = null,
    val notified: Boolean = false
)

// Leaderboard entry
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

// Badge system
@Entity(tableName = "badges")
data class Badge(
    @PrimaryKey
    val id: String,
    val title: String,
    val description: String,
    val iconUrl: String,
    val rarity: AchievementRarity,
    val category: String,
    val isCollected: Boolean = false,
    val collectedAt: Long? = null
)
