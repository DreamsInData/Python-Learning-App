package com.ashutosh.learnpython.di;

import com.ashutosh.learnpython.data.database.dao.QuestionDao;
import com.ashutosh.learnpython.data.database.dao.QuizDao;
import com.ashutosh.learnpython.data.database.dao.UserProgressDao;
import com.ashutosh.learnpython.data.repository.QuizRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class RepositoryModule_ProvideQuizRepositoryFactory implements Factory<QuizRepository> {
  private final Provider<QuizDao> quizDaoProvider;

  private final Provider<QuestionDao> questionDaoProvider;

  private final Provider<UserProgressDao> userProgressDaoProvider;

  public RepositoryModule_ProvideQuizRepositoryFactory(Provider<QuizDao> quizDaoProvider,
      Provider<QuestionDao> questionDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    this.quizDaoProvider = quizDaoProvider;
    this.questionDaoProvider = questionDaoProvider;
    this.userProgressDaoProvider = userProgressDaoProvider;
  }

  @Override
  public QuizRepository get() {
    return provideQuizRepository(quizDaoProvider.get(), questionDaoProvider.get(), userProgressDaoProvider.get());
  }

  public static RepositoryModule_ProvideQuizRepositoryFactory create(
      Provider<QuizDao> quizDaoProvider, Provider<QuestionDao> questionDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    return new RepositoryModule_ProvideQuizRepositoryFactory(quizDaoProvider, questionDaoProvider, userProgressDaoProvider);
  }

  public static QuizRepository provideQuizRepository(QuizDao quizDao, QuestionDao questionDao,
      UserProgressDao userProgressDao) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideQuizRepository(quizDao, questionDao, userProgressDao));
  }
}
