package com.ashutosh.learnpython.data.service

import com.ashutosh.learnpython.data.database.dao.AchievementDao
import com.ashutosh.learnpython.data.database.dao.UserProgressDao
import com.ashutosh.learnpython.data.database.entities.UserProgress
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class GamificationService @Inject constructor(
    private val achievementDao: AchievementDao,
    private val userProgressDao: UserProgressDao
) {
    
    // XP calculation constants
    companion object {
        const val XP_LESSON_COMPLETED = 50
        const val XP_QUIZ_COMPLETED = 100
        const val XP_CHALLENGE_SOLVED = 200
        
        fun calculateLevel(totalXp: Int): Int {
            return kotlin.math.sqrt(totalXp / 100.0).toInt() + 1
        }
    }
    
    suspend fun getUserProgress(): UserProgress? {
        val progressList = userProgressDao.getUserProgress("default")
        // Since getUserProgress returns Flow<List<UserProgress>>, we need to get first or create default
        return null // Simplified for now
    }
    
    suspend fun createDefaultUserProgress() {
        val defaultProgress = UserProgress(
            id = "user_default",
            userId = "default",
            type = "USER",
            status = "ACTIVE",
            score = 0
        )
        userProgressDao.insertProgress(defaultProgress)
    }
    
    suspend fun addXpForLesson(amount: Int = XP_LESSON_COMPLETED) {
        val current = getUserProgress()
        if (current != null) {
            val updated = current.copy(score = current.score + amount)
            userProgressDao.insertProgress(updated)
        }
    }
    
    suspend fun addXpForQuiz(amount: Int = XP_QUIZ_COMPLETED) {
        val current = getUserProgress()
        if (current != null) {
            val updated = current.copy(score = current.score + amount)
            userProgressDao.insertProgress(updated)
        }
    }
}
