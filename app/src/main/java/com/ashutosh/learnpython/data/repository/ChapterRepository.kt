package com.ashutosh.learnpython.data.repository

import com.ashutosh.learnpython.data.database.dao.ChapterDao
import com.ashutosh.learnpython.data.database.entities.Chapter
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class ChapterRepository @Inject constructor(
    private val chapterDao: ChapterDao
) {
    
    fun getAllChapters(): Flow<List<Chapter>> = chapterDao.getAllChapters()
    
    suspend fun getChapterById(chapterId: String): Chapter? = chapterDao.getChapterById(chapterId)
    
    fun getChaptersByDifficulty(difficulty: String): Flow<List<Chapter>> = 
        chapterDao.getChaptersByDifficulty(difficulty)
    
    fun getUnlockedChapters(): Flow<List<Chapter>> = chapterDao.getUnlockedChapters()
    
    suspend fun insertChapter(chapter: Chapter) = chapterDao.insertChapter(chapter)
    
    suspend fun insertChapters(chapters: List<Chapter>) = chapterDao.insertChapters(chapters)
    
    suspend fun updateChapter(chapter: Chapter) = chapterDao.updateChapter(chapter)
    
    suspend fun deleteChapter(chapter: Chapter) = chapterDao.deleteChapter(chapter)
    
    suspend fun getChapterCount(): Int = chapterDao.getChapterCount()
    
    suspend fun unlockChapter(chapterId: String) {
        val chapter = chapterDao.getChapterById(chapterId)
        chapter?.let {
            chapterDao.updateChapter(it.copy(isLocked = false))
        }
    }
    
    suspend fun checkPrerequisites(chapterId: String): Boolean {
        val chapter = chapterDao.getChapterById(chapterId) ?: return false
        // Check if all prerequisite chapters are completed
        // This would involve checking UserProgress for prerequisite chapters
        return true // Simplified for now
    }
    
    suspend fun markChapterAsStarted(chapterId: String) {
        val chapter = chapterDao.getChapterById(chapterId)
        chapter?.let {
            chapterDao.updateChapter(it.copy(isLocked = false))
        }
    }
}
