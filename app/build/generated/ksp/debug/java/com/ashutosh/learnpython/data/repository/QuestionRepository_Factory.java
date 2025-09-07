package com.ashutosh.learnpython.data.repository;

import com.ashutosh.learnpython.data.database.dao.QuestionDao;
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
public final class QuestionRepository_Factory implements Factory<QuestionRepository> {
  private final Provider<QuestionDao> questionDaoProvider;

  public QuestionRepository_Factory(Provider<QuestionDao> questionDaoProvider) {
    this.questionDaoProvider = questionDaoProvider;
  }

  @Override
  public QuestionRepository get() {
    return newInstance(questionDaoProvider.get());
  }

  public static QuestionRepository_Factory create(Provider<QuestionDao> questionDaoProvider) {
    return new QuestionRepository_Factory(questionDaoProvider);
  }

  public static QuestionRepository newInstance(QuestionDao questionDao) {
    return new QuestionRepository(questionDao);
  }
}
