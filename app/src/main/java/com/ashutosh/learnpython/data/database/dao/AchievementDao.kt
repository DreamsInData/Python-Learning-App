package com.ashutosh.learnpython.data.database.dao

import androidx.room.*
import com.ashutosh.learnpython.data.database.entities.Achievement
import com.ashutosh.learnpython.data.database.entities.UserAchievement
import com.ashutosh.learnpython.data.database.entities.LeaderboardEntry
import com.ashutosh.learnpython.data.database.entities.UserProgress
import kotlinx.coroutines.flow.Flow

@Dao
interface AchievementDao {
    
    @Query("SELECT * FROM achievements ORDER BY `order` ASC")
    fun getAllAchievements(): Flow<List<Achievement>>
    
    @Query("SELECT * FROM achievements WHERE id = :achievementId")
    suspend fun getAchievementById(achievementId: String): Achievement?
    
    @Query("SELECT * FROM achievements WHERE type = :type")
    fun getAchievementsByType(type: String): Flow<List<Achievement>>
    
    @Query("SELECT * FROM achievements WHERE isUnlocked = 1 ORDER BY unlockedAt DESC")
    fun getUnlockedAchievements(): Flow<List<Achievement>>
    
    @Query("SELECT * FROM achievements WHERE isUnlocked = 0 ORDER BY `order` ASC")
    fun getLockedAchievements(): Flow<List<Achievement>>
    
    @Query("SELECT * FROM achievements WHERE rarity = :rarity")
    fun getAchievementsByRarity(rarity: String): Flow<List<Achievement>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAchievement(achievement: Achievement)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAchievements(achievements: List<Achievement>)
    
    @Update
    suspend fun updateAchievement(achievement: Achievement)
    
    @Delete
    suspend fun deleteAchievement(achievement: Achievement)
    
    @Query("UPDATE achievements SET isUnlocked = 1, unlockedAt = :unlockedAt WHERE id = :achievementId")
    suspend fun unlockAchievement(achievementId: String, unlockedAt: Long = System.currentTimeMillis())
    
    @Query("SELECT COUNT(*) FROM achievements WHERE isUnlocked = 1")
    suspend fun getUnlockedAchievementCount(): Int
    
    @Query("SELECT COUNT(*) FROM achievements")
    suspend fun getTotalAchievementCount(): Int
    
    @Query("SELECT SUM(points) FROM achievements WHERE isUnlocked = 1")
    suspend fun getTotalPointsEarned(): Int
    
    @Query("SELECT * FROM user_achievements WHERE achievementId = :achievementId")
    suspend fun getUserAchievementById(achievementId: String): UserAchievement?
    
    @Query("SELECT * FROM user_achievements ORDER BY unlockedAt DESC")
    fun getUserAchievements(): Flow<List<UserAchievement>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUserAchievement(userAchievement: UserAchievement)
    
    @Query("SELECT * FROM leaderboard ORDER BY totalXp DESC LIMIT 50")
    fun getLeaderboard(): Flow<List<LeaderboardEntry>>
    
    @Query("SELECT * FROM user_progress WHERE userId = :userId")
    suspend fun getUserProgressById(userId: String): UserProgress?
    
    suspend fun getUserProgress(): UserProgress? = getUserProgressById("default")
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun updateUserProgress(userProgress: UserProgress)
}
