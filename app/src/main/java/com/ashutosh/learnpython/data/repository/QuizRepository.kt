package com.ashutosh.learnpython.data.repository

import com.ashutosh.learnpython.data.database.dao.QuizDao
import com.ashutosh.learnpython.data.database.dao.QuestionDao
import com.ashutosh.learnpython.data.database.dao.UserProgressDao
import com.ashutosh.learnpython.data.database.entities.Quiz
import com.ashutosh.learnpython.data.database.entities.Question
import com.ashutosh.learnpython.data.database.entities.UserProgress
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class QuizRepository @Inject constructor(
    private val quizDao: QuizDao,
    private val questionDao: QuestionDao,
    private val userProgressDao: UserProgressDao
) {
    
    fun getQuizzesByChapter(chapterId: String): Flow<List<Quiz>> = 
        quizDao.getQuizzesByChapter(chapterId)
    
    suspend fun getQuizById(quizId: String): Quiz? = quizDao.getQuizById(quizId)
    
    fun getQuestionsByQuiz(quizId: String): Flow<List<Question>> = 
        questionDao.getQuestionsByQuiz(quizId)
    
    suspend fun getQuestionById(questionId: String): Question? = 
        questionDao.getQuestionById(questionId)
    
    suspend fun insertQuiz(quiz: Quiz) = quizDao.insertQuiz(quiz)
    
    suspend fun insertQuizzes(quizzes: List<Quiz>) = quizDao.insertQuizzes(quizzes)
    
    suspend fun insertQuestion(question: Question) = questionDao.insertQuestion(question)
    
    suspend fun insertQuestions(questions: List<Question>) = questionDao.insertQuestions(questions)
    
    suspend fun submitQuizResult(quizId: String, score: Int, timeSpent: Long = 0) {
        val quiz = quizDao.getQuizById(quizId)
        quiz?.let {
            val isCompleted = score >= it.passingScore
            quizDao.updateQuizResult(quizId, isCompleted, score)
            
            // Update user progress
            val progress = UserProgress(
                id = "quiz_$quizId",
                quizId = quizId,
                type = "QUIZ",
                status = if (isCompleted) "COMPLETED" else "IN_PROGRESS",
                score = score,
                timeSpent = timeSpent,
                completedAt = if (isCompleted) System.currentTimeMillis() else null
            )
            userProgressDao.insertProgress(progress)
        }
    }
    
    suspend fun getQuizProgress(chapterId: String): Float {
        val totalQuizzes = quizDao.getQuizCountByChapter(chapterId)
        val completedQuizzes = quizDao.getCompletedQuizCountByChapter(chapterId)
        return if (totalQuizzes > 0) completedQuizzes.toFloat() / totalQuizzes else 0f
    }
}
