package com.ashutosh.learnpython.presentation.ui.quiz

import android.animation.ValueAnimator
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import androidx.navigation.fragment.navArgs
import androidx.recyclerview.widget.LinearLayoutManager
import com.ashutosh.learnpython.R
import com.ashutosh.learnpython.databinding.FragmentQuizBinding
import com.ashutosh.learnpython.presentation.ui.quiz.adapter.QuizOptionAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class QuizFragment : Fragment() {
    
    private var _binding: FragmentQuizBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: QuizViewModel by viewModels()
    private val args: QuizFragmentArgs by navArgs()
    
    private lateinit var optionAdapter: QuizOptionAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentQuizBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        observeViewModel()
        setupClickListeners()
        
        viewModel.startQuiz(args.quizId)
    }
    
    private fun setupRecyclerView() {
        optionAdapter = QuizOptionAdapter { selectedOption ->
            viewModel.selectAnswer(selectedOption)
        }
        
        binding.recyclerViewOptions.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = optionAdapter
        }
    }
    
    private fun observeViewModel() {
        viewModel.quiz.observe(viewLifecycleOwner) { quiz ->
            quiz?.let {
                binding.textViewQuizTitle.text = it.title
                binding.textViewQuizDescription.text = it.description
                binding.textViewTotalQuestions.text = "${it.totalQuestions} Questions"
                
                // Set difficulty color
                binding.chipDifficulty.text = it.difficulty
                binding.chipDifficulty.setChipBackgroundColorResource(
                    when (it.difficulty) {
                        "EASY" -> R.color.difficulty_easy
                        "MEDIUM" -> R.color.difficulty_medium
                        "HARD" -> R.color.difficulty_hard
                        else -> R.color.difficulty_unknown
                    }
                )
                
                // Show time limit if available
                it.timeLimit?.let { timeLimit ->
                    binding.textViewTimeLimit.text = "$timeLimit min"
                    binding.textViewTimeLimit.visibility = View.VISIBLE
                    viewModel.startTimer(timeLimit * 60) // Convert to seconds
                } ?: run {
                    binding.textViewTimeLimit.visibility = View.GONE
                }
            }
        }
        
        viewModel.currentQuestion.observe(viewLifecycleOwner) { question ->
            question?.let {
                binding.textViewQuestionText.text = it.questionText
                binding.textViewQuestionType.text = it.type
                
                // Load options
                viewModel.loadQuestionOptions(it.id)
            }
        }
        
        viewModel.questionOptions.observe(viewLifecycleOwner) { options ->
            optionAdapter.submitList(options)
        }
        
        viewModel.quizProgress.observe(viewLifecycleOwner) { progress ->
            binding.textViewQuestionCounter.text = 
                "Question ${progress.currentQuestion} of ${progress.totalQuestions}"
            
            // Animate progress bar
            val animator = ValueAnimator.ofInt(binding.progressBarQuiz.progress, progress.progressPercentage)
            animator.duration = 300
            animator.addUpdateListener { animation ->
                binding.progressBarQuiz.progress = animation.animatedValue as Int
            }
            animator.start()
            
            binding.textViewProgress.text = "${progress.progressPercentage}%"
        }
        
        viewModel.selectedAnswer.observe(viewLifecycleOwner) { selectedOption ->
            selectedOption?.let {
                binding.buttonNext.isEnabled = true
                binding.buttonNext.text = if (viewModel.isLastQuestion()) "Finish Quiz" else "Next Question"
            }
        }
        
        viewModel.answerResult.observe(viewLifecycleOwner) { result ->
            result?.let {
                showAnswerFeedback(it.isCorrect, it.explanation)
            }
        }
        
        viewModel.quizResults.observe(viewLifecycleOwner) { results ->
            results?.let {
                showQuizResults(it)
            }
        }
        
        viewModel.timeRemaining.observe(viewLifecycleOwner) { timeRemaining ->
            if (timeRemaining > 0) {
                val minutes = timeRemaining / 60
                val seconds = timeRemaining % 60
                binding.textViewTimer.text = String.format("%02d:%02d", minutes, seconds)
                
                // Change color when time is running out
                val color = if (timeRemaining <= 60) {
                    ContextCompat.getColor(requireContext(), R.color.timer_warning)
                } else {
                    ContextCompat.getColor(requireContext(), R.color.timer_normal)
                }
                binding.textViewTimer.setTextColor(color)
            } else {
                // Time's up!
                binding.textViewTimer.text = "00:00"
                binding.textViewTimer.setTextColor(
                    ContextCompat.getColor(requireContext(), R.color.timer_expired)
                )
                viewModel.finishQuiz()
            }
        }
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBarLoading.visibility = if (isLoading) View.VISIBLE else View.GONE
            binding.layoutQuizContent.visibility = if (isLoading) View.GONE else View.VISIBLE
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
        binding.buttonNext.setOnClickListener {
            if (viewModel.isLastQuestion()) {
                viewModel.finishQuiz()
            } else {
                viewModel.nextQuestion()
            }
        }
        
        binding.buttonPrevious.setOnClickListener {
            viewModel.previousQuestion()
        }
        
        binding.buttonSubmit.setOnClickListener {
            viewModel.submitAnswer()
        }
        
        binding.buttonRetry.setOnClickListener {
            viewModel.restartQuiz()
        }
        
        binding.buttonFinish.setOnClickListener {
            findNavController().navigateUp()
        }
    }
    
    private fun showAnswerFeedback(isCorrect: Boolean, explanation: String) {
        binding.layoutAnswerFeedback.visibility = View.VISIBLE
        
        if (isCorrect) {
            binding.textViewFeedbackTitle.text = "✅ Correct!"
            binding.textViewFeedbackTitle.setTextColor(
                ContextCompat.getColor(requireContext(), R.color.feedback_correct)
            )
            binding.cardAnswerFeedback.setCardBackgroundColor(
                ContextCompat.getColor(requireContext(), R.color.feedback_correct_background)
            )
        } else {
            binding.textViewFeedbackTitle.text = "❌ Incorrect"
            binding.textViewFeedbackTitle.setTextColor(
                ContextCompat.getColor(requireContext(), R.color.feedback_incorrect)
            )
            binding.cardAnswerFeedback.setCardBackgroundColor(
                ContextCompat.getColor(requireContext(), R.color.feedback_incorrect_background)
            )
        }
        
        binding.textViewFeedbackExplanation.text = explanation
        
        // Animate feedback appearance
        binding.layoutAnswerFeedback.alpha = 0f
        binding.layoutAnswerFeedback.animate()
            .alpha(1f)
            .setDuration(300)
            .start()
    }
    
    private fun showQuizResults(results: QuizResults) {
        binding.layoutQuizContent.visibility = View.GONE
        binding.layoutQuizResults.visibility = View.VISIBLE
        
        binding.textViewFinalScore.text = "${results.scorePercentage}%"
        binding.textViewCorrectAnswers.text = "${results.correctAnswers}/${results.totalQuestions}"
        binding.textViewTimeTaken.text = results.timeTaken
        
        // Set result message based on score
        val (message, color) = when {
            results.scorePercentage >= 90 -> "🏆 Excellent!" to R.color.result_excellent
            results.scorePercentage >= 80 -> "🎉 Great Job!" to R.color.result_great
            results.scorePercentage >= 70 -> "👍 Good Work!" to R.color.result_good
            results.scorePercentage >= 60 -> "📚 Keep Learning!" to R.color.result_okay
            else -> "💪 Try Again!" to R.color.result_retry
        }
        
        binding.textViewResultMessage.text = message
        binding.textViewResultMessage.setTextColor(ContextCompat.getColor(requireContext(), color))
        
        // Show/hide retry button based on score
        binding.buttonRetry.visibility = if (results.scorePercentage < results.passingScore) {
            View.VISIBLE
        } else {
            View.GONE
        }
        
        // Animate results appearance
        binding.layoutQuizResults.alpha = 0f
        binding.layoutQuizResults.animate()
            .alpha(1f)
            .setDuration(500)
            .start()
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
