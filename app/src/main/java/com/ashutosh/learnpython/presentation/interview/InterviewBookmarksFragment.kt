package com.ashutosh.learnpython.presentation.interview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.ashutosh.learnpython.databinding.FragmentInterviewBookmarksBinding
import com.ashutosh.learnpython.presentation.adapters.InterviewQuestionAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

@AndroidEntryPoint
class InterviewBookmarksFragment : Fragment() {

    private var _binding: FragmentInterviewBookmarksBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: InterviewPrepViewModel by activityViewModels()
    private lateinit var bookmarksAdapter: InterviewQuestionAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInterviewBookmarksBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        bookmarksAdapter = InterviewQuestionAdapter(
            onQuestionClick = { question ->
                // Navigate to question detail
            },
            onBookmarkClick = { question ->
                viewModel.toggleBookmark(question)
            }
        )
        
        binding.recyclerViewBookmarks.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = bookmarksAdapter
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.bookmarkedQuestions.collect { bookmarks ->
                bookmarksAdapter.submitList(bookmarks)
                binding.emptyStateLayout.visibility = if (bookmarks.isEmpty()) View.VISIBLE else View.GONE
                binding.textEmptyMessage.text = if (bookmarks.isEmpty()) {
                    "No bookmarked questions yet.\nBookmark questions to access them quickly!"
                } else ""
            }
        }

        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
                binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
