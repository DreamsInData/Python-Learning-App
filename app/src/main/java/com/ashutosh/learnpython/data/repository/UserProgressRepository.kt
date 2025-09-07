package com.ashutosh.learnpython.data.repository

import com.ashutosh.learnpython.data.database.dao.UserProgressDao
import com.ashutosh.learnpython.data.database.entities.UserProgress
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserProgressRepository @Inject constructor(
    private val userProgressDao: UserProgressDao
) {
    
    fun getUserProgress(userId: String = "default_user"): Flow<List<UserProgress>> = 
        userProgressDao.getUserProgress(userId)
    
    fun getUserProgressByType(userId: String = "default_user", type: String): Flow<List<UserProgress>> = 
        userProgressDao.getUserProgressByType(userId, type)
    
    suspend fun getChapterProgress(userId: String = "default_user", chapterId: String): UserProgress? = 
        userProgressDao.getChapterProgress(userId, chapterId)
    
    suspend fun getLessonProgress(userId: String = "default_user", lessonId: String): UserProgress? = 
        userProgressDao.getLessonProgress(userId, lessonId)
    
    suspend fun getQuizProgress(userId: String = "default_user", quizId: String): UserProgress? = 
        userProgressDao.getQuizProgress(userId, quizId)
    
    suspend fun getChallengeProgress(userId: String = "default_user", challengeId: String): UserProgress? = 
        userProgressDao.getChallengeProgress(userId, challengeId)
    
    suspend fun insertProgress(progress: UserProgress) = userProgressDao.insertProgress(progress)
    
    suspend fun updateProgress(progress: UserProgress) = userProgressDao.updateProgress(progress)
    
    suspend fun deleteProgress(progress: UserProgress) = userProgressDao.deleteProgress(progress)
    
    suspend fun getCompletedItemsCount(userId: String = "default_user"): Int = 
        userProgressDao.getCompletedItemsCount(userId)
    
    suspend fun getTotalTimeSpent(userId: String = "default_user"): Long = 
        userProgressDao.getTotalTimeSpent(userId) ?: 0L
    
    suspend fun getAverageScore(userId: String = "default_user"): Double = 
        userProgressDao.getAverageScore(userId) ?: 0.0
    
    suspend fun markItemCompleted(
        itemId: String,
        type: String,
        score: Int = 0,
        timeSpent: Long = 0,
        userId: String = "default_user"
    ) {
        val progress = UserProgress(
            id = "${type.lowercase()}_$itemId",
            userId = userId,
            type = type,
            status = "COMPLETED",
            score = score,
            timeSpent = timeSpent,
            completedAt = System.currentTimeMillis()
        ).apply {
            when (type) {
                "CHAPTER" -> copy(chapterId = itemId)
                "LESSON" -> copy(lessonId = itemId)
                "QUIZ" -> copy(quizId = itemId)
                "CHALLENGE" -> copy(challengeId = itemId)
                else -> this
            }
        }
        
        insertProgress(progress)
    }
}
