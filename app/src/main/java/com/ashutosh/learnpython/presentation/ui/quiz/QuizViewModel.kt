package com.ashutosh.learnpython.presentation.ui.quiz

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ashutosh.learnpython.data.database.entities.Option
import com.ashutosh.learnpython.data.database.entities.Question
import com.ashutosh.learnpython.data.database.entities.Quiz
import com.ashutosh.learnpython.data.repository.QuestionRepository
import com.ashutosh.learnpython.data.repository.QuizRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

data class QuizProgress(
    val currentQuestion: Int,
    val totalQuestions: Int,
    val progressPercentage: Int
)

data class AnswerResult(
    val isCorrect: Boolean,
    val explanation: String,
    val correctOption: Option?
)

data class QuizResults(
    val scorePercentage: Int,
    val correctAnswers: Int,
    val totalQuestions: Int,
    val timeTaken: String,
    val passingScore: Int,
    val isPassed: Boolean
)

@HiltViewModel
class QuizViewModel @Inject constructor(
    private val quizRepository: QuizRepository,
    private val questionRepository: QuestionRepository
) : ViewModel() {

    private val _quiz = MutableLiveData<Quiz?>()
    val quiz: LiveData<Quiz?> = _quiz

    private val _currentQuestion = MutableLiveData<Question?>()
    val currentQuestion: LiveData<Question?> = _currentQuestion

    private val _questionOptions = MutableLiveData<List<Option>>()
    val questionOptions: LiveData<List<Option>> = _questionOptions

    private val _selectedAnswer = MutableLiveData<Option?>()
    val selectedAnswer: LiveData<Option?> = _selectedAnswer

    private val _quizProgress = MutableLiveData<QuizProgress>()
    val quizProgress: LiveData<QuizProgress> = _quizProgress

    private val _answerResult = MutableLiveData<AnswerResult?>()
    val answerResult: LiveData<AnswerResult?> = _answerResult

    private val _quizResults = MutableLiveData<QuizResults?>()
    val quizResults: LiveData<QuizResults?> = _quizResults

    private val _timeRemaining = MutableLiveData<Int>()
    val timeRemaining: LiveData<Int> = _timeRemaining

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private val _error = MutableLiveData<String?>()
    val error: LiveData<String?> = _error

    // Quiz state
    private var questions: List<Question> = emptyList()
    private var currentQuestionIndex = 0
    private var userAnswers: MutableMap<String, Option> = mutableMapOf()
    private var correctAnswers = 0
    private var quizStartTime = 0L
    private var timerJob: Job? = null

    fun startQuiz(quizId: String) {
        viewModelScope.launch {
            _isLoading.value = true
            _error.value = null

            try {
                // Load quiz details
                val quiz = quizRepository.getQuizById(quizId)
                if (quiz == null) {
                    _error.value = "Quiz not found"
                    return@launch
                }

                _quiz.value = quiz
                quizStartTime = System.currentTimeMillis()

                // Load questions
                questionRepository.getQuestionsByQuiz(quizId).collect { questionList ->
                    questions = questionList.shuffled() // Randomize questions
                    if (questions.isNotEmpty()) {
                        currentQuestionIndex = 0
                        loadCurrentQuestion()
                        updateProgress()
                    } else {
                        _error.value = "No questions found for this quiz"
                    }
                }

            } catch (e: Exception) {
                _error.value = "Failed to start quiz: ${e.message}"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun startTimer(totalTimeInSeconds: Int) {
        timerJob?.cancel()
        timerJob = viewModelScope.launch {
            var timeLeft = totalTimeInSeconds
            
            while (timeLeft > 0) {
                _timeRemaining.value = timeLeft
                delay(1000)
                timeLeft--
            }
            
            _timeRemaining.value = 0
            // Auto-submit when time is up
            finishQuiz()
        }
    }

    private fun loadCurrentQuestion() {
        if (currentQuestionIndex < questions.size) {
            val question = questions[currentQuestionIndex]
            _currentQuestion.value = question
            loadQuestionOptions(question.id)
            
            // Clear previous selection
            _selectedAnswer.value = null
            _answerResult.value = null
        }
    }

    fun loadQuestionOptions(questionId: String) {
        viewModelScope.launch {
            try {
                questionRepository.getQuestionOptions(questionId).collect { options ->
                    _questionOptions.value = options.shuffled() // Randomize options
                }
            } catch (e: Exception) {
                _error.value = "Failed to load options: ${e.message}"
            }
        }
    }

    fun selectAnswer(option: Option) {
        _selectedAnswer.value = option
        
        // Store user's answer
        val questionId = _currentQuestion.value?.id ?: return
        userAnswers[questionId] = option
    }

    fun submitAnswer() {
        val currentQuestion = _currentQuestion.value ?: return
        val selectedOption = _selectedAnswer.value ?: return
        
        viewModelScope.launch {
            try {
                // Check if answer is correct
                val correctOption = _questionOptions.value?.find { it.isCorrect }
                val isCorrect = selectedOption.isCorrect
                
                if (isCorrect) {
                    correctAnswers++
                }
                
                // Show feedback
                _answerResult.value = AnswerResult(
                    isCorrect = isCorrect,
                    explanation = correctOption?.explanation ?: currentQuestion.explanation ?: "",
                    correctOption = correctOption
                )
                
            } catch (e: Exception) {
                _error.value = "Failed to submit answer: ${e.message}"
            }
        }
    }

    fun nextQuestion() {
        currentQuestionIndex++
        if (currentQuestionIndex < questions.size) {
            loadCurrentQuestion()
            updateProgress()
        }
    }

    fun previousQuestion() {
        if (currentQuestionIndex > 0) {
            currentQuestionIndex--
            loadCurrentQuestion()
            updateProgress()
            
            // Restore previous answer if exists
            val questionId = _currentQuestion.value?.id
            questionId?.let { id ->
                _selectedAnswer.value = userAnswers[id]
            }
        }
    }

    fun isLastQuestion(): Boolean {
        return currentQuestionIndex >= questions.size - 1
    }

    fun finishQuiz() {
        timerJob?.cancel()
        
        val quiz = _quiz.value ?: return
        val totalQuestions = questions.size
        val scorePercentage = if (totalQuestions > 0) {
            (correctAnswers * 100) / totalQuestions
        } else 0
        
        val timeTaken = formatTime(System.currentTimeMillis() - quizStartTime)
        val isPassed = scorePercentage >= quiz.passingScore
        
        val results = QuizResults(
            scorePercentage = scorePercentage,
            correctAnswers = correctAnswers,
            totalQuestions = totalQuestions,
            timeTaken = timeTaken,
            passingScore = quiz.passingScore,
            isPassed = isPassed
        )
        
        _quizResults.value = results
        
        // Save quiz results
        saveQuizResults(quiz, results)
    }

    private fun saveQuizResults(quiz: Quiz, results: QuizResults) {
        viewModelScope.launch {
            try {
                // Update quiz completion status
                val updatedQuiz = quiz.copy(
                    isCompleted = true,
                    bestScore = maxOf(quiz.bestScore, results.scorePercentage),
                    attempts = quiz.attempts + 1
                )
                quizRepository.updateQuiz(updatedQuiz)
                
                // Save detailed results (implementation depends on your requirements)
                // You might want to create a QuizResult entity for detailed tracking
                
            } catch (e: Exception) {
                _error.value = "Failed to save quiz results: ${e.message}"
            }
        }
    }

    fun restartQuiz() {
        // Reset quiz state
        currentQuestionIndex = 0
        correctAnswers = 0
        userAnswers.clear()
        _quizResults.value = null
        _answerResult.value = null
        
        // Restart the quiz
        val quizId = _quiz.value?.id
        if (quizId != null) {
            startQuiz(quizId)
        }
    }

    private fun updateProgress() {
        val totalQuestions = questions.size
        val currentQuestion = currentQuestionIndex + 1
        val progressPercentage = if (totalQuestions > 0) {
            (currentQuestionIndex * 100) / totalQuestions
        } else 0
        
        _quizProgress.value = QuizProgress(
            currentQuestion = currentQuestion,
            totalQuestions = totalQuestions,
            progressPercentage = progressPercentage
        )
    }

    private fun formatTime(milliseconds: Long): String {
        val seconds = (milliseconds / 1000) % 60
        val minutes = (milliseconds / (1000 * 60)) % 60
        return String.format("%02d:%02d", minutes, seconds)
    }

    override fun onCleared() {
        super.onCleared()
        timerJob?.cancel()
    }
}
