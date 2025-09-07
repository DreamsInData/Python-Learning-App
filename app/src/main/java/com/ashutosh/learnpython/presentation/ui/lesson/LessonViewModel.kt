package com.ashutosh.learnpython.presentation.ui.lesson

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashutosh.learnpython.data.database.entities.Lesson
import com.ashutosh.learnpython.data.repository.LessonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class NavigationData(
    val hasPrevious: Boolean,
    val hasNext: Boolean,
    val currentPosition: Int,
    val totalLessons: Int
)

@HiltViewModel
class LessonViewModel @Inject constructor(
    private val lessonRepository: LessonRepository
) : ViewModel() {

    private val _lesson = MutableLiveData<Lesson?>()
    val lesson: LiveData<Lesson?> = _lesson

    private val _navigationData = MutableLiveData<NavigationData>()
    val navigationData: LiveData<NavigationData> = _navigationData

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _lessonCompleted = MutableLiveData<Boolean>()
    val lessonCompleted: LiveData<Boolean> = _lessonCompleted

    private var allLessons: List<Lesson> = emptyList()
    private var currentLessonIndex: Int = -1

    fun loadLesson(lessonId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                val lesson = lessonRepository.getLessonById(lessonId)
                if (lesson != null) {
                    _lesson.value = lesson
                    loadChapterLessons(lesson.chapterId, lessonId)
                } else {
                    _error.value = "Lesson not found"
                }
            } catch (e: Exception) {
                _error.value = "Failed to load lesson: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    private suspend fun loadChapterLessons(chapterId: String, currentLessonId: String) {
        try {
            lessonRepository.getLessonsByChapter(chapterId).collect { lessons ->
                allLessons = lessons.sortedBy { it.order }
                currentLessonIndex = allLessons.indexOfFirst { it.id == currentLessonId }
                updateNavigationData()
            }
        } catch (e: Exception) {
            _error.value = "Failed to load chapter lessons: ${e.message}"
        }
    }

    private fun updateNavigationData() {
        val navData = NavigationData(
            hasPrevious = currentLessonIndex > 0,
            hasNext = currentLessonIndex < allLessons.size - 1,
            currentPosition = currentLessonIndex + 1,
            totalLessons = allLessons.size
        )
        _navigationData.value = navData
    }

    fun markLessonComplete() {
        viewModelScope.launch {
            val currentLesson = _lesson.value ?: return@launch
            
            try {
                lessonRepository.updateLessonCompletion(currentLesson.id, true)
                _lesson.value = currentLesson.copy(isCompleted = true)
                _lessonCompleted.value = true
            } catch (e: Exception) {
                _error.value = "Failed to mark lesson as complete: ${e.message}"
            }
        }
    }

    fun getPreviousLesson(): String? {
        return if (currentLessonIndex > 0) {
            allLessons[currentLessonIndex - 1].id
        } else null
    }

    fun getNextLesson(): String? {
        return if (currentLessonIndex < allLessons.size - 1) {
            allLessons[currentLessonIndex + 1].id
        } else null
    }
}
