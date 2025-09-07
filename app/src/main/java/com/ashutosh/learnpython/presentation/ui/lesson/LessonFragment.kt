package com.ashutosh.learnpython.presentation.ui.lesson

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.text.HtmlCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.ashutosh.learnpython.databinding.FragmentLessonBinding
import com.ashutosh.learnpython.presentation.ui.lesson.adapter.CodeExampleAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LessonFragment : Fragment() {
    
    private var _binding: FragmentLessonBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: LessonViewModel by viewModels()
    private val args: LessonFragmentArgs by navArgs()
    
    private lateinit var codeExampleAdapter: CodeExampleAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLessonBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        observeViewModel()
        setupClickListeners()
        
        viewModel.loadLesson(args.lessonId)
    }
    
    private fun setupRecyclerView() {
        codeExampleAdapter = CodeExampleAdapter()
        
        binding.recyclerViewCodeExamples.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = codeExampleAdapter
        }
    }
    
    private fun observeViewModel() {
        viewModel.lesson.observe(viewLifecycleOwner) { lesson ->
            lesson?.let {
                binding.textViewLessonTitle.text = it.title
                
                // Display content with HTML formatting
                binding.textViewLessonContent.text = HtmlCompat.fromHtml(
                    it.content,
                    HtmlCompat.FROM_HTML_MODE_LEGACY
                )
                
                binding.textViewDuration.text = "${it.estimatedDuration} min"
                binding.textViewType.text = it.type.replace("_", " ").lowercase()
                    .replaceFirstChar { char -> char.uppercase() }
                
                // Show code examples if available
                if (it.codeExamples.isNotEmpty()) {
                    codeExampleAdapter.submitList(it.codeExamples)
                    binding.layoutCodeExamples.visibility = View.VISIBLE
                } else {
                    binding.layoutCodeExamples.visibility = View.GONE
                }
                
                // Show key points if available
                if (it.keyPoints.isNotEmpty()) {
                    setupKeyPoints(it.keyPoints)
                    binding.layoutKeyPoints.visibility = View.VISIBLE
                } else {
                    binding.layoutKeyPoints.visibility = View.GONE
                }
                
                // Update completion status
                binding.buttonMarkComplete.text = if (it.isCompleted) "Completed ✓" else "Mark as Complete"
                binding.buttonMarkComplete.isEnabled = !it.isCompleted
            }
        }
        
        viewModel.navigationData.observe(viewLifecycleOwner) { navData ->
            binding.buttonPrevious.isEnabled = navData.hasPrevious
            binding.buttonNext.isEnabled = navData.hasNext
            
            binding.textViewLessonProgress.text = 
                "Lesson ${navData.currentPosition} of ${navData.totalLessons}"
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
        
        viewModel.lessonCompleted.observe(viewLifecycleOwner) { completed ->
            if (completed) {
                binding.buttonMarkComplete.text = "Completed ✓"
                binding.buttonMarkComplete.isEnabled = false
                
                // Show completion animation or message
                showCompletionMessage()
            }
        }
    }
    
    private fun setupClickListeners() {
        binding.buttonMarkComplete.setOnClickListener {
            viewModel.markLessonComplete()
        }
        
        binding.buttonPrevious.setOnClickListener {
            viewModel.getPreviousLesson()?.let { previousLessonId ->
                val action = LessonFragmentDirections
                    .actionLessonToLesson(previousLessonId)
                findNavController().navigate(action)
            }
        }
        
        binding.buttonNext.setOnClickListener {
            viewModel.getNextLesson()?.let { nextLessonId ->
                val action = LessonFragmentDirections
                    .actionLessonToLesson(nextLessonId)
                findNavController().navigate(action)
            } ?: run {
                // No more lessons, go back to chapter
                findNavController().navigateUp()
            }
        }
        
        binding.fabPractice.setOnClickListener {
            // Navigate to practice mode with current lesson context
            val action = LessonFragmentDirections.actionLessonToPractice()
            findNavController().navigate(action)
        }
    }
    
    private fun setupKeyPoints(keyPoints: List<String>) {
        binding.layoutKeyPointsList.removeAllViews()
        
        keyPoints.forEachIndexed { index, point ->
            val pointView = LayoutInflater.from(context)
                .inflate(com.ashutosh.learnpython.R.layout.item_key_point, binding.layoutKeyPointsList, false)
            
            val textView = pointView.findViewById<android.widget.TextView>(com.ashutosh.learnpython.R.id.text_view_point)
            textView.text = "• $point"
            
            binding.layoutKeyPointsList.addView(pointView)
        }
    }
    
    private fun showCompletionMessage() {
        binding.textViewCompletionMessage.visibility = View.VISIBLE
        binding.textViewCompletionMessage.text = "🎉 Lesson completed! Great job!"
        
        // Animate the message
        binding.textViewCompletionMessage.alpha = 0f
        binding.textViewCompletionMessage.animate()
            .alpha(1f)
            .setDuration(500)
            .withEndAction {
                // Hide after 3 seconds
                binding.textViewCompletionMessage.animate()
                    .alpha(0f)
                    .setDuration(500)
                    .setStartDelay(2500)
                    .withEndAction {
                        binding.textViewCompletionMessage.visibility = View.GONE
                    }
            }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
