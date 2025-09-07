package com.ashutosh.learnpython.data.repository;

import com.ashutosh.learnpython.data.database.dao.QuestionDao;
import com.ashutosh.learnpython.data.database.dao.QuizDao;
import com.ashutosh.learnpython.data.database.dao.UserProgressDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class QuizRepository_Factory implements Factory<QuizRepository> {
  private final Provider<QuizDao> quizDaoProvider;

  private final Provider<QuestionDao> questionDaoProvider;

  private final Provider<UserProgressDao> userProgressDaoProvider;

  public QuizRepository_Factory(Provider<QuizDao> quizDaoProvider,
      Provider<QuestionDao> questionDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    this.quizDaoProvider = quizDaoProvider;
    this.questionDaoProvider = questionDaoProvider;
    this.userProgressDaoProvider = userProgressDaoProvider;
  }

  @Override
  public QuizRepository get() {
    return newInstance(quizDaoProvider.get(), questionDaoProvider.get(), userProgressDaoProvider.get());
  }

  public static QuizRepository_Factory create(Provider<QuizDao> quizDaoProvider,
      Provider<QuestionDao> questionDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    return new QuizRepository_Factory(quizDaoProvider, questionDaoProvider, userProgressDaoProvider);
  }

  public static QuizRepository newInstance(QuizDao quizDao, QuestionDao questionDao,
      UserProgressDao userProgressDao) {
    return new QuizRepository(quizDao, questionDao, userProgressDao);
  }
}
