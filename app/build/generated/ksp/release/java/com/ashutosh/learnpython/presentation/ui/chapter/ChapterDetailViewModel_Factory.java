package com.ashutosh.learnpython.presentation.ui.chapter;

import com.ashutosh.learnpython.data.repository.ChapterRepository;
import com.ashutosh.learnpython.data.repository.LessonRepository;
import com.ashutosh.learnpython.data.repository.QuizRepository;
import com.ashutosh.learnpython.data.repository.UserProgressRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class ChapterDetailViewModel_Factory implements Factory<ChapterDetailViewModel> {
  private final Provider<ChapterRepository> chapterRepositoryProvider;

  private final Provider<LessonRepository> lessonRepositoryProvider;

  private final Provider<QuizRepository> quizRepositoryProvider;

  private final Provider<UserProgressRepository> userProgressRepositoryProvider;

  public ChapterDetailViewModel_Factory(Provider<ChapterRepository> chapterRepositoryProvider,
      Provider<LessonRepository> lessonRepositoryProvider,
      Provider<QuizRepository> quizRepositoryProvider,
      Provider<UserProgressRepository> userProgressRepositoryProvider) {
    this.chapterRepositoryProvider = chapterRepositoryProvider;
    this.lessonRepositoryProvider = lessonRepositoryProvider;
    this.quizRepositoryProvider = quizRepositoryProvider;
    this.userProgressRepositoryProvider = userProgressRepositoryProvider;
  }

  @Override
  public ChapterDetailViewModel get() {
    return newInstance(chapterRepositoryProvider.get(), lessonRepositoryProvider.get(), quizRepositoryProvider.get(), userProgressRepositoryProvider.get());
  }

  public static ChapterDetailViewModel_Factory create(
      Provider<ChapterRepository> chapterRepositoryProvider,
      Provider<LessonRepository> lessonRepositoryProvider,
      Provider<QuizRepository> quizRepositoryProvider,
      Provider<UserProgressRepository> userProgressRepositoryProvider) {
    return new ChapterDetailViewModel_Factory(chapterRepositoryProvider, lessonRepositoryProvider, quizRepositoryProvider, userProgressRepositoryProvider);
  }

  public static ChapterDetailViewModel newInstance(ChapterRepository chapterRepository,
      LessonRepository lessonRepository, QuizRepository quizRepository,
      UserProgressRepository userProgressRepository) {
    return new ChapterDetailViewModel(chapterRepository, lessonRepository, quizRepository, userProgressRepository);
  }
}
