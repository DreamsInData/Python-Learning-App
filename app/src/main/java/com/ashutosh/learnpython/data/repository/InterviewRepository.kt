package com.ashutosh.learnpython.data.repository

import com.ashutosh.learnpython.domain.model.InterviewCategory
import com.ashutosh.learnpython.domain.model.InterviewQuestion
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class InterviewRepository @Inject constructor() {

    // Mock data for now - in real app this would come from database/API
    private val mockCategories = listOf(
        InterviewCategory(
            id = "basics",
            title = "Python Basics",
            description = "Fundamental Python concepts and syntax",
            type = "basics",
            difficulty = "EASY",
            questionCount = 25
        ),
        InterviewCategory(
            id = "data_structures",
            title = "Data Structures",
            description = "Lists, dictionaries, sets, and tuples",
            type = "data_structures", 
            difficulty = "MEDIUM",
            questionCount = 30
        ),
        InterviewCategory(
            id = "algorithms",
            title = "Algorithms",
            description = "Sorting, searching, and algorithmic problems",
            type = "algorithms",
            difficulty = "HARD", 
            questionCount = 40
        )
    )

    private val mockQuestions = listOf(
        InterviewQuestion(
            id = "q1",
            question = "What is the difference between a list and a tuple in Python?",
            answer = "Lists are mutable sequences that can be modified after creation, while tuples are immutable sequences that cannot be changed. Lists use square brackets [] and tuples use parentheses ().",
            category = "Python Basics",
            difficulty = "EASY",
            tags = listOf("lists", "tuples", "data structures"),
            codeExample = "# List example\nmy_list = [1, 2, 3]\nmy_list[0] = 10  # This works\n\n# Tuple example\nmy_tuple = (1, 2, 3)\n# my_tuple[0] = 10  # This would raise an error",
            timeEstimate = 5,
            isBookmarked = false
        ),
        InterviewQuestion(
            id = "q2", 
            question = "Explain the concept of list comprehension in Python with examples.",
            answer = "List comprehension provides a concise way to create lists based on existing lists or other iterables. It follows the syntax: [expression for item in iterable if condition]",
            category = "Python Basics",
            difficulty = "MEDIUM",
            tags = listOf("list comprehension", "loops", "syntax"),
            codeExample = "# Basic list comprehension\nsquares = [x**2 for x in range(10)]\n\n# With condition\neven_squares = [x**2 for x in range(10) if x % 2 == 0]\n\n# Nested comprehension\nmatrix = [[i*j for j in range(3)] for i in range(3)]",
            timeEstimate = 8,
            isBookmarked = true
        )
    )

    suspend fun getInterviewCategories(): Flow<List<InterviewCategory>> {
        return flowOf(mockCategories)
    }

    fun getQuestionsByCategory(categoryId: String): Flow<List<InterviewQuestion>> {
        // Filter questions by category - in real app this would be a database query
        val filteredQuestions = mockQuestions.filter { 
            it.category.lowercase().replace(" ", "_") == categoryId 
        }
        return flowOf(filteredQuestions)
    }

    fun getAllQuestions(): Flow<List<InterviewQuestion>> {
        return flowOf(mockQuestions)
    }

    fun getBookmarkedQuestions(): Flow<List<InterviewQuestion>> {
        val bookmarked = mockQuestions.filter { it.isBookmarked }
        return flowOf(bookmarked)
    }

    fun searchQuestions(query: String): Flow<List<InterviewQuestion>> {
        val filtered = mockQuestions.filter { question ->
            question.question.contains(query, ignoreCase = true) ||
            question.answer.contains(query, ignoreCase = true) ||
            question.tags.any { tag -> tag.contains(query, ignoreCase = true) }
        }
        return flowOf(filtered)
    }

    suspend fun toggleBookmark(questionId: String) {
        // In real app, this would update the database
        // For now, this is a no-op since mockQuestions is immutable
    }

    suspend fun addBookmark(questionId: String) {
        // In real app, this would update the database
        mockQuestions.find { it.id == questionId }?.let { question ->
            // Update bookmark status - this is a mock implementation
        }
    }

    suspend fun removeBookmark(questionId: String) {
        // In real app, this would update the database
        mockQuestions.find { it.id == questionId }?.let { question ->
            // Update bookmark status - this is a mock implementation
        }
    }

    suspend fun getQuestionById(questionId: String): Flow<InterviewQuestion?> {
        val question = mockQuestions.find { it.id == questionId }
        return flowOf(question)
    }
}
