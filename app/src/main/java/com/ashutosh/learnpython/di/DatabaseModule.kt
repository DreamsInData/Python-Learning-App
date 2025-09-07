package com.ashutosh.learnpython.di

import android.content.Context
import androidx.room.Room
import com.ashutosh.learnpython.data.database.AppDatabase
import com.ashutosh.learnpython.data.database.dao.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {
    
    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context.applicationContext,
            AppDatabase::class.java,
            AppDatabase.DATABASE_NAME
        )
        .fallbackToDestructiveMigration()
        .build()
    }
    
    @Provides
    fun provideChapterDao(database: AppDatabase): ChapterDao = database.chapterDao()
    
    @Provides
    fun provideLessonDao(database: AppDatabase): LessonDao = database.lessonDao()
    
    @Provides
    fun provideQuizDao(database: AppDatabase): QuizDao = database.quizDao()
    
    @Provides
    fun provideQuestionDao(database: AppDatabase): QuestionDao = database.questionDao()
    
    @Provides
    fun provideCodeChallengeDao(database: AppDatabase): CodeChallengeDao = database.codeChallengeDao()
    
    @Provides
    fun provideUserProgressDao(database: AppDatabase): UserProgressDao = database.userProgressDao()
    
    @Provides
    fun provideAchievementDao(database: AppDatabase): AchievementDao = database.achievementDao()
    
    @Provides
    fun provideSubmissionDao(database: AppDatabase): SubmissionDao = database.submissionDao()
}
