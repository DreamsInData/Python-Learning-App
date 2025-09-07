package com.ashutosh.learnpython.presentation.ui.practice

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.amrdeveloper.codeview.CodeView
import com.ashutosh.learnpython.R
import com.ashutosh.learnpython.databinding.FragmentCodePracticeBinding
import com.ashutosh.learnpython.presentation.ui.practice.adapter.ChallengeAdapter
import com.ashutosh.learnpython.presentation.ui.practice.adapter.TestCaseAdapter
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class CodePracticeFragment : Fragment() {
    
    private var _binding: FragmentCodePracticeBinding? = null
    private val binding get() = _binding!!
    
    private val viewModel: CodePracticeViewModel by viewModels()
    
    private lateinit var challengeAdapter: ChallengeAdapter
    private lateinit var testCaseAdapter: TestCaseAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentCodePracticeBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupCodeEditor()
        setupRecyclerViews()
        observeViewModel()
        setupClickListeners()
        
        viewModel.loadChallenges()
    }
    
    private fun setupCodeEditor() {
        // Configure code editor with Python syntax highlighting
        binding.codeView.apply {
            setEnableLineNumber(true)
            setEnableAutoIndentation(true)
            setIndentationStarts(arrayOf("if", "def", "class", "for", "while", "with", "try", "except", "finally", "else", "elif"))
            setIndentationEnds(arrayOf("pass", "return", "break", "continue"))
            
            // Set Python syntax highlighting
            setPythonSyntaxHighlighting()
            
            // Set theme
            setCodeViewTheme(CodeView.THEME.MONOKAI)
            
            // Set font size
            setFontSize(14f)
        }
        
        // Set initial code template
        binding.codeView.setCode("""# Write your Python code here
def solution():
    # Your solution goes here
    pass

# Test your solution
if __name__ == "__main__":
    result = solution()
    print(result)""")
    }
    
    private fun setupRecyclerViews() {
        challengeAdapter = ChallengeAdapter { challenge ->
            viewModel.selectChallenge(challenge)
        }
        
        testCaseAdapter = TestCaseAdapter()
        
        binding.recyclerViewChallenges.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = challengeAdapter
        }
        
        binding.recyclerViewTestCases.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = testCaseAdapter
        }
    }
    
    private fun observeViewModel() {
        viewModel.challenges.observe(viewLifecycleOwner) { challenges ->
            challengeAdapter.submitList(challenges)
            
            if (challenges.isEmpty()) {
                binding.textViewNoChallenges.visibility = View.VISIBLE
                binding.recyclerViewChallenges.visibility = View.GONE
            } else {
                binding.textViewNoChallenges.visibility = View.GONE
                binding.recyclerViewChallenges.visibility = View.VISIBLE
            }
        }
        
        viewModel.selectedChallenge.observe(viewLifecycleOwner) { challenge ->
            challenge?.let {
                binding.layoutChallengeDetail.visibility = View.VISIBLE
                binding.layoutChallengeSelection.visibility = View.GONE
                
                binding.textViewChallengeTitle.text = it.title
                binding.textViewChallengeDescription.text = it.description
                binding.textViewDifficulty.text = it.difficulty
                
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
                
                // Set starter code
                binding.codeView.setCode(it.starterCode ?: getDefaultStarterCode())
                
                // Load test cases
                viewModel.loadTestCases(it.id)
            } ?: run {
                binding.layoutChallengeDetail.visibility = View.GONE
                binding.layoutChallengeSelection.visibility = View.VISIBLE
            }
        }
        
        viewModel.testCases.observe(viewLifecycleOwner) { testCases ->
            testCaseAdapter.submitList(testCases)
            binding.textViewTestCasesCount.text = "${testCases.size} Test Cases"
        }
        
        viewModel.codeOutput.observe(viewLifecycleOwner) { output ->
            binding.textViewOutput.text = output
            binding.layoutOutput.visibility = View.VISIBLE
            
            // Scroll to output
            binding.scrollViewOutput.fullScroll(View.FOCUS_DOWN)
        }
        
        viewModel.codeError.observe(viewLifecycleOwner) { error ->
            if (error.isNotEmpty()) {
                binding.textViewOutput.text = "Error:\n$error"
                binding.textViewOutput.setTextColor(
                    ContextCompat.getColor(requireContext(), R.color.error_text)
                )
                binding.layoutOutput.visibility = View.VISIBLE
            }
        }
        
        viewModel.testResults.observe(viewLifecycleOwner) { results ->
            results?.let {
                showTestResults(it)
            }
        }
        
        viewModel.isRunning.observe(viewLifecycleOwner) { isRunning ->
            binding.buttonRunCode.text = if (isRunning) "Running..." else "Run Code"
            binding.buttonRunCode.isEnabled = !isRunning
            binding.buttonSubmitSolution.isEnabled = !isRunning
            
            binding.progressBarRunning.visibility = if (isRunning) View.VISIBLE else View.GONE
        }
        
        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBarLoading.visibility = if (isLoading) View.VISIBLE else View.GONE
        }
        
        viewModel.error.observe(viewLifecycleOwner) { error ->
            error?.let {
                binding.textViewError.text = it
                binding.textViewError.visibility = View.VISIBLE
            } ?: run {
                binding.textViewError.visibility = View.GONE
            }
        }
        
        viewModel.submissionResult.observe(viewLifecycleOwner) { result ->
            result?.let {
                showSubmissionResult(it)
            }
        }
    }
    
    private fun setupClickListeners() {
        binding.buttonRunCode.setOnClickListener {
            val code = binding.codeView.text.toString()
            viewModel.runCode(code)
        }
        
        binding.buttonSubmitSolution.setOnClickListener {
            val code = binding.codeView.text.toString()
            viewModel.submitSolution(code)
        }
        
        binding.buttonResetCode.setOnClickListener {
            viewModel.selectedChallenge.value?.let { challenge ->
                binding.codeView.setCode(challenge.starterCode ?: getDefaultStarterCode())
                binding.layoutOutput.visibility = View.GONE
            }
        }
        
        binding.buttonSelectChallenge.setOnClickListener {
            viewModel.clearSelection()
        }
        
        binding.buttonHint.setOnClickListener {
            viewModel.selectedChallenge.value?.let { challenge ->
                showHint(challenge.hint)
            }
        }
        
        binding.fabToggleConsole.setOnClickListener {
            toggleConsole()
        }
    }
    
    private fun showTestResults(results: TestResults) {
        binding.layoutTestResults.visibility = View.VISIBLE
        
        binding.textViewTestsPassed.text = "${results.passedTests}/${results.totalTests} tests passed"
        binding.progressBarTests.progress = (results.passedTests * 100) / results.totalTests
        
        if (results.allTestsPassed) {
            binding.textViewTestStatus.text = "🎉 All tests passed!"
            binding.textViewTestStatus.setTextColor(
                ContextCompat.getColor(requireContext(), R.color.success_text)
            )
        } else {
            binding.textViewTestStatus.text = "❌ Some tests failed"
            binding.textViewTestStatus.setTextColor(
                ContextCompat.getColor(requireContext(), R.color.error_text)
            )
        }
        
        // Update test case adapter with results
        testCaseAdapter.updateTestResults(results.testCaseResults)
    }
    
    private fun showSubmissionResult(result: SubmissionResult) {
        val message = if (result.isSuccessful) {
            "🎉 Solution submitted successfully!\nScore: ${result.score}/100"
        } else {
            "❌ Solution failed some test cases.\nScore: ${result.score}/100"
        }
        
        binding.textViewSubmissionResult.text = message
        binding.layoutSubmissionResult.visibility = View.VISIBLE
        
        // Animate result appearance
        binding.layoutSubmissionResult.alpha = 0f
        binding.layoutSubmissionResult.animate()
            .alpha(1f)
            .setDuration(500)
            .start()
        
        // Auto-hide after 5 seconds
        binding.layoutSubmissionResult.postDelayed({
            binding.layoutSubmissionResult.animate()
                .alpha(0f)
                .setDuration(300)
                .withEndAction {
                    binding.layoutSubmissionResult.visibility = View.GONE
                }
        }, 5000)
    }
    
    private fun showHint(hint: String?) {
        hint?.let {
            binding.textViewHint.text = it
            binding.layoutHint.visibility = View.VISIBLE
            
            // Animate hint appearance
            binding.layoutHint.alpha = 0f
            binding.layoutHint.animate()
                .alpha(1f)
                .setDuration(300)
                .start()
        }
    }
    
    private fun toggleConsole() {
        val isVisible = binding.layoutOutput.visibility == View.VISIBLE
        if (isVisible) {
            binding.layoutOutput.visibility = View.GONE
            binding.fabToggleConsole.setImageResource(R.drawable.ic_keyboard_arrow_up)
        } else {
            binding.layoutOutput.visibility = View.VISIBLE
            binding.fabToggleConsole.setImageResource(R.drawable.ic_keyboard_arrow_down)
        }
    }
    
    private fun getDefaultStarterCode(): String {
        return """# Write your Python code here
def solution():
    # Your solution goes here
    pass

# Test your solution
if __name__ == "__main__":
    result = solution()
    print(result)"""
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
