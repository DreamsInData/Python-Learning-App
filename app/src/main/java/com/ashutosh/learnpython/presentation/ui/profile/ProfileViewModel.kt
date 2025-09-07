package com.ashutosh.learnpython.presentation.ui.profile

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashutosh.learnpython.data.database.entities.Achievement
import com.ashutosh.learnpython.data.database.entities.Badge
import com.ashutosh.learnpython.data.repository.AchievementRepository
import com.ashutosh.learnpython.data.repository.UserProgressRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

// Data classes for Profile
data class UserProfile(
    val id: String = "user_1",
    val name: String? = "Python Learner",
    val email: String? = null,
    val title: String? = "Beginner Pythonista",
    val level: Int = 1,
    val currentExp: Int = 0,
    val expToNextLevel: Int = 1000,
    val joinDate: String = "Dec 2024",
    val avatarResId: Int? = null
)

data class UserStatistic(
    val id: String,
    val type: String,
    val title: String,
    val value: Int,
    val icon: Int,
    val color: Int
)

data class LearningStreak(
    val currentDays: Int,
    val bestDays: Int,
    val thisWeekDays: Int,
    val thisMonthDays: Int
)

data class WeeklyGoal(
    val targetMinutes: Int,
    val completedMinutes: Int,
    val progressPercentage: Int
)

