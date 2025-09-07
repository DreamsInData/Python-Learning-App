package com.ashutosh.learnpython.di

import com.ashutosh.learnpython.data.database.dao.*
import com.ashutosh.learnpython.data.repository.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    
    @Provides
    @Singleton
    fun provideChapterRepository(
        chapterDao: ChapterDao
    ): ChapterRepository = ChapterRepository(chapterDao)
    
    @Provides
    @Singleton
    fun provideLessonRepository(
        lessonDao: LessonDao,
        userProgressDao: UserProgressDao
    ): LessonRepository = LessonRepository(lessonDao, userProgressDao)
    
    @Provides
    @Singleton
    fun provideUserProgressRepository(
        userProgressDao: UserProgressDao
    ): UserProgressRepository = UserProgressRepository(userProgressDao)
    
    @Provides
    @Singleton
    fun provideQuizRepository(
        quizDao: QuizDao,
        questionDao: QuestionDao,
        userProgressDao: UserProgressDao
    ): QuizRepository = QuizRepository(quizDao, questionDao, userProgressDao)
    
    @Provides
    @Singleton
    fun provideCodeChallengeRepository(
        codeChallengeDao: CodeChallengeDao,
        submissionDao: SubmissionDao,
        userProgressDao: UserProgressDao
    ): CodeChallengeRepository = CodeChallengeRepository(codeChallengeDao, submissionDao, userProgressDao)
    
    @Provides
    @Singleton
    fun provideAchievementRepository(
        achievementDao: AchievementDao
    ): AchievementRepository = AchievementRepository(achievementDao)
}
