package com.ashutosh.learnpython.presentation.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.asLiveData
import androidx.lifecycle.viewModelScope
import com.ashutosh.learnpython.data.database.entities.Chapter
import com.ashutosh.learnpython.data.repository.ChapterRepository
import com.ashutosh.learnpython.data.repository.UserProgressRepository
import com.ashutosh.learnpython.presentation.ui.main.UserStats
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val chapterRepository: ChapterRepository,
    private val userProgressRepository: UserProgressRepository
) : ViewModel() {
    
    val chapters: LiveData<List<Chapter>> = chapterRepository.getAllChapters().asLiveData()
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    
    private val _userStats = MutableLiveData<UserStats>()
    val userStats: LiveData<UserStats> = _userStats
    
    init {
        loadUserStats()
        loadSampleData()
    }
    
    private fun loadUserStats() {
        viewModelScope.launch {
            try {
                val completedItems = userProgressRepository.getCompletedItemsCount()
                val totalTimeSpent = userProgressRepository.getTotalTimeSpent()
                val averageScore = userProgressRepository.getAverageScore()
                
                _userStats.value = UserStats(
                    completedItems = completedItems,
                    totalTimeSpent = totalTimeSpent,
                    averageScore = averageScore
                )
            } catch (e: Exception) {
                _error.value = e.message
            }
        }
    }
    
    private fun loadSampleData() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                
                // Check if we already have data
                val chapterCount = chapterRepository.getChapterCount()
                if (chapterCount == 0) {
                    // Insert sample chapters
                    val sampleChapters = createSampleChapters()
                    chapterRepository.insertChapters(sampleChapters)
                }
                
            } catch (e: Exception) {
                _error.value = e.message
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    private fun createSampleChapters(): List<Chapter> {
        return listOf(
            Chapter(
                id = "chapter_1",
                title = "Python Basics",
                description = "Learn the fundamentals of Python programming",
                difficulty = "BEGINNER",
                estimatedDuration = 120,
                iconUrl = null,
                order = 1,
                isLocked = false
            ),
            Chapter(
                id = "chapter_2",
                title = "Data Types & Variables",
                description = "Understanding Python data types and variables",
                difficulty = "BEGINNER",
                estimatedDuration = 90,
                iconUrl = null,
                order = 2,
                isLocked = false
            ),
            Chapter(
                id = "chapter_3",
                title = "Control Structures",
                description = "If statements, loops, and conditional logic",
                difficulty = "BEGINNER",
                estimatedDuration = 150,
                iconUrl = null,
                order = 3,
                isLocked = false
            ),
            Chapter(
                id = "chapter_4",
                title = "Functions",
                description = "Creating and using functions in Python",
                difficulty = "INTERMEDIATE",
                estimatedDuration = 180,
                iconUrl = null,
                order = 4,
                isLocked = false
            ),
            Chapter(
                id = "chapter_5",
                title = "Object-Oriented Programming",
                description = "Classes, objects, and OOP principles",
                difficulty = "INTERMEDIATE",
                estimatedDuration = 240,
                iconUrl = null,
                order = 5,
                isLocked = false
            )
        )
    }
    
    fun refreshData() {
        loadUserStats()
    }
}
