package com.ashutosh.learnpython.data.database

import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import android.content.Context
import com.ashutosh.learnpython.data.database.converters.TypeConverters as AppTypeConverters
import com.ashutosh.learnpython.data.database.dao.*
import com.ashutosh.learnpython.data.database.entities.*
import com.ashutosh.learnpython.data.database.entities.Achievement
import com.ashutosh.learnpython.data.database.entities.UserAchievement
import com.ashutosh.learnpython.data.database.entities.LeaderboardEntry
import com.ashutosh.learnpython.data.database.entities.Badge

@Database(
    entities = [
        Chapter::class,
        Lesson::class,
        Quiz::class,
        Question::class,
        Option::class,
        CodeChallenge::class,
        CodeTestCase::class,
        UserProgress::class,
        Achievement::class,
        UserAchievement::class,
        LeaderboardEntry::class,
        Badge::class,
        Submission::class
    ],
    version = 1,
    exportSchema = true
)
@TypeConverters(AppTypeConverters::class)
abstract class AppDatabase : RoomDatabase() {
    
    abstract fun chapterDao(): ChapterDao
    abstract fun lessonDao(): LessonDao
    abstract fun quizDao(): QuizDao
    abstract fun questionDao(): QuestionDao
    abstract fun codeChallengeDao(): CodeChallengeDao
    abstract fun userProgressDao(): UserProgressDao
    abstract fun achievementDao(): AchievementDao
    abstract fun submissionDao(): SubmissionDao
    
    companion object {
        const val DATABASE_NAME = "python_learning_database"
        
        @Volatile
        private var INSTANCE: AppDatabase? = null
        
        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    DATABASE_NAME
                )
                .fallbackToDestructiveMigration()
                .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
