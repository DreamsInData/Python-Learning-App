package com.ashutosh.learnpython.data.database.dao

import androidx.room.*
import com.ashutosh.learnpython.data.database.entities.Lesson
import kotlinx.coroutines.flow.Flow

@Dao
interface LessonDao {
    
    @Query("SELECT * FROM lessons WHERE chapterId = :chapterId ORDER BY `order` ASC")
    fun getLessonsByChapter(chapterId: String): Flow<List<Lesson>>
    
    @Query("SELECT * FROM lessons WHERE id = :lessonId")
    suspend fun getLessonById(lessonId: String): Lesson?
    
    @Query("SELECT * FROM lessons WHERE type = :type")
    fun getLessonsByType(type: String): Flow<List<Lesson>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLesson(lesson: Lesson)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertLessons(lessons: List<Lesson>)
    
    @Update
    suspend fun updateLesson(lesson: Lesson)
    
    @Delete
    suspend fun deleteLesson(lesson: Lesson)
    
    @Query("DELETE FROM lessons WHERE chapterId = :chapterId")
    suspend fun deleteLessonsByChapter(chapterId: String)
    
    @Query("SELECT COUNT(*) FROM lessons WHERE chapterId = :chapterId")
    suspend fun getLessonCountByChapter(chapterId: String): Int
    
    @Query("SELECT COUNT(*) FROM lessons WHERE chapterId = :chapterId AND isCompleted = 1")
    suspend fun getCompletedLessonCountByChapter(chapterId: String): Int
    
    @Query("UPDATE lessons SET isCompleted = :isCompleted WHERE id = :lessonId")
    suspend fun updateLessonCompletion(lessonId: String, isCompleted: Boolean)
}
