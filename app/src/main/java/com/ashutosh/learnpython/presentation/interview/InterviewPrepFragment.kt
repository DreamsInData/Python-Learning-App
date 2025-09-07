package com.ashutosh.learnpython.presentation.interview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.google.android.material.tabs.TabLayoutMediator
import com.ashutosh.learnpython.R
import com.ashutosh.learnpython.databinding.FragmentInterviewPrepBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class InterviewPrepFragment : Fragment() {

    private var _binding: FragmentInterviewPrepBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: InterviewPrepViewModel by viewModels()
    
    private lateinit var pagerAdapter: InterviewPagerAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInterviewPrepBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupViewPager()
        observeViewModel()
        setupRefreshLayout()
        setupFab()
    }

    private fun setupViewPager() {
        pagerAdapter = InterviewPagerAdapter(this)
        binding.viewPager.adapter = pagerAdapter
        
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Categories"
                1 -> "Questions"
                2 -> "Bookmarks"
                else -> "Tab ${position + 1}"
            }
        }.attach()
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
                binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
                binding.swipeRefreshLayout.isRefreshing = isLoading
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.error.observe(viewLifecycleOwner) { error ->
                // Handle error display
                error?.let {
                    // Show error message
                }
            }
        }
    }

    private fun setupRefreshLayout() {
        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.refreshData()
        }
    }

    private fun setupFab() {
        binding.fabQuickPractice.setOnClickListener {
            // Navigate to quick practice
            viewModel.startQuickPractice()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }

    private inner class InterviewPagerAdapter(fragment: Fragment) : FragmentStateAdapter(fragment) {
        override fun getItemCount(): Int = 3

        override fun createFragment(position: Int): Fragment {
            return when (position) {
                0 -> InterviewCategoriesFragment()
                1 -> InterviewQuestionsFragment()
                2 -> InterviewBookmarksFragment()
                else -> InterviewCategoriesFragment()
            }
        }
    }
}
