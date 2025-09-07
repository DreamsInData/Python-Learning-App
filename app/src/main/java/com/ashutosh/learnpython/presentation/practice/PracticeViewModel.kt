package com.ashutosh.learnpython.presentation.practice

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashutosh.learnpython.data.database.entities.CodeChallenge
import com.ashutosh.learnpython.data.repository.CodeChallengeRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

data class UserStats(
    val challengesCompleted: Int = 0,
    val totalChallenges: Int = 0,
    val successRate: Int = 0,
    val averageTime: Long = 0L
)

@HiltViewModel
class PracticeViewModel @Inject constructor(
    private val challengeRepository: CodeChallengeRepository
) : ViewModel() {

    private val _challenges = MutableLiveData<List<CodeChallenge>>()
    val challenges: LiveData<List<CodeChallenge>> = _challenges

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    private val _quickChallengeEvent = MutableLiveData<String?>()
    val quickChallengeEvent: LiveData<String?> = _quickChallengeEvent

    private val _userStats = MutableLiveData<UserStats>()
    val userStats: LiveData<UserStats> = _userStats

    private var allChallenges: List<CodeChallenge> = emptyList()
    private var currentFilter: String? = null

    init {
        loadUserStats()
    }

    fun loadChallenges() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            
            try {
                challengeRepository.getAllChallenges().collect { challengeList ->
                    allChallenges = challengeList
                    applyCurrentFilter()
                }
            } catch (e: Exception) {
                _error.value = "Failed to load challenges: ${e.message}"
                // Load sample data as fallback
                loadSampleChallenges()
            } finally {
                _isLoading.value = false
            }
        }
    }

    private fun loadSampleChallenges() {
        val sampleChallenges = listOf(
            CodeChallenge(
                id = "hello_world",
                chapterId = "chapter_1",
                title = "Hello World",
                description = "Write a program that prints 'Hello, World!' to the console",
                difficulty = "EASY",
                solution = "print('Hello, World!')",
                starterCode = "# Write your code here\n",
                estimatedTime = 5,
                isCompleted = false,
                successRate = 95
            ),
            CodeChallenge(
                id = "variables",
                chapterId = "chapter_2",
                title = "Variables and Types",
                description = "Create variables of different types and print them",
                difficulty = "EASY",
                solution = "name = 'Python'\nage = 30\nprint(name, age)",
                starterCode = "# Create variables here\n",
                estimatedTime = 10,
                isCompleted = false,
                successRate = 88
            ),
            CodeChallenge(
                id = "calculator",
                chapterId = "chapter_3",
                title = "Simple Calculator",
                description = "Create a function that adds two numbers",
                difficulty = "MEDIUM",
                solution = "def add(a, b):\n    return a + b\n\nresult = add(5, 3)\nprint(result)",
                starterCode = "def add(a, b):\n    # Your code here\n    pass\n",
                estimatedTime = 15,
                isCompleted = false,
                successRate = 75
            ),
            CodeChallenge(
                id = "fibonacci",
                chapterId = "chapter_4",
                title = "Fibonacci Sequence",
                description = "Generate the first 10 numbers in the Fibonacci sequence",
                difficulty = "HARD",
                solution = "def fibonacci(n):\n    if n <= 1:\n        return n\n    return fibonacci(n-1) + fibonacci(n-2)\n\nfor i in range(10):\n    print(fibonacci(i))",
                starterCode = "def fibonacci(n):\n    # Your code here\n    pass\n\n# Generate first 10 fibonacci numbers\n",
                estimatedTime = 25,
                isCompleted = false,
                successRate = 45
            )
        )
        
        allChallenges = sampleChallenges
        applyCurrentFilter()
    }

    fun filterByDifficulty(difficulty: String) {
        currentFilter = difficulty
        applyCurrentFilter()
    }

    fun clearFilters() {
        currentFilter = null
        applyCurrentFilter()
    }

    private fun applyCurrentFilter() {
        val filteredChallenges = if (currentFilter != null) {
            allChallenges.filter { challenge ->
                when (currentFilter) {
                    "BEGINNER" -> challenge.difficulty == "EASY"
                    "INTERMEDIATE" -> challenge.difficulty == "MEDIUM" 
                    "ADVANCED" -> challenge.difficulty == "HARD"
                    else -> true
                }
            }
        } else {
            allChallenges
        }
        
        _challenges.value = filteredChallenges
    }

    fun startQuickChallenge() {
        viewModelScope.launch {
            try {
                // Get a random uncompleted challenge
                val uncompletedChallenges = allChallenges.filter { !it.isCompleted }
                if (uncompletedChallenges.isNotEmpty()) {
                    val randomChallenge = uncompletedChallenges.random()
                    _quickChallengeEvent.value = randomChallenge.id
                } else {
                    // If all completed, pick any random challenge
                    if (allChallenges.isNotEmpty()) {
                        val randomChallenge = allChallenges.random()
                        _quickChallengeEvent.value = randomChallenge.id
                    }
                }
            } catch (e: Exception) {
                _error.value = "Failed to start quick challenge: ${e.message}"
            }
        }
    }

    fun clearQuickChallengeEvent() {
        _quickChallengeEvent.value = null
    }

    private fun loadUserStats() {
        viewModelScope.launch {
            try {
                val totalChallenges = allChallenges.size
                val completedChallenges = allChallenges.count { it.isCompleted }
                val successRate = if (totalChallenges > 0) {
                    (completedChallenges * 100) / totalChallenges
                } else 0

                _userStats.value = UserStats(
                    challengesCompleted = completedChallenges,
                    totalChallenges = totalChallenges,
                    successRate = successRate,
                    averageTime = 0L // TODO: Calculate from submission data
                )
            } catch (e: Exception) {
                _userStats.value = UserStats()
            }
        }
    }

    fun refreshData() {
        loadChallenges()
        loadUserStats()
    }
}
