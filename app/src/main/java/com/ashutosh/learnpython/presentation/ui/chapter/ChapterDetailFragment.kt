package com.ashutosh.learnpython.presentation.ui.chapter

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.ashutosh.learnpython.databinding.FragmentChapterDetailBinding
import com.ashutosh.learnpython.presentation.ui.chapter.adapter.LessonAdapter
import com.ashutosh.learnpython.presentation.ui.chapter.adapter.QuizItemAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ChapterDetailFragment : Fragment() {
    
    private var _binding: FragmentChapterDetailBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: ChapterDetailViewModel by viewModels()
    private val args: ChapterDetailFragmentArgs by navArgs()
    
    private lateinit var lessonAdapter: LessonAdapter
    private lateinit var quizAdapter: QuizItemAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentChapterDetailBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerViews()
        observeViewModel()
        setupClickListeners()
        
        viewModel.loadChapterDetails(args.chapterId)
    }
    
    private fun setupRecyclerViews() {
        lessonAdapter = LessonAdapter { lesson ->
            val action = ChapterDetailFragmentDirections
                .actionChapterDetailToLesson(lesson.id)
            findNavController().navigate(action)
        }
        
        quizAdapter = QuizItemAdapter { quiz ->
            val action = ChapterDetailFragmentDirections
                .actionChapterDetailToQuiz(quiz.id)
            findNavController().navigate(action)
        }
        
        binding.recyclerViewLessons.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = lessonAdapter
        }
        
        binding.recyclerViewQuizzes.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = quizAdapter
        }
    }
    
    private fun observeViewModel() {
        viewModel.chapter.observe(viewLifecycleOwner) { chapter ->
            chapter?.let {
                binding.textViewChapterTitle.text = it.title
                binding.textViewChapterDescription.text = it.description
                binding.textViewDifficulty.text = it.difficulty
                binding.textViewDuration.text = "${it.estimatedDuration} min"
                
                // Set difficulty chip color
                binding.chipDifficulty.text = it.difficulty
                binding.chipDifficulty.setChipBackgroundColorResource(
                    when (it.difficulty) {
                        "BEGINNER" -> com.google.android.material.R.color.material_green_500
                        "INTERMEDIATE" -> com.google.android.material.R.color.material_orange_500
                        "ADVANCED" -> com.google.android.material.R.color.material_red_500
                        else -> com.google.android.material.R.color.material_grey_500
                    }
                )
            }
        }
        
        viewModel.lessons.observe(viewLifecycleOwner) { lessons ->
            lessonAdapter.submitList(lessons)
            binding.textViewLessonsCount.text = "${lessons.size} Lessons"
        }
        
        viewModel.quizzes.observe(viewLifecycleOwner) { quizzes ->
            quizAdapter.submitList(quizzes)
            binding.textViewQuizzesCount.text = "${quizzes.size} Quizzes"
        }
        
        viewModel.progress.observe(viewLifecycleOwner) { progress ->
            binding.progressBar.progress = progress.progressPercentage
            binding.textViewProgress.text = "${progress.completedItems}/${progress.totalItems} completed"
        }
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBarLoading.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        viewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                // Show error message
                binding.textViewError.text = it
                binding.textViewError.visibility = View.VISIBLE
            } ?: run {
                binding.textViewError.visibility = View.GONE
            }
        }
    }
    
    private fun setupClickListeners() {
        binding.fabStartLearning.setOnClickListener {
            viewModel.getNextLesson()?.let { lesson ->
                val action = ChapterDetailFragmentDirections
                    .actionChapterDetailToLesson(lesson.id)
                findNavController().navigate(action)
            }
        }
        
        binding.buttonTakeQuiz.setOnClickListener {
            viewModel.getFirstQuiz()?.let { quiz ->
                val action = ChapterDetailFragmentDirections
                    .actionChapterDetailToQuiz(quiz.id)
                findNavController().navigate(action)
            }
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
