package com.ashutosh.learnpython.presentation.ui.home

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.ashutosh.learnpython.databinding.FragmentHomeBinding
import com.ashutosh.learnpython.presentation.ui.home.adapter.ChapterAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class HomeFragment : Fragment() {
    
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: HomeViewModel by viewModels()
    private lateinit var chapterAdapter: ChapterAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        observeViewModel()
        setupClickListeners()
    }
    
    private fun setupRecyclerView() {
        chapterAdapter = ChapterAdapter { chapter ->
            // Navigate to chapter detail
            val action = HomeFragmentDirections.actionHomeToChapterDetail(chapter.id)
            findNavController().navigate(action)
        }
        
        binding.recyclerViewChapters.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = chapterAdapter
        }
    }
    
    private fun observeViewModel() {
        viewModel.chapters.observe(viewLifecycleOwner) { chapters ->
            chapterAdapter.submitList(chapters)
        }
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        viewModel.error.observe(viewLifecycleOwner) { error ->
            // Handle error display
            error?.let {
                // Show error message
            }
        }
        
        viewModel.userStats.observe(viewLifecycleOwner) { stats ->
            binding.textViewCompletedItems.text = "Completed: ${stats.completedItems}"
            binding.textViewTotalTime.text = "Time Spent: ${formatTime(stats.totalTimeSpent)}"
            binding.textViewAverageScore.text = "Average Score: ${String.format("%.1f%%", stats.averageScore)}"
        }
    }
    
    private fun setupClickListeners() {
        binding.buttonPractice.setOnClickListener {
            findNavController().navigate(HomeFragmentDirections.actionHomeToPractice())
        }
        
        binding.buttonInterview.setOnClickListener {
            findNavController().navigate(HomeFragmentDirections.actionHomeToInterview())
        }
    }
    
    private fun formatTime(milliseconds: Long): String {
        val hours = milliseconds / (1000 * 60 * 60)
        val minutes = (milliseconds % (1000 * 60 * 60)) / (1000 * 60)
        return "${hours}h ${minutes}m"
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
