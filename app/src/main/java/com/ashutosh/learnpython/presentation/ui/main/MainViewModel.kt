package com.ashutosh.learnpython.presentation.ui.main

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashutosh.learnpython.data.repository.UserProgressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val userProgressRepository: UserProgressRepository
) : ViewModel() {
    
    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading
    
    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error
    
    private val _userStats = MutableLiveData<UserStats>()
    val userStats: LiveData<UserStats> = _userStats
    
    init {
        loadUserStats()
    }
    
    private fun loadUserStats() {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                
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
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun refreshStats() {
        loadUserStats()
    }
}

data class UserStats(
    val completedItems: Int,
    val totalTimeSpent: Long,
    val averageScore: Double
)
