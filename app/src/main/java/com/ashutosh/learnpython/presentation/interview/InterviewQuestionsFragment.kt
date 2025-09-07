package com.ashutosh.learnpython.presentation.interview

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.ashutosh.learnpython.databinding.FragmentInterviewQuestionsBinding
import com.ashutosh.learnpython.presentation.adapters.InterviewQuestionAdapter
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.launch

@AndroidEntryPoint
class InterviewQuestionsFragment : Fragment() {

    private var _binding: FragmentInterviewQuestionsBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: InterviewPrepViewModel by activityViewModels()
    private lateinit var questionsAdapter: InterviewQuestionAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentInterviewQuestionsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        observeViewModel()
    }

    private fun setupRecyclerView() {
        questionsAdapter = InterviewQuestionAdapter(
            onQuestionClick = { question ->
                // Navigate to question detail or expand
            },
            onBookmarkClick = { question ->
                viewModel.toggleBookmark(question)
            }
        )
        
        binding.recyclerViewQuestions.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = questionsAdapter
        }
    }

    private fun observeViewModel() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewModel.questions.collect { questions ->
                questionsAdapter.submitList(questions)
                binding.emptyStateLayout.visibility = if (questions.isEmpty()) View.VISIBLE else View.GONE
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
