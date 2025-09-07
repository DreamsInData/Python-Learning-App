package com.ashutosh.learnpython.data.database.dao

import androidx.room.*
import com.ashutosh.learnpython.data.database.entities.Question
import com.ashutosh.learnpython.data.database.entities.Option
import kotlinx.coroutines.flow.Flow

@Dao
interface QuestionDao {
    
    @Query("SELECT * FROM questions WHERE quizId = :quizId ORDER BY `order` ASC")
    fun getQuestionsByQuiz(quizId: String): Flow<List<Question>>
    
    @Query("SELECT * FROM questions WHERE id = :questionId")
    suspend fun getQuestionById(questionId: String): Question?
    
    @Query("SELECT * FROM questions WHERE type = :type")
    fun getQuestionsByType(type: String): Flow<List<Question>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestion(question: Question)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertQuestions(questions: List<Question>)
    
    @Update
    suspend fun updateQuestion(question: Question)
    
    @Delete
    suspend fun deleteQuestion(question: Question)
    
    @Query("DELETE FROM questions WHERE quizId = :quizId")
    suspend fun deleteQuestionsByQuiz(quizId: String)
    
    @Query("SELECT COUNT(*) FROM questions WHERE quizId = :quizId")
    suspend fun getQuestionCountByQuiz(quizId: String): Int
    
    @Query("SELECT * FROM options WHERE questionId = :questionId ORDER BY `order` ASC")
    fun getQuestionOptions(questionId: String): Flow<List<Option>>
    
    @Query("SELECT * FROM questions ORDER BY `order` ASC")
    fun getAllQuestions(): Flow<List<Question>>
    
    @Query("SELECT COUNT(*) FROM questions")
    suspend fun getQuestionsCount(): Int
}
