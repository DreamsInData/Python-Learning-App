package com.ashutosh.learnpython.data.repository

import com.ashutosh.learnpython.data.database.dao.QuestionDao
import com.ashutosh.learnpython.data.database.entities.Question
import com.ashutosh.learnpython.data.database.entities.Option
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuestionRepository @Inject constructor(
    private val questionDao: QuestionDao
) {
    
    fun getQuestionsByQuiz(quizId: String): Flow<List<Question>> = 
        questionDao.getQuestionsByQuiz(quizId)
    
    suspend fun getQuestionById(questionId: String): Question? = 
        questionDao.getQuestionById(questionId)
    
    fun getQuestionOptions(questionId: String): Flow<List<Option>> = 
        questionDao.getQuestionOptions(questionId)
    
    suspend fun insertQuestion(question: Question) = questionDao.insertQuestion(question)
    
    suspend fun insertQuestions(questions: List<Question>) = questionDao.insertQuestions(questions)
    
    suspend fun updateQuestion(question: Question) = questionDao.updateQuestion(question)
    
    suspend fun deleteQuestion(question: Question) = questionDao.deleteQuestion(question)
    
    fun getAllQuestions(): Flow<List<Question>> = questionDao.getAllQuestions()
    
    suspend fun getQuestionsCount(): Int = questionDao.getQuestionsCount()
}
