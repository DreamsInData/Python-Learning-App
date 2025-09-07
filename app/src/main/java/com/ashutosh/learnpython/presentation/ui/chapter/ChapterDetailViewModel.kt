package com.ashutosh.learnpython.presentation.ui.chapter

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashutosh.learnpython.data.database.entities.Chapter
import com.ashutosh.learnpython.data.database.entities.Lesson
import com.ashutosh.learnpython.data.database.entities.Quiz
import com.ashutosh.learnpython.data.repository.ChapterRepository
import com.ashutosh.learnpython.data.repository.LessonRepository
import com.ashutosh.learnpython.data.repository.QuizRepository
import com.ashutosh.learnpython.data.repository.UserProgressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ChapterProgress(
    val completedItems: Int,
    val totalItems: Int,
    val progressPercentage: Int
)

@HiltViewModel
class ChapterDetailViewModel @Inject constructor(
    private val chapterRepository: ChapterRepository,
    private val lessonRepository: LessonRepository,
    private val quizRepository: QuizRepository,
    private val userProgressRepository: UserProgressRepository
) : ViewModel() {

    private val _chapter = MutableLiveData<Chapter?>()
    val chapter: LiveData<Chapter?> = _chapter

    private val _lessons = MutableLiveData<List<Lesson>>()
    val lessons: LiveData<List<Lesson>> = _lessons

    private val _quizzes = MutableLiveData<List<Quiz>>()
    val quizzes: LiveData<List<Quiz>> = _quizzes

    private val _progress = MutableLiveData<ChapterProgress>()
    val progress: LiveData<ChapterProgress> = _progress

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun loadChapterDetails(chapterId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                // Load chapter
                val chapter = chapterRepository.getChapterById(chapterId)
                _chapter.value = chapter

                if (chapter == null) {
                    _error.value = "Chapter not found"
                    _isLoading.value = false
                    return@launch
                }

                // Load lessons and quizzes concurrently
                combine(
                    lessonRepository.getLessonsByChapter(chapterId),
                    quizRepository.getQuizzesByChapter(chapterId)
                ) { lessons, quizzes ->
                    _lessons.value = lessons
                    _quizzes.value = quizzes
                    
                    // Calculate progress
                    calculateProgress(lessons, quizzes)
                }.catch { throwable ->
                    _error.value = "Failed to load chapter details: ${throwable.message}"
                }.collect { }

            } catch (e: Exception) {
                _error.value = "Failed to load chapter: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun calculateProgress(lessons: List<Lesson>, quizzes: List<Quiz>) {
        val totalLessons = lessons.size
        val completedLessons = lessons.count { it.isCompleted }
        
        val totalQuizzes = quizzes.size
        val completedQuizzes = quizzes.count { it.isCompleted }
        
        val totalItems = totalLessons + totalQuizzes
        val completedItems = completedLessons + completedQuizzes
        
        val percentage = if (totalItems > 0) {
            (completedItems * 100) / totalItems
        } else {
            0
        }
        
        _progress.value = ChapterProgress(
            completedItems = completedItems,
            totalItems = totalItems,
            progressPercentage = percentage
        )
    }

    fun getNextLesson(): Lesson? {
        val lessons = _lessons.value ?: return null
        return lessons.find { !it.isCompleted }
    }

    fun getFirstQuiz(): Quiz? {
        val quizzes = _quizzes.value ?: return null
        return quizzes.firstOrNull()
    }

    fun markChapterAsStarted() {
        viewModelScope.launch {
            val chapterId = _chapter.value?.id ?: return@launch
            try {
                userProgressRepository.markChapterAsStarted(chapterId)
            } catch (e: Exception) {
                _error.value = "Failed to update progress: ${e.message}"
            }
        }
    }

    fun refreshData() {
        val chapterId = _chapter.value?.id
        if (chapterId != null) {
            loadChapterDetails(chapterId)
        }
    }
}
