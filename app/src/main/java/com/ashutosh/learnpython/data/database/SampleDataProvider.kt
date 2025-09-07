package com.ashutosh.learnpython.data.database

import com.ashutosh.learnpython.data.database.entities.*
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SampleDataProvider @Inject constructor() {

    fun getSampleChapters(): List<Chapter> {
        return listOf(
            Chapter(
                id = "chapter_1",
                title = "Python Basics",
                description = "Learn the fundamentals of Python programming",
                difficulty = "BEGINNER",
                estimatedDuration = 120,
                iconUrl = "ic_chapter_basics",
                order = 1,
                isLocked = false
            ),
            Chapter(
                id = "chapter_2", 
                title = "Data Types & Variables",
                description = "Understanding Python data types and variables",
                difficulty = "BEGINNER",
                estimatedDuration = 90,
                iconUrl = "ic_chapter_data_types",
                order = 2,
                isLocked = false
            ),
            Chapter(
                id = "chapter_3",
                title = "Control Structures", 
                description = "Loops, conditionals, and control flow",
                difficulty = "BEGINNER",
                estimatedDuration = 150,
                iconUrl = "ic_chapter_control",
                order = 3,
                isLocked = false
            ),
            Chapter(
                id = "chapter_4",
                title = "Functions",
                description = "Creating and using functions in Python",
                difficulty = "INTERMEDIATE", 
                estimatedDuration = 180,
                iconUrl = "ic_chapter_functions",
                order = 4,
                isLocked = false
            ),
            Chapter(
                id = "chapter_5",
                title = "Object-Oriented Programming",
                description = "Classes, objects, and OOP concepts",
                difficulty = "INTERMEDIATE",
                estimatedDuration = 240,
                iconUrl = "ic_chapter_oop",
                order = 5,
                isLocked = false
            )
        )
    }

    fun getSampleLessons(): List<Lesson> {
        return listOf(
            // Chapter 1 lessons
            Lesson(
                id = "lesson_1_1",
                chapterId = "chapter_1",
                title = "Introduction to Python",
                content = "Python is a high-level programming language...",
                type = "TEXT",
                order = 1,
                estimatedDuration = 30,
                isCompleted = false
            ),
            Lesson(
                id = "lesson_1_2", 
                chapterId = "chapter_1",
                title = "Your First Python Program",
                content = "Let's write your first Hello World program...",
                type = "INTERACTIVE",
                order = 2,
                estimatedDuration = 20,
                isCompleted = false
            ),
            // Chapter 2 lessons
            Lesson(
                id = "lesson_2_1",
                chapterId = "chapter_2", 
                title = "Variables and Assignment",
                content = "Variables are used to store data values...",
                type = "TEXT",
                order = 1,
                estimatedDuration = 25,
                isCompleted = false
            ),
            Lesson(
                id = "lesson_2_2",
                chapterId = "chapter_2",
                title = "Python Data Types",
                content = "Python has various built-in data types...",
                type = "TEXT", 
                order = 2,
                estimatedDuration = 30,
                isCompleted = false
            )
        )
    }

    fun getSampleQuizzes(): List<Quiz> {
        return listOf(
            Quiz(
                id = "quiz_1",
                chapterId = "chapter_1",
                title = "Python Basics Quiz", 
                description = "Test your knowledge of Python basics",
                difficulty = "BEGINNER",
                totalQuestions = 5,
                passingScore = 80,
                timeLimit = 300, // 5 minutes
                isCompleted = false,
                bestScore = 0,
                attempts = 0
            ),
            Quiz(
                id = "quiz_2",
                chapterId = "chapter_2",
                title = "Data Types Quiz",
                description = "Test your understanding of Python data types",
                difficulty = "BEGINNER", 
                totalQuestions = 4,
                passingScore = 75,
                timeLimit = 240, // 4 minutes
                isCompleted = false,
                bestScore = 0,
                attempts = 0
            )
        )
    }

    fun getSampleQuestions(): List<Question> {
        return listOf(
            Question(
                id = "question_1_1",
                quizId = "quiz_1",
                questionText = "What is Python?",
                explanation = "Python is a high-level, interpreted programming language",
                type = "MULTIPLE_CHOICE",
                order = 1,
                points = 1
            ),
            Question(
                id = "question_1_2",
                quizId = "quiz_1", 
                questionText = "Which symbol is used for comments in Python?",
                explanation = "The # symbol is used for single-line comments in Python",
                type = "MULTIPLE_CHOICE",
                order = 2,
                points = 1
            )
        )
    }

    fun getSampleOptions(): List<Option> {
        return listOf(
            // Question 1 options
            Option(
                id = "option_1_1_a",
                questionId = "question_1_1", 
                optionText = "A programming language",
                isCorrect = true,
                order = 1,
                explanation = "Correct! Python is indeed a programming language"
            ),
            Option(
                id = "option_1_1_b",
                questionId = "question_1_1",
                optionText = "A web browser", 
                isCorrect = false,
                order = 2,
                explanation = "Incorrect. Python is not a web browser"
            ),
            Option(
                id = "option_1_1_c",
                questionId = "question_1_1",
                optionText = "An operating system",
                isCorrect = false,
                order = 3,
                explanation = "Incorrect. Python is not an operating system"
            ),
            Option(
                id = "option_1_1_d",
                questionId = "question_1_1",
                optionText = "A database",
                isCorrect = false, 
                order = 4,
                explanation = "Incorrect. Python is not a database"
            ),
            // Question 2 options
            Option(
                id = "option_1_2_a",
                questionId = "question_1_2",
                optionText = "#",
                isCorrect = true,
                order = 1,
                explanation = "Correct! # is used for comments in Python"
            ),
            Option(
                id = "option_1_2_b", 
                questionId = "question_1_2",
                optionText = "//",
                isCorrect = false,
                order = 2,
                explanation = "Incorrect. // is used in languages like C++ and Java"
            ),
            Option(
                id = "option_1_2_c",
                questionId = "question_1_2",
                optionText = "/*",
                isCorrect = false,
                order = 3,
                explanation = "Incorrect. /* */ is used for multi-line comments in C-style languages"
            ),
            Option(
                id = "option_1_2_d",
                questionId = "question_1_2",
                optionText = "''",
                isCorrect = false,
                order = 4, 
                explanation = "Incorrect. '' is used for strings, not comments"
            )
        )
    }

    fun getSampleCodeChallenges(): List<CodeChallenge> {
        return listOf(
            CodeChallenge(
                id = "challenge_1",
                chapterId = "chapter_1",
                title = "Hello World",
                description = "Write a program that prints 'Hello, World!' to the console",
                difficulty = "EASY",
                solution = "print('Hello, World!')",
                starterCode = "# Write your code here\n",
                estimatedTime = 5,
                isCompleted = false,
                successRate = 95
            ),
            CodeChallenge(
                id = "challenge_2",
                chapterId = "chapter_2",
                title = "Variable Assignment",
                description = "Create a variable named 'name' and assign your name to it, then print it",
                difficulty = "EASY", 
                solution = "name = 'Your Name'\nprint(name)",
                starterCode = "# Create a variable named 'name'\n# Assign your name to it\n# Print the variable\n",
                estimatedTime = 10,
                isCompleted = false,
                successRate = 87
            )
        )
    }

    fun getSampleTestCases(): List<CodeTestCase> {
        return listOf(
            CodeTestCase(
                id = "test_1_1",
                challengeId = "challenge_1",
                input = "",
                expectedOutput = "Hello, World!",
                description = "Should print 'Hello, World!'",
                order = 1
            ),
            CodeTestCase(
                id = "test_2_1",
                challengeId = "challenge_2",
                input = "",
                expectedOutput = "Your Name",
                description = "Should print the value of name variable",
                order = 1
            )
        )
    }

    fun getSampleAchievements(): List<Achievement> {
        return listOf(
            Achievement(
                id = "achievement_1",
                title = "First Steps",
                description = "Complete your first Python lesson",
                type = "PROGRESS",
                rarity = "COMMON",
                points = 100,
                iconRes = "ic_achievement_first_lesson",
                isUnlocked = false,
                order = 1,
                requirement = """{"type":"COMPLETE_LESSONS","target":1}""",
                target = 1
            ),
            Achievement(
                id = "achievement_2", 
                title = "Quiz Master",
                description = "Score 100% on your first quiz",
                type = "SCORE",
                rarity = "RARE", 
                points = 250,
                iconRes = "ic_achievement_quiz_master",
                isUnlocked = false,
                order = 2,
                requirement = """{"type":"PERFECT_QUIZ","target":1}""",
                target = 1
            )
        )
    }

    fun getSampleUserProgress(): List<UserProgress> {
        return listOf(
            UserProgress(
                id = "progress_chapter_1",
                userId = "default",
                chapterId = "chapter_1",
                type = "CHAPTER",
                status = "IN_PROGRESS",
                score = 75
            )
        )
    }
}
