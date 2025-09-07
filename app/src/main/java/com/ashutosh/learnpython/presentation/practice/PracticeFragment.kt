package com.ashutosh.learnpython.presentation.practice

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.ashutosh.learnpython.databinding.FragmentPracticeBinding
import com.ashutosh.learnpython.presentation.ui.practice.adapter.ChallengeAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class PracticeFragment : Fragment() {

    private var _binding: FragmentPracticeBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: PracticeViewModel by viewModels()
    private lateinit var challengeAdapter: ChallengeAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentPracticeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        setupClickListeners()
        observeViewModel()
        
        viewModel.loadChallenges()
    }

    private fun setupRecyclerView() {
        challengeAdapter = ChallengeAdapter { challenge ->
            // Navigate to code practice screen with challenge
            val action = PracticeFragmentDirections.actionPracticeToCodePractice(challenge.id)
            findNavController().navigate(action)
        }
        
        binding.recyclerViewChallenges.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = challengeAdapter
        }
    }

    private fun setupClickListeners() {
        binding.buttonQuickStart.setOnClickListener {
            viewModel.startQuickChallenge()
        }
        
        binding.buttonCategories.setOnClickListener {
            // Navigate to categories
        }
        
        binding.chipBeginner.setOnClickListener {
            viewModel.filterByDifficulty("BEGINNER")
        }
        
        binding.chipIntermediate.setOnClickListener {
            viewModel.filterByDifficulty("INTERMEDIATE")
        }
        
        binding.chipAdvanced.setOnClickListener {
            viewModel.filterByDifficulty("ADVANCED")
        }
        
        binding.chipAll.setOnClickListener {
            viewModel.clearFilters()
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.challenges.observe(viewLifecycleOwner) { challenges ->
                challengeAdapter.submitList(challenges)
                binding.emptyStateLayout.visibility = if (challenges.isEmpty()) View.VISIBLE else View.GONE
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
                binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
                binding.swipeRefreshLayout.isRefreshing = isLoading
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.error.observe(viewLifecycleOwner) { error ->
                error?.let {
                    // Show error message
                }
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.quickChallengeEvent.observe(viewLifecycleOwner) { challengeId ->
                challengeId?.let {
                    val action = PracticeFragmentDirections.actionPracticeToCodePractice(it)
                    findNavController().navigate(action)
                    viewModel.clearQuickChallengeEvent()
                }
            }
        }

        // Stats observation
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.userStats.observe(viewLifecycleOwner) { stats ->
                binding.textChallengesCompleted.text = stats.challengesCompleted.toString()
                binding.textTotalChallenges.text = stats.totalChallenges.toString()
                binding.textSuccessRate.text = "${stats.successRate}%"
                binding.progressBarStats.progress = stats.successRate
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
