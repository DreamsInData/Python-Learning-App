package com.ashutosh.learnpython.presentation.ui.quiz;

import com.ashutosh.learnpython.data.repository.QuestionRepository;
import com.ashutosh.learnpython.data.repository.QuizRepository;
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
public final class QuizViewModel_Factory implements Factory<QuizViewModel> {
  private final Provider<QuizRepository> quizRepositoryProvider;

  private final Provider<QuestionRepository> questionRepositoryProvider;

  public QuizViewModel_Factory(Provider<QuizRepository> quizRepositoryProvider,
      Provider<QuestionRepository> questionRepositoryProvider) {
    this.quizRepositoryProvider = quizRepositoryProvider;
    this.questionRepositoryProvider = questionRepositoryProvider;
  }

  @Override
  public QuizViewModel get() {
    return newInstance(quizRepositoryProvider.get(), questionRepositoryProvider.get());
  }

  public static QuizViewModel_Factory create(Provider<QuizRepository> quizRepositoryProvider,
      Provider<QuestionRepository> questionRepositoryProvider) {
    return new QuizViewModel_Factory(quizRepositoryProvider, questionRepositoryProvider);
  }

  public static QuizViewModel newInstance(QuizRepository quizRepository,
      QuestionRepository questionRepository) {
    return new QuizViewModel(quizRepository, questionRepository);
  }
}