data class RecentActivity(
    val id: String,
    val description: String,
    val timestamp: String,
    val type: String
)

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val achievementRepository: AchievementRepository,
    private val userProgressRepository: UserProgressRepository
) : ViewModel() {

    private val _userProfile = MutableLiveData<UserProfile>()
    val userProfile: LiveData<UserProfile> = _userProfile

    private val _achievements = MutableLiveData<List<Achievement>>()
    val achievements: LiveData<List<Achievement>> = _achievements

    private val _badges = MutableLiveData<List<Badge>>()
    val badges: LiveData<List<Badge>> = _badges

    private val _statistics = MutableLiveData<List<UserStatistic>>()
    val statistics: LiveData<List<UserStatistic>> = _statistics

    private val _learningStreak = MutableLiveData<LearningStreak>()
    val learningStreak: LiveData<LearningStreak> = _learningStreak

    private val _weeklyGoal = MutableLiveData<WeeklyGoal>()
    val weeklyGoal: LiveData<WeeklyGoal> = _weeklyGoal

    private val _recentActivity = MutableLiveData<List<RecentActivity>>()
    val recentActivity: LiveData<List<RecentActivity>> = _recentActivity

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    fun loadUserProfile() {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                // Load user profile
                loadBasicProfile()
                
                // Load achievements and badges
                loadAchievements()
                loadBadges()
                
                // Load statistics
                loadStatistics()
                
                // Load activity data
                loadLearningStreak()
                loadWeeklyGoal()
                loadRecentActivity()

            } catch (e: Exception) {
                _error.value = "Failed to load profile: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    private suspend fun loadBasicProfile() {
        // In a real app, this would load from database/preferences
        val mockProfile = UserProfile(
            name = "Python Enthusiast",
            title = getUserTitle(1250),
            level = calculateLevel(1250),
            currentExp = 1250,
            expToNextLevel = 2000,
            joinDate = "Dec 2024",
            avatarResId = com.ashutosh.learnpython.R.drawable.ic_profile
        )
        
        _userProfile.value = mockProfile
    }

    private suspend fun loadAchievements() {
        try {
            // Load from database
            achievementRepository.getAllAchievements().collect { achievementList ->
                _achievements.value = achievementList
            }
        } catch (e: Exception) {
            // Fallback to mock data
            val mockAchievements = listOf(
                Achievement(
                    id = "ach1",
                    title = "First Steps",
                    description = "Complete your first lesson",
                    category = "PROGRESS",
                    rarity = "COMMON",
                    points = 10,
                    iconResId = com.ashutosh.learnpython.R.drawable.ic_achievement_first_steps,
                    isUnlocked = true,
                    unlockedAt = System.currentTimeMillis() - 86400000
                ),
                Achievement(
                    id = "ach2",
                    title = "Quiz Master",
                    description = "Score 90%+ on 5 quizzes",
                    category = "SCORE",
                    rarity = "RARE",
                    points = 50,
                    iconResId = com.ashutosh.learnpython.R.drawable.ic_achievement_quiz_master,
                    isUnlocked = true,
                    unlockedAt = System.currentTimeMillis() - 43200000
                ),
                Achievement(
                    id = "ach3",
                    title = "Code Warrior",
                    description = "Complete 25 coding challenges",
                    category = "CHALLENGE",
                    rarity = "EPIC",
                    points = 100,
                    iconResId = com.ashutosh.learnpython.R.drawable.ic_achievement_code_warrior,
                    isUnlocked = false
                )
            )
            _achievements.value = mockAchievements
        }
    }

    private suspend fun loadBadges() {
        // Mock badge data
        val mockBadges = listOf(
            Badge(
                id = "badge1",
                name = "Python Beginner",
                description = "Started Python learning journey",
                iconResId = com.ashutosh.learnpython.R.drawable.ic_badge_beginner,
                color = "#4CAF50",
                isEarned = true,
                earnedAt = System.currentTimeMillis() - 172800000
            ),
            Badge(
                id = "badge2",
                name = "Quick Learner",
                description = "Completed 3 lessons in one day",
                iconResId = com.ashutosh.learnpython.R.drawable.ic_badge_quick_learner,
                color = "#2196F3",
                isEarned = true,
                earnedAt = System.currentTimeMillis() - 86400000
            ),
            Badge(
                id = "badge3",
                name = "Python Expert",
                description = "Master all advanced topics",
                iconResId = com.ashutosh.learnpython.R.drawable.ic_badge_expert,
                color = "#FF9800",
                isEarned = false
            )
        )
        _badges.value = mockBadges
    }

    private suspend fun loadStatistics() {
        // Mock statistics data
        val mockStats = listOf(
            UserStatistic(
                id = "stat1",
                type = "CHAPTERS_COMPLETED",
                title = "Chapters Completed",
                value = 3,
                icon = com.ashutosh.learnpython.R.drawable.ic_chapter,
                color = com.ashutosh.learnpython.R.color.stat_chapters
            ),
            UserStatistic(
                id = "stat2",
                type = "LESSONS_COMPLETED",
                title = "Lessons Completed",
                value = 15,
                icon = com.ashutosh.learnpython.R.drawable.ic_lesson,
                color = com.ashutosh.learnpython.R.color.stat_lessons
            ),
            UserStatistic(
                id = "stat3",
                type = "QUIZZES_PASSED",
                title = "Quizzes Passed",
                value = 8,
                icon = com.ashutosh.learnpython.R.drawable.ic_quiz,
                color = com.ashutosh.learnpython.R.color.stat_quizzes
            ),
            UserStatistic(
                id = "stat4",
                type = "CHALLENGES_SOLVED",
                title = "Challenges Solved",
                value = 12,
                icon = com.ashutosh.learnpython.R.drawable.ic_practice,
                color = com.ashutosh.learnpython.R.color.stat_challenges
            )
        )
        _statistics.value = mockStats
    }

    private suspend fun loadLearningStreak() {
        val streak = LearningStreak(
            currentDays = 5,
            bestDays = 12,
            thisWeekDays = 4,
            thisMonthDays = 18
        )
        _learningStreak.value = streak
    }

    private suspend fun loadWeeklyGoal() {
        val goal = WeeklyGoal(
            targetMinutes = 300, // 5 hours per week
            completedMinutes = 180, // 3 hours completed
            progressPercentage = 60
        )
        _weeklyGoal.value = goal
    }

    private suspend fun loadRecentActivity() {
        val activities = listOf(
            RecentActivity(
                id = "act1",
                description = "Completed 'Variables and Data Types' lesson",
                timestamp = "2 hours ago",
                type = "LESSON_COMPLETED"
            ),
            RecentActivity(
                id = "act2",
                description = "Scored 85% on 'Python Basics' quiz",
                timestamp = "1 day ago",
                type = "QUIZ_COMPLETED"
            ),
            RecentActivity(
                id = "act3",
                description = "Solved 'Two Sum' coding challenge",
                timestamp = "2 days ago",
                type = "CHALLENGE_COMPLETED"
            )
        )
        _recentActivity.value = activities
    }

    private fun calculateLevel(experience: Int): Int {
        // Simple level calculation - 1000 XP per level
        return (experience / 1000) + 1
    }

    private fun getUserTitle(experience: Int): String {
        return when {
            experience < 500 -> "Python Newbie"
            experience < 1000 -> "Python Learner"
            experience < 2000 -> "Python Student"
            experience < 3000 -> "Python Practitioner"
            experience < 5000 -> "Python Developer"
            experience < 7500 -> "Python Expert"
            else -> "Python Master"
        }
    }

    // User actions
    fun showEditProfileDialog() {
        // In real app, this would show an edit dialog
        _error.value = "Edit profile dialog would open here"
    }

    fun navigateToSettings() {
        // Navigation to settings
        _error.value = "Settings screen would open here"
    }

    fun shareProgress() {
        viewModelScope.launch {
            val profile = _userProfile.value ?: return@launch
            val stats = _statistics.value ?: return@launch
            
            val shareText = buildString {
                append("🐍 My Python Learning Progress 🐍\n\n")
                append("Level: ${profile.level} (${profile.title})\n")
                append("Experience: ${profile.currentExp} XP\n\n")
                
                stats.forEach { stat ->
                    append("${stat.title}: ${stat.value}\n")
                }
                
                append("\n#PythonLearning #LearnPython")
            }
            
            // In real app, this would use Android's share intent
            _error.value = "Share: $shareText"
        }
    }

    fun showAllAchievements() {
        // Navigate to detailed achievements screen
        _error.value = "All achievements screen would open here"
    }

    fun showAllBadges() {
        // Navigate to detailed badges screen
        _error.value = "All badges screen would open here"
    }

    fun showResetProgressDialog() {
        // Show confirmation dialog for resetting progress
        _error.value = "Reset progress confirmation dialog would open here"
    }

    fun refreshProfile() {
        loadUserProfile()
    }
}
