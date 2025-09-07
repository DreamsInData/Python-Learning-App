package com.ashutosh.learnpython.presentation.ui.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.github.mikephil.charting.animation.Easing
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry
import com.github.mikephil.charting.utils.ColorTemplate
import com.ashutosh.learnpython.databinding.FragmentProfileBinding
import com.ashutosh.learnpython.presentation.ui.profile.adapter.AchievementAdapter
import com.ashutosh.learnpython.presentation.ui.profile.adapter.BadgeAdapter
import com.ashutosh.learnpython.presentation.ui.profile.adapter.StatisticsAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileFragment : Fragment() {
    
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: ProfileViewModel by viewModels()
    
    private lateinit var achievementAdapter: AchievementAdapter
    private lateinit var badgeAdapter: BadgeAdapter
    private lateinit var statisticsAdapter: StatisticsAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerViews()
        setupChart()
        observeViewModel()
        setupClickListeners()
        
        viewModel.loadUserProfile()
    }
    
    private fun setupRecyclerViews() {
        achievementAdapter = AchievementAdapter { achievement ->
            showAchievementDetail(achievement)
        }
        
        badgeAdapter = BadgeAdapter { badge ->
            showBadgeDetail(badge)
        }
        
        statisticsAdapter = StatisticsAdapter()
        
        binding.recyclerViewAchievements.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = achievementAdapter
        }
        
        binding.recyclerViewBadges.apply {
            layoutManager = GridLayoutManager(context, 3)
            adapter = badgeAdapter
        }
        
        binding.recyclerViewStatistics.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = statisticsAdapter
        }
    }
    
    private fun setupChart() {
        binding.chartProgress.apply {
            setUsePercentValues(true)
            description.isEnabled = false
            setExtraOffsets(5f, 10f, 5f, 5f)
            dragDecelerationFrictionCoef = 0.95f
            isDrawHoleEnabled = true
            setHoleColor(android.graphics.Color.WHITE)
            setTransparentCircleColor(android.graphics.Color.WHITE)
            setTransparentCircleAlpha(110)
            holeRadius = 58f
            transparentCircleRadius = 61f
            setDrawCenterText(true)
            rotationAngle = 0f
            isRotationEnabled = true
            isHighlightPerTapEnabled = true
            
            // Configure legend
            legend.isEnabled = true
            legend.verticalAlignment = com.github.mikephil.charting.components.Legend.LegendVerticalAlignment.TOP
            legend.horizontalAlignment = com.github.mikephil.charting.components.Legend.LegendHorizontalAlignment.RIGHT
            legend.orientation = com.github.mikephil.charting.components.Legend.LegendOrientation.VERTICAL
            legend.setDrawInside(false)
            legend.xEntrySpace = 7f
            legend.yEntrySpace = 0f
            legend.yOffset = 0f
        }
    }
    
    private fun observeViewModel() {
        viewModel.userProfile.observe(viewLifecycleOwner) { profile ->
            profile?.let {
                binding.textViewUserName.text = it.name ?: "Python Learner"
                binding.textViewUserLevel.text = "Level ${it.level}"
                binding.textViewUserTitle.text = it.title ?: "Beginner Pythonista"
                binding.textViewJoinDate.text = "Member since ${it.joinDate}"
                
                // Update user avatar
                binding.imageViewAvatar.setImageResource(it.avatarResId ?: com.ashutosh.learnpython.R.drawable.ic_profile)
                
                // Update progress info
                binding.textViewExperience.text = "${it.currentExp}/${it.expToNextLevel} XP"
                binding.progressBarLevel.progress = (it.currentExp * 100) / it.expToNextLevel
            }
        }
        
        viewModel.achievements.observe(viewLifecycleOwner) { achievements ->
            achievementAdapter.submitList(achievements)
            binding.textViewAchievementsCount.text = "${achievements.filter { it.isUnlocked }.size}/${achievements.size}"
        }
        
        viewModel.badges.observe(viewLifecycleOwner) { badges ->
            badgeAdapter.submitList(badges)
            binding.textViewBadgesCount.text = "${badges.filter { it.isEarned }.size}/${badges.size}"
        }
        
        viewModel.statistics.observe(viewLifecycleOwner) { stats ->
            statisticsAdapter.submitList(stats)
            updateProgressChart(stats)
        }
        
        viewModel.learningStreak.observe(viewLifecycleOwner) { streak ->
            binding.textViewCurrentStreak.text = "${streak.currentDays} days"
            binding.textViewBestStreak.text = "Best: ${streak.bestDays} days"
            
            // Update streak calendar view
            updateStreakCalendar(streak)
        }
        
        viewModel.weeklyGoal.observe(viewLifecycleOwner) { goal ->
            binding.textViewWeeklyGoal.text = "${goal.completedMinutes}/${goal.targetMinutes} min"
            binding.progressBarWeeklyGoal.progress = (goal.completedMinutes * 100) / goal.targetMinutes
            
            val percentage = (goal.completedMinutes * 100) / goal.targetMinutes
            binding.textViewGoalPercentage.text = "$percentage%"
        }
        
        viewModel.recentActivity.observe(viewLifecycleOwner) { activities ->
            if (activities.isNotEmpty()) {
                binding.textViewLastActivity.text = "Last active: ${activities.first().timestamp}"
                binding.textViewActivitySummary.text = activities.take(3).joinToString("\n") { 
                    "• ${it.description}" 
                }
                binding.layoutRecentActivity.visibility = View.VISIBLE
            } else {
                binding.layoutRecentActivity.visibility = View.GONE
            }
        }
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBarLoading.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.scrollViewContent.visibility = if (isLoading) View.GONE else View.VISIBLE
        }
        
        viewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                binding.textViewError.text = it
                binding.textViewError.visibility = View.VISIBLE
            } ?: run {
                binding.textViewError.visibility = View.GONE
            }
        }
    }
    
    private fun setupClickListeners() {
        binding.buttonEditProfile.setOnClickListener {
            // Show edit profile dialog
            viewModel.showEditProfileDialog()
        }
        
        binding.buttonSettings.setOnClickListener {
            // Navigate to settings
            viewModel.navigateToSettings()
        }
        
        binding.buttonShareProgress.setOnClickListener {
            // Share progress on social media
            viewModel.shareProgress()
        }
        
        binding.cardViewAchievements.setOnClickListener {
            expandSection(binding.layoutAchievementsExpanded, binding.iconAchievementsExpand)
        }
        
        binding.cardViewBadges.setOnClickListener {
            expandSection(binding.layoutBadgesExpanded, binding.iconBadgesExpand)
        }
        
        binding.cardViewStatistics.setOnClickListener {
            expandSection(binding.layoutStatisticsExpanded, binding.iconStatisticsExpand)
        }
        
        binding.buttonViewAllAchievements.setOnClickListener {
            viewModel.showAllAchievements()
        }
        
        binding.buttonViewAllBadges.setOnClickListener {
            viewModel.showAllBadges()
        }
        
        binding.buttonResetProgress.setOnClickListener {
            viewModel.showResetProgressDialog()
        }
    }
    
    private fun updateProgressChart(statistics: List<UserStatistic>) {
        val entries = mutableListOf<PieEntry>()
        
        statistics.forEach { stat ->
            when (stat.type) {
                "CHAPTERS_COMPLETED" -> entries.add(PieEntry(stat.value.toFloat(), "Chapters"))
                "LESSONS_COMPLETED" -> entries.add(PieEntry(stat.value.toFloat(), "Lessons"))
                "QUIZZES_PASSED" -> entries.add(PieEntry(stat.value.toFloat(), "Quizzes"))
                "CHALLENGES_SOLVED" -> entries.add(PieEntry(stat.value.toFloat(), "Challenges"))
            }
        }
        
        val dataSet = PieDataSet(entries, "Learning Progress")
        dataSet.colors = ColorTemplate.MATERIAL_COLORS.toList()
        dataSet.valueTextSize = 11f
        dataSet.valueTextColor = android.graphics.Color.WHITE
        
        val data = PieData(dataSet)
        data.setValueFormatter(object : com.github.mikephil.charting.formatter.ValueFormatter() {
            override fun getFormattedValue(value: Float): String {
                return "${value.toInt()}"
            }
        })
        
        binding.chartProgress.data = data
        binding.chartProgress.highlightValues(null)
        binding.chartProgress.invalidate()
        
        // Animate chart
        binding.chartProgress.animateY(1400, Easing.EaseInOutQuad)
    }
    
    private fun updateStreakCalendar(streak: LearningStreak) {
        // Update streak calendar with visual indicators
        // This would typically use a custom calendar view
        binding.textViewStreakInfo.text = """
            Current streak: ${streak.currentDays} days
            This week: ${streak.thisWeekDays} days
            This month: ${streak.thisMonthDays} days
        """.trimIndent()
    }
    
    private fun expandSection(layout: View, icon: android.widget.ImageView) {
        val isExpanded = layout.visibility == View.VISIBLE
        
        if (isExpanded) {
            layout.visibility = View.GONE
            icon.animate().rotation(0f).setDuration(200)
        } else {
            layout.visibility = View.VISIBLE
            icon.animate().rotation(180f).setDuration(200)
        }
    }
    
    private fun showAchievementDetail(achievement: Achievement) {
        // Show achievement detail dialog
        val dialog = AchievementDetailDialog.newInstance(achievement)
        dialog.show(parentFragmentManager, "achievement_detail")
    }
    
    private fun showBadgeDetail(badge: Badge) {
        // Show badge detail dialog
        val dialog = BadgeDetailDialog.newInstance(badge)
        dialog.show(parentFragmentManager, "badge_detail")
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
