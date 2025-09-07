package com.ashutosh.learnpython.data.repository;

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
public final class UserProgressRepository_Factory implements Factory<UserProgressRepository> {
  private final Provider<UserProgressDao> userProgressDaoProvider;

  public UserProgressRepository_Factory(Provider<UserProgressDao> userProgressDaoProvider) {
    this.userProgressDaoProvider = userProgressDaoProvider;
  }

  @Override
  public UserProgressRepository get() {
    return newInstance(userProgressDaoProvider.get());
  }

  public static UserProgressRepository_Factory create(
      Provider<UserProgressDao> userProgressDaoProvider) {
    return new UserProgressRepository_Factory(userProgressDaoProvider);
  }

  public static UserProgressRepository newInstance(UserProgressDao userProgressDao) {
    return new UserProgressRepository(userProgressDao);
  }
}
