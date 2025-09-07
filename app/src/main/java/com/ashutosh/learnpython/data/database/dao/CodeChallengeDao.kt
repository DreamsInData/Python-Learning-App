package com.ashutosh.learnpython.data.database.dao

import androidx.room.*
import com.ashutosh.learnpython.data.database.entities.CodeChallenge
import kotlinx.coroutines.flow.Flow

@Dao
interface CodeChallengeDao {
    
    @Query("SELECT * FROM code_challenges WHERE chapterId = :chapterId ORDER BY difficulty ASC")
    fun getChallengesByChapter(chapterId: String): Flow<List<CodeChallenge>>
    
    @Query("SELECT * FROM code_challenges WHERE id = :challengeId")
    suspend fun getChallengeById(challengeId: String): CodeChallenge?
    
    @Query("SELECT * FROM code_challenges WHERE difficulty = :difficulty")
    fun getChallengesByDifficulty(difficulty: String): Flow<List<CodeChallenge>>
    
    @Query("SELECT * FROM code_challenges WHERE isCompleted = 1")
    fun getCompletedChallenges(): Flow<List<CodeChallenge>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallenge(challenge: CodeChallenge)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChallenges(challenges: List<CodeChallenge>)
    
    @Update
    suspend fun updateChallenge(challenge: CodeChallenge)
    
    @Delete
    suspend fun deleteChallenge(challenge: CodeChallenge)
    
    @Query("DELETE FROM code_challenges WHERE chapterId = :chapterId")
    suspend fun deleteChallengesByChapter(chapterId: String)
    
    @Query("UPDATE code_challenges SET isCompleted = :isCompleted, bestScore = :score, attempts = attempts + 1 WHERE id = :challengeId")
    suspend fun updateChallengeResult(challengeId: String, isCompleted: Boolean, score: Int)
    
    @Query("SELECT COUNT(*) FROM code_challenges WHERE chapterId = :chapterId")
    suspend fun getChallengeCountByChapter(chapterId: String): Int
    
    @Query("SELECT COUNT(*) FROM code_challenges WHERE chapterId = :chapterId AND isCompleted = 1")
    suspend fun getCompletedChallengeCountByChapter(chapterId: String): Int
}
