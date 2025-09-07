package com.ashutosh.learnpython.data.repository

import com.ashutosh.learnpython.data.database.dao.CodeChallengeDao
import com.ashutosh.learnpython.data.database.dao.SubmissionDao
import com.ashutosh.learnpython.data.database.dao.UserProgressDao
import com.ashutosh.learnpython.data.database.entities.CodeChallenge
import com.ashutosh.learnpython.data.database.entities.Submission
import com.ashutosh.learnpython.data.database.entities.UserProgress
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CodeChallengeRepository @Inject constructor(
    private val codeChallengeDao: CodeChallengeDao,
    private val submissionDao: SubmissionDao,
    private val userProgressDao: UserProgressDao
) {
    
    fun getAllChallenges(): Flow<List<CodeChallenge>> = 
        codeChallengeDao.getAllChallenges()
    
    fun getChallengesByChapter(chapterId: String): Flow<List<CodeChallenge>> = 
        codeChallengeDao.getChallengesByChapter(chapterId)
    
    suspend fun getChallengeById(challengeId: String): CodeChallenge? = 
        codeChallengeDao.getChallengeById(challengeId)
    
    fun getChallengesByDifficulty(difficulty: String): Flow<List<CodeChallenge>> = 
        codeChallengeDao.getChallengesByDifficulty(difficulty)
    
    fun getCompletedChallenges(): Flow<List<CodeChallenge>> = 
        codeChallengeDao.getCompletedChallenges()
    
    fun getSubmissionsByChallenge(challengeId: String): Flow<List<Submission>> = 
        submissionDao.getSubmissionsByChallenge(challengeId)
    
    suspend fun getBestSubmissionForChallenge(challengeId: String): Submission? = 
        submissionDao.getBestSubmissionForChallenge(challengeId)
    
    suspend fun insertChallenge(challenge: CodeChallenge) = 
        codeChallengeDao.insertChallenge(challenge)
    
    suspend fun insertChallenges(challenges: List<CodeChallenge>) = 
        codeChallengeDao.insertChallenges(challenges)
    
    suspend fun submitCode(challengeId: String, code: String): Submission {
        val submission = Submission(
            id = "submission_${System.currentTimeMillis()}",
            challengeId = challengeId,
            code = code,
            status = "PENDING"
        )
        
        submissionDao.insertSubmission(submission)
        return submission
    }
    
    suspend fun updateSubmissionResult(
        submissionId: String,
        status: String,
        output: String? = null,
        errorMessage: String? = null,
        executionTime: Long = 0,
        testCasesPassed: Int = 0,
        totalTestCases: Int = 0,
        score: Int = 0
    ) {
        val submission = submissionDao.getSubmissionById(submissionId)
        submission?.let {
            val updatedSubmission = it.copy(
                status = status,
                output = output,
                errorMessage = errorMessage,
                executionTime = executionTime,
                testCasesPassed = testCasesPassed,
                totalTestCases = totalTestCases,
                score = score
            )
            submissionDao.updateSubmission(updatedSubmission)
            
            // Update challenge progress if passed
            if (status == "PASSED") {
                val isCompleted = testCasesPassed == totalTestCases
                codeChallengeDao.updateChallengeResult(it.challengeId, isCompleted, score)
                
                // Update user progress
                val progress = UserProgress(
                    id = "challenge_${it.challengeId}",
                    challengeId = it.challengeId,
                    type = "CHALLENGE",
                    status = if (isCompleted) "COMPLETED" else "IN_PROGRESS",
                    score = score,
                    timeSpent = executionTime,
                    completedAt = if (isCompleted) System.currentTimeMillis() else null
                )
                userProgressDao.insertProgress(progress)
            }
        }
    }
    
    suspend fun markChallengeCompleted(challengeId: String) {
        codeChallengeDao.updateChallengeResult(challengeId, true, 100)
    }
}
