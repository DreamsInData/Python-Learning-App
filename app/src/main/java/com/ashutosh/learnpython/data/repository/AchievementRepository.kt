package com.ashutosh.learnpython.data.repository

import com.ashutosh.learnpython.data.database.dao.AchievementDao
import com.ashutosh.learnpython.data.database.entities.Achievement
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class AchievementRepository @Inject constructor(
    private val achievementDao: AchievementDao
) {
    
    fun getAllAchievements(): Flow<List<Achievement>> = achievementDao.getAllAchievements()
    
    suspend fun getAchievementById(achievementId: String): Achievement? = 
        achievementDao.getAchievementById(achievementId)
    
    fun getAchievementsByType(type: String): Flow<List<Achievement>> = 
        achievementDao.getAchievementsByType(type)
    
    fun getUnlockedAchievements(): Flow<List<Achievement>> = 
        achievementDao.getUnlockedAchievements()
    
    fun getLockedAchievements(): Flow<List<Achievement>> = 
        achievementDao.getLockedAchievements()
    
    fun getAchievementsByRarity(rarity: String): Flow<List<Achievement>> = 
        achievementDao.getAchievementsByRarity(rarity)
    
    suspend fun insertAchievement(achievement: Achievement) = 
        achievementDao.insertAchievement(achievement)
    
    suspend fun insertAchievements(achievements: List<Achievement>) = 
        achievementDao.insertAchievements(achievements)
    
    suspend fun unlockAchievement(achievementId: String) = 
        achievementDao.unlockAchievement(achievementId)
    
    suspend fun getUnlockedAchievementCount(): Int = 
        achievementDao.getUnlockedAchievementCount()
    
    suspend fun getTotalAchievementCount(): Int = 
        achievementDao.getTotalAchievementCount()
    
    suspend fun getTotalPointsEarned(): Int = 
        achievementDao.getTotalPointsEarned() ?: 0
    
    suspend fun checkAndUnlockAchievements(
        completedItems: Int,
        totalTimeSpent: Long,
        averageScore: Double,
        streakDays: Int = 0
    ) {
        // Check for progress-based achievements
        if (completedItems >= 10) {
            unlockAchievement("achievement_first_10")
        }
        if (completedItems >= 50) {
            unlockAchievement("achievement_half_century")
        }
        
        // Check for score-based achievements
        if (averageScore >= 90.0) {
            unlockAchievement("achievement_high_scorer")
        }
        
        // Check for time-based achievements
        val hoursSpent = totalTimeSpent / (1000 * 60 * 60)
        if (hoursSpent >= 10) {
            unlockAchievement("achievement_dedicated_learner")
        }
        
        // Check for streak-based achievements
        if (streakDays >= 7) {
            unlockAchievement("achievement_week_streak")
        }
    }
}
