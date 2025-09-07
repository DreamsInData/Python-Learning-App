package com.ashutosh.learnpython.data.database.dao

import androidx.room.*
import com.ashutosh.learnpython.data.database.entities.UserProgress
import kotlinx.coroutines.flow.Flow

@Dao
interface UserProgressDao {
    
    @Query("SELECT * FROM user_progress WHERE userId = :userId")
    fun getUserProgress(userId: String = "default_user"): Flow<List<UserProgress>>
    
    @Query("SELECT * FROM user_progress WHERE userId = :userId AND type = :type")
    fun getUserProgressByType(userId: String = "default_user", type: String): Flow<List<UserProgress>>
    
    @Query("SELECT * FROM user_progress WHERE userId = :userId AND chapterId = :chapterId")
    suspend fun getChapterProgress(userId: String = "default_user", chapterId: String): UserProgress?
    
    @Query("SELECT * FROM user_progress WHERE userId = :userId AND lessonId = :lessonId")
    suspend fun getLessonProgress(userId: String = "default_user", lessonId: String): UserProgress?
    
    @Query("SELECT * FROM user_progress WHERE userId = :userId AND quizId = :quizId")
    suspend fun getQuizProgress(userId: String = "default_user", quizId: String): UserProgress?
    
    @Query("SELECT * FROM user_progress WHERE userId = :userId AND challengeId = :challengeId")
    suspend fun getChallengeProgress(userId: String = "default_user", challengeId: String): UserProgress?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgress(progress: UserProgress)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProgressList(progressList: List<UserProgress>)
    
    @Update
    suspend fun updateProgress(progress: UserProgress)
    
    @Delete
    suspend fun deleteProgress(progress: UserProgress)
    
    @Query("DELETE FROM user_progress WHERE userId = :userId")
    suspend fun deleteAllUserProgress(userId: String = "default_user")
    
    @Query("SELECT COUNT(*) FROM user_progress WHERE userId = :userId AND status = 'COMPLETED'")
    suspend fun getCompletedItemsCount(userId: String = "default_user"): Int
    
    @Query("SELECT SUM(timeSpent) FROM user_progress WHERE userId = :userId")
    suspend fun getTotalTimeSpent(userId: String = "default_user"): Long
    
    @Query("SELECT AVG(score) FROM user_progress WHERE userId = :userId AND score > 0")
    suspend fun getAverageScore(userId: String = "default_user"): Double
}
