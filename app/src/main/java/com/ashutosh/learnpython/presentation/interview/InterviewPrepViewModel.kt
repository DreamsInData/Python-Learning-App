package com.ashutosh.learnpython.presentation.interview

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashutosh.learnpython.data.repository.InterviewRepository
import com.ashutosh.learnpython.domain.model.InterviewQuestion
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class InterviewCategory(
    val id: String,
    val name: String,
    val description: String,
    val questionCount: Int,
    val difficulty: String,
    val iconRes: String
)

@HiltViewModel
class InterviewPrepViewModel @Inject constructor(
    private val interviewRepository: InterviewRepository
) : ViewModel() {

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _categories = MutableStateFlow<List<InterviewCategory>>(emptyList())
    val categories: StateFlow<List<InterviewCategory>> = _categories.asStateFlow()

    private val _questions = MutableStateFlow<List<InterviewQuestion>>(emptyList())
    val questions: StateFlow<List<InterviewQuestion>> = _questions.asStateFlow()

    private val _bookmarkedQuestions = MutableStateFlow<List<InterviewQuestion>>(emptyList())
    val bookmarkedQuestions: StateFlow<List<InterviewQuestion>> = _bookmarkedQuestions.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    init {
        loadData()
    }

    private fun loadData() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            try {
                loadCategories()
                loadQuestions()
                loadBookmarkedQuestions()
            } catch (e: Exception) {
                _error.value = "Failed to load data: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    private suspend fun loadCategories() {
        // Load interview categories
        val categories = listOf(
            InterviewCategory(
                id = "basics",
                name = "Python Basics",
                description = "Fundamental Python concepts",
                questionCount = 25,
                difficulty = "Beginner",
                iconRes = "ic_basics"
            ),
            InterviewCategory(
                id = "data_structures",
                name = "Data Structures",
                description = "Lists, dictionaries, sets, tuples",
                questionCount = 30,
                difficulty = "Intermediate",
                iconRes = "ic_data_structure"
            ),
            InterviewCategory(
                id = "algorithms",
                name = "Algorithms",
                description = "Sorting, searching, complexity",
                questionCount = 20,
                difficulty = "Advanced",
                iconRes = "ic_algorithm"
            ),
            InterviewCategory(
                id = "oop",
                name = "OOP Concepts",
                description = "Classes, inheritance, polymorphism",
                questionCount = 18,
                difficulty = "Intermediate",
                iconRes = "ic_oop"
            )
        )
        _categories.value = categories
    }

    private suspend fun loadQuestions() {
        try {
            interviewRepository.getAllQuestions().collect { questionList ->
                _questions.value = questionList
            }
        } catch (e: Exception) {
            // For now, use sample data
            _questions.value = getSampleQuestions()
        }
    }

    private suspend fun loadBookmarkedQuestions() {
        try {
            interviewRepository.getBookmarkedQuestions().collect { bookmarkedList ->
                _bookmarkedQuestions.value = bookmarkedList
            }
        } catch (e: Exception) {
            _bookmarkedQuestions.value = emptyList()
        }
    }

    fun refreshData() {
        loadData()
    }

    fun searchQuestions(query: String) {
        _searchQuery.value = query
        viewModelScope.launch {
            if (query.isBlank()) {
                loadQuestions()
            } else {
                try {
                    interviewRepository.searchQuestions(query).collect { searchResults ->
                        _questions.value = searchResults
                    }
                } catch (e: Exception) {
                    _error.value = "Search failed: ${e.message}"
                }
            }
        }
    }

    fun toggleBookmark(question: InterviewQuestion) {
        viewModelScope.launch {
            try {
                interviewRepository.toggleBookmark(question.id)
                loadBookmarkedQuestions()
            } catch (e: Exception) {
                _error.value = "Failed to toggle bookmark: ${e.message}"
            }
        }
    }

    fun startQuickPractice() {
        // Navigate to quick practice mode
        // This would typically use Navigation component
    }

    fun selectCategory(categoryId: String) {
        viewModelScope.launch {
            try {
                interviewRepository.getQuestionsByCategory(categoryId).collect { categoryQuestions ->
                    _questions.value = categoryQuestions
                }
            } catch (e: Exception) {
                _error.value = "Failed to load category questions: ${e.message}"
            }
        }
    }

    private fun getSampleQuestions(): List<InterviewQuestion> {
        return listOf(
            InterviewQuestion(
                id = "q1",
                category = "basics",
                question = "What is Python and what are its key features?",
                answer = "Python is a high-level, interpreted programming language known for its simplicity and readability...",
                difficulty = "Beginner",
                tags = listOf("basics", "introduction"),
                isBookmarked = false
            ),
            InterviewQuestion(
                id = "q2", 
                category = "data_structures",
                question = "What is the difference between a list and a tuple in Python?",
                answer = "Lists are mutable sequences while tuples are immutable sequences...",
                difficulty = "Beginner",
                tags = listOf("list", "tuple", "data_structures"),
                isBookmarked = false
            ),
            InterviewQuestion(
                id = "q3",
                category = "oop",
                question = "Explain the concept of inheritance in Python",
                answer = "Inheritance allows a class to inherit attributes and methods from another class...",
                difficulty = "Intermediate",
                tags = listOf("inheritance", "oop", "classes"),
                isBookmarked = false
            )
        )
    }
}
