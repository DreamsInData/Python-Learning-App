package com.ashutosh.learnpython.data.database.dao

import androidx.room.*
import com.ashutosh.learnpython.data.database.entities.Submission
import kotlinx.coroutines.flow.Flow

@Dao
interface SubmissionDao {
    
    @Query("SELECT * FROM submissions WHERE challengeId = :challengeId ORDER BY submittedAt DESC")
    fun getSubmissionsByChallenge(challengeId: String): Flow<List<Submission>>
    
    @Query("SELECT * FROM submissions WHERE id = :submissionId")
    suspend fun getSubmissionById(submissionId: String): Submission?
    
    @Query("SELECT * FROM submissions WHERE userId = :userId ORDER BY submittedAt DESC")
    fun getSubmissionsByUser(userId: String = "default_user"): Flow<List<Submission>>
    
    @Query("SELECT * FROM submissions WHERE status = :status")
    fun getSubmissionsByStatus(status: String): Flow<List<Submission>>
    
    @Query("SELECT * FROM submissions WHERE challengeId = :challengeId AND status = 'PASSED' ORDER BY score DESC LIMIT 1")
    suspend fun getBestSubmissionForChallenge(challengeId: String): Submission?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubmission(submission: Submission)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertSubmissions(submissions: List<Submission>)
    
    @Update
    suspend fun updateSubmission(submission: Submission)
    
    @Delete
    suspend fun deleteSubmission(submission: Submission)
    
    @Query("DELETE FROM submissions WHERE challengeId = :challengeId")
    suspend fun deleteSubmissionsByChallenge(challengeId: String)
    
    @Query("DELETE FROM submissions WHERE userId = :userId")
    suspend fun deleteSubmissionsByUser(userId: String = "default_user")
    
    @Query("SELECT COUNT(*) FROM submissions WHERE userId = :userId AND status = 'PASSED'")
    suspend fun getPassedSubmissionCount(userId: String = "default_user"): Int
    
    @Query("SELECT COUNT(*) FROM submissions WHERE challengeId = :challengeId AND userId = :userId")
    suspend fun getSubmissionCountForChallenge(challengeId: String, userId: String = "default_user"): Int
    
    @Query("SELECT AVG(executionTime) FROM submissions WHERE status = 'PASSED' AND userId = :userId")
    suspend fun getAverageExecutionTime(userId: String = "default_user"): Double
}
