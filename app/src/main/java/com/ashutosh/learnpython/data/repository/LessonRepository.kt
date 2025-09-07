package com.ashutosh.learnpython.data.repository

import com.ashutosh.learnpython.data.database.dao.LessonDao
import com.ashutosh.learnpython.data.database.dao.UserProgressDao
import com.ashutosh.learnpython.data.database.entities.Lesson
import com.ashutosh.learnpython.data.database.entities.UserProgress
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LessonRepository @Inject constructor(
    private val lessonDao: LessonDao,
    private val userProgressDao: UserProgressDao
) {
    
    fun getLessonsByChapter(chapterId: String): Flow<List<Lesson>> = 
        lessonDao.getLessonsByChapter(chapterId)
    
    suspend fun getLessonById(lessonId: String): Lesson? = lessonDao.getLessonById(lessonId)
    
    fun getLessonsByType(type: String): Flow<List<Lesson>> = lessonDao.getLessonsByType(type)
    
    suspend fun insertLesson(lesson: Lesson) = lessonDao.insertLesson(lesson)
    
    suspend fun insertLessons(lessons: List<Lesson>) = lessonDao.insertLessons(lessons)
    
    suspend fun updateLesson(lesson: Lesson) = lessonDao.updateLesson(lesson)
    
    suspend fun deleteLesson(lesson: Lesson) = lessonDao.deleteLesson(lesson)
    
    suspend fun getLessonCountByChapter(chapterId: String): Int = 
        lessonDao.getLessonCountByChapter(chapterId)
    
    suspend fun getCompletedLessonCountByChapter(chapterId: String): Int = 
        lessonDao.getCompletedLessonCountByChapter(chapterId)
    
    suspend fun markLessonCompleted(lessonId: String, timeSpent: Long = 0) {
        lessonDao.updateLessonCompletion(lessonId, true)
        
        // Update user progress
        val progress = UserProgress(
            id = "lesson_$lessonId",
            lessonId = lessonId,
            type = "LESSON",
            status = "COMPLETED",
            timeSpent = timeSpent,
            completedAt = System.currentTimeMillis()
        )
        userProgressDao.insertProgress(progress)
    }
    
    suspend fun getChapterProgress(chapterId: String): Float {
        val totalLessons = getLessonCountByChapter(chapterId)
        val completedLessons = getCompletedLessonCountByChapter(chapterId)
        return if (totalLessons > 0) completedLessons.toFloat() / totalLessons else 0f
    }
    
    suspend fun updateLessonCompletion(lessonId: String, isCompleted: Boolean, timeSpent: Long = 0) {
        lessonDao.updateLessonCompletion(lessonId, isCompleted)
        
        if (isCompleted) {
            // Update user progress
            val progress = UserProgress(
                id = "lesson_$lessonId",
                lessonId = lessonId,
                type = "LESSON",
                status = "COMPLETED",
                timeSpent = timeSpent,
                completedAt = System.currentTimeMillis()
            )
            userProgressDao.insertProgress(progress)
        }
    }
}
