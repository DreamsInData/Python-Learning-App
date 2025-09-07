package com.ashutosh.learnpython.presentation.codepractice

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashutosh.learnpython.domain.model.ExecutionResult
import com.ashutosh.learnpython.data.service.PythonExecutionResult
import com.ashutosh.learnpython.data.service.PythonExecutionService
import com.ashutosh.learnpython.data.repository.CodingChallengeRepository
import com.ashutosh.learnpython.domain.model.CodingChallenge
import com.ashutosh.learnpython.domain.model.TestCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class CodeExecutionState(
    val isExecuting: Boolean = false,
    val result: ExecutionResult? = null,
    val testResults: List<TestCaseResult> = emptyList(),
    val allTestsPassed: Boolean = false
)

data class TestCaseResult(
    val testCase: TestCase,
    val passed: Boolean,
    val actualOutput: String,
    val expectedOutput: String,
    val executionTime: Long
)

@HiltViewModel
class CodePracticeViewModel @Inject constructor(
    private val pythonExecutionService: PythonExecutionService,
    private val codingChallengeRepository: CodingChallengeRepository
) : ViewModel() {

    private val _currentChallenge = MutableStateFlow<CodingChallenge?>(null)
    val currentChallenge: StateFlow<CodingChallenge?> = _currentChallenge.asStateFlow()

    private val _userCode = MutableStateFlow("")
    val userCode: StateFlow<String> = _userCode.asStateFlow()

    private val _executionState = MutableStateFlow(CodeExecutionState())
    val executionState: StateFlow<CodeExecutionState> = _executionState.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error.asStateFlow()

    private val _hints = MutableStateFlow<List<String>>(emptyList())
    val hints: StateFlow<List<String>> = _hints.asStateFlow()

    private val _showSolution = MutableStateFlow(false)
    val showSolution: StateFlow<Boolean> = _showSolution.asStateFlow()

    fun loadChallenge(challengeId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null
            try {
                codingChallengeRepository.getChallengeById(challengeId).collect { challenge ->
                    _currentChallenge.value = challenge
                    _userCode.value = challenge?.template ?: ""
                    _hints.value = challenge?.hints ?: emptyList()
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Failed to load challenge"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun updateCode(code: String) {
        _userCode.value = code
        _showSolution.value = false
    }

    fun executeCode() {
        viewModelScope.launch {
            _executionState.value = _executionState.value.copy(isExecuting = true)
            
            try {
                val pyResult = pythonExecutionService.executeCode(_userCode.value)
                val result = ExecutionResult(
                    isSuccess = pyResult.isSuccess,
                    output = pyResult.output,
                    error = pyResult.error,
                    executionTimeMs = pyResult.executionTime
                )
                _executionState.value = _executionState.value.copy(
                    isExecuting = false,
                    result = result
                )
            } catch (e: Exception) {
                _executionState.value = _executionState.value.copy(
                    isExecuting = false,
                    result = ExecutionResult(
                        output = "",
                        error = e.message ?: "Execution failed",
                        isSuccess = false
                    )
                )
            }
        }
    }

    fun runTests() {
        viewModelScope.launch {
            val challenge = _currentChallenge.value ?: return@launch
            _executionState.value = _executionState.value.copy(isExecuting = true)
            
            try {
                val testResults = mutableListOf<TestCaseResult>()
                var allPassed = true
                
                for (testCase in challenge.testCases) {
                    val testCode = buildTestCode(_userCode.value, testCase)
                    val pyResult = pythonExecutionService.executeCode(testCode)
                    
                    val passed = if (pyResult.isSuccess) {
                        pyResult.output.trim() == testCase.expectedOutput.trim()
                    } else {
                        false
                    }
                    
                    if (!passed) allPassed = false
                    
                    testResults.add(
                        TestCaseResult(
                            testCase = testCase,
                            passed = passed,
                            actualOutput = pyResult.output.trim(),
                            expectedOutput = testCase.expectedOutput.trim(),
                            executionTime = pyResult.executionTime
                        )
                    )
                }
                
                _executionState.value = _executionState.value.copy(
                    isExecuting = false,
                    testResults = testResults,
                    allTestsPassed = allPassed
                )
                
                // Update challenge progress if all tests passed
                if (allPassed) {
                    markChallengeCompleted()
                }
                
            } catch (e: Exception) {
                _executionState.value = _executionState.value.copy(
                    isExecuting = false,
                    result = ExecutionResult(
                        output = "",
                        error = e.message ?: "Test execution failed",
                        isSuccess = false
                    )
                )
            }
        }
    }

    fun checkSyntax() {
        viewModelScope.launch {
            _executionState.value = _executionState.value.copy(isExecuting = true)
            
            try {
                val pyResult = pythonExecutionService.checkSyntax(_userCode.value)
                val result = ExecutionResult(
                    isSuccess = pyResult.isSuccess,
                    output = pyResult.output,
                    error = pyResult.error,
                    executionTimeMs = pyResult.executionTime
                )
                _executionState.value = _executionState.value.copy(
                    isExecuting = false,
                    result = result
                )
            } catch (e: Exception) {
                _executionState.value = _executionState.value.copy(
                    isExecuting = false,
                    result = ExecutionResult(
                        output = "",
                        error = e.message ?: "Syntax check failed",
                        isSuccess = false
                    )
                )
            }
        }
    }

    fun showHint(index: Int) {
        val currentHints = _hints.value.toMutableList()
        if (index < currentHints.size) {
            // Mark hint as revealed (you might want to track this differently)
        }
    }

    fun showSolution() {
        _showSolution.value = true
    }

    fun resetCode() {
        val challenge = _currentChallenge.value
        _userCode.value = challenge?.template ?: ""
        _executionState.value = CodeExecutionState()
        _showSolution.value = false
    }

    fun clearError() {
        _error.value = null
    }

    private fun buildTestCode(userCode: String, testCase: TestCase): String {
        return buildString {
            appendLine(userCode)
            appendLine()
            appendLine("# Test case")
            appendLine("try:")
            appendLine("    result = ${testCase.input}")
            appendLine("    print(result)")
            appendLine("except Exception as e:")
            appendLine("    print(f'Error: {e}')")
        }
    }

    private suspend fun markChallengeCompleted() {
        try {
            _currentChallenge.value?.let { challenge ->
                codingChallengeRepository.markChallengeCompleted(challenge.id)
            }
        } catch (e: Exception) {
            // Log error but don't fail the overall operation
        }
    }

    suspend fun getAvailableModules(): List<String> {
        return pythonExecutionService.getAvailableModules()
    }

    suspend fun getPythonVersion(): String {
        return pythonExecutionService.getPythonVersion()
    }
}
