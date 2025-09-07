package com.ashutosh.learnpython.data.database.dao

import androidx.room.*
import com.ashutosh.learnpython.data.database.entities.Chapter
import kotlinx.coroutines.flow.Flow

@Dao
interface ChapterDao {
    
    @Query("SELECT * FROM chapters ORDER BY `order` ASC")
    fun getAllChapters(): Flow<List<Chapter>>
    
    @Query("SELECT * FROM chapters WHERE id = :chapterId")
    suspend fun getChapterById(chapterId: String): Chapter?
    
    @Query("SELECT * FROM chapters WHERE difficulty = :difficulty ORDER BY `order` ASC")
    fun getChaptersByDifficulty(difficulty: String): Flow<List<Chapter>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChapter(chapter: Chapter)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertChapters(chapters: List<Chapter>)
    
    @Update
    suspend fun updateChapter(chapter: Chapter)
    
    @Delete
    suspend fun deleteChapter(chapter: Chapter)
    
    @Query("DELETE FROM chapters")
    suspend fun deleteAllChapters()
    
    @Query("SELECT COUNT(*) FROM chapters")
    suspend fun getChapterCount(): Int
    
    @Query("SELECT * FROM chapters WHERE isLocked = 0 ORDER BY `order` ASC")
    fun getUnlockedChapters(): Flow<List<Chapter>>
}
