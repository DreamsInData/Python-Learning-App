package com.ashutosh.learnpython.data.database.dao

import androidx.room.*
import com.ashutosh.learnpython.data.database.entities.Quiz
import kotlinx.coroutines.flow.Flow

@Dao
interface QuizDao {
    
    @Query("SELECT * FROM quizzes WHERE chapterId = :chapterId")
    fun getQuizzesByChapter(chapterId: String): Flow<List<Quiz>>
    
    @Query("SELECT * FROM quizzes WHERE id = :quizId")
    suspend fun getQuizById(quizId: String): Quiz?
    
    @Query("SELECT * FROM quizzes WHERE difficulty = :difficulty")
    fun getQuizzesByDifficulty(difficulty: String): Flow<List<Quiz>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuiz(quiz: Quiz)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuizzes(quizzes: List<Quiz>)
    
    @Update
    suspend fun updateQuiz(quiz: Quiz)
    
    @Delete
    suspend fun deleteQuiz(quiz: Quiz)
    
    @Query("DELETE FROM quizzes WHERE chapterId = :chapterId")
    suspend fun deleteQuizzesByChapter(chapterId: String)
    
    @Query("UPDATE quizzes SET isCompleted = :isCompleted, bestScore = :score, attempts = attempts + 1 WHERE id = :quizId")
    suspend fun updateQuizResult(quizId: String, isCompleted: Boolean, score: Int)
    
    @Query("SELECT COUNT(*) FROM quizzes WHERE chapterId = :chapterId")
    suspend fun getQuizCountByChapter(chapterId: String): Int
    
    @Query("SELECT COUNT(*) FROM quizzes WHERE chapterId = :chapterId AND isCompleted = 1")
    suspend fun getCompletedQuizCountByChapter(chapterId: String): Int
}
