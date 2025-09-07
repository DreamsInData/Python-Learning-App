package com.ashutosh.learnpython.data.repository

import com.ashutosh.learnpython.domain.model.CodingChallenge
import com.ashutosh.learnpython.domain.model.TestCase
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CodingChallengeRepository @Inject constructor() {

    // Mock data for coding challenges
    private val mockChallenges = listOf(
        CodingChallenge(
            id = "challenge_1",
            title = "Hello World",
            description = "Write a Python program that prints 'Hello, World!' to the console.",
            difficulty = "BEGINNER",
            category = "basics",
            template = "# Write your code here\nprint(\"Hello, World!\")",
            solution = "print(\"Hello, World!\")",
            hints = listOf(
                "Use the print() function",
                "Make sure to include the exact text 'Hello, World!'"
            ),
            testCases = listOf(
                TestCase(
                    id = "test_1",
                    input = "",
                    expectedOutput = "Hello, World!"
                )
            ),
            timeLimit = 30,
            memoryLimit = 128,
            xpReward = 50,
            isCompleted = false,
            completedAt = null
        ),
        CodingChallenge(
            id = "challenge_2",
            title = "Sum of Two Numbers",
            description = "Write a function that takes two numbers and returns their sum.",
            difficulty = "BEGINNER",
            category = "basics",
            template = "def add_numbers(a, b):\n    # Write your code here\n    pass\n\n# Test your function\nresult = add_numbers(5, 3)\nprint(result)",
            solution = "def add_numbers(a, b):\n    return a + b\n\nresult = add_numbers(5, 3)\nprint(result)",
            hints = listOf(
                "Use the + operator to add two numbers",
                "Don't forget to return the result",
                "Test with the provided example: add_numbers(5, 3) should return 8"
            ),
            testCases = listOf(
                TestCase(
                    id = "test_1",
                    input = "add_numbers(5, 3)",
                    expectedOutput = "8"
                ),
                TestCase(
                    id = "test_2", 
                    input = "add_numbers(10, -5)",
                    expectedOutput = "5"
                ),
                TestCase(
                    id = "test_3",
                    input = "add_numbers(0, 0)",
                    expectedOutput = "0"
                )
            ),
            timeLimit = 60,
            memoryLimit = 128,
            xpReward = 75,
            isCompleted = false,
            completedAt = null
        ),
        CodingChallenge(
            id = "challenge_3",
            title = "Reverse a String",
            description = "Write a function that reverses a given string.",
            difficulty = "INTERMEDIATE",
            category = "strings",
            template = "def reverse_string(text):\n    # Write your code here\n    pass\n\n# Test your function\nresult = reverse_string(\"hello\")\nprint(result)",
            solution = "def reverse_string(text):\n    return text[::-1]\n\nresult = reverse_string(\"hello\")\nprint(result)",
            hints = listOf(
                "You can use string slicing with [::-1]",
                "Alternatively, you can use the reversed() function",
                "Another approach is to iterate through the string backwards"
            ),
            testCases = listOf(
                TestCase(
                    id = "test_1",
                    input = "reverse_string(\"hello\")",
                    expectedOutput = "olleh"
                ),
                TestCase(
                    id = "test_2",
                    input = "reverse_string(\"Python\")",
                    expectedOutput = "nohtyP"
                ),
                TestCase(
                    id = "test_3",
                    input = "reverse_string(\"\")",
                    expectedOutput = ""
                )
            ),
            timeLimit = 120,
            memoryLimit = 128,
            xpReward = 100,
            isCompleted = false,
            completedAt = null
        )
    )

    suspend fun getChallengeById(challengeId: String): Flow<CodingChallenge?> {
        val challenge = mockChallenges.find { it.id == challengeId }
        return flowOf(challenge)
    }

    suspend fun getAllChallenges(): Flow<List<CodingChallenge>> {
        return flowOf(mockChallenges)
    }

    suspend fun getChallengesByCategory(category: String): Flow<List<CodingChallenge>> {
        val filtered = mockChallenges.filter { it.category == category }
        return flowOf(filtered)
    }

    suspend fun getChallengesByDifficulty(difficulty: String): Flow<List<CodingChallenge>> {
        val filtered = mockChallenges.filter { it.difficulty == difficulty }
        return flowOf(filtered)
    }

    suspend fun getCompletedChallenges(): Flow<List<CodingChallenge>> {
        val completed = mockChallenges.filter { it.isCompleted }
        return flowOf(completed)
    }

    suspend fun markChallengeCompleted(challengeId: String) {
        // In real app, this would update the database
        mockChallenges.find { it.id == challengeId }?.let { challenge ->
            // Update completion status - this is a mock implementation
            // challenge.isCompleted = true
            // challenge.completedAt = System.currentTimeMillis()
        }
    }

    suspend fun saveChallengeProgress(challengeId: String, code: String) {
        // In real app, this would save the user's code progress
    }

    suspend fun getChallengeProgress(challengeId: String): Flow<String?> {
        // In real app, this would return saved code progress
        val challenge = mockChallenges.find { it.id == challengeId }
        return flowOf(challenge?.template)
    }

    suspend fun searchChallenges(query: String): Flow<List<CodingChallenge>> {
        val filtered = mockChallenges.filter { challenge ->
            challenge.title.contains(query, ignoreCase = true) ||
            challenge.description.contains(query, ignoreCase = true) ||
            challenge.category.contains(query, ignoreCase = true)
        }
        return flowOf(filtered)
    }
}
