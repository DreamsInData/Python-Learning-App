package com.ashutosh.learnpython.di;

import com.ashutosh.learnpython.data.database.dao.UserProgressDao;
import com.ashutosh.learnpython.data.repository.UserProgressRepository;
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
public final class RepositoryModule_ProvideUserProgressRepositoryFactory implements Factory<UserProgressRepository> {
  private final Provider<UserProgressDao> userProgressDaoProvider;

  public RepositoryModule_ProvideUserProgressRepositoryFactory(
      Provider<UserProgressDao> userProgressDaoProvider) {
    this.userProgressDaoProvider = userProgressDaoProvider;
  }

  @Override
  public UserProgressRepository get() {
    return provideUserProgressRepository(userProgressDaoProvider.get());
  }

  public static RepositoryModule_ProvideUserProgressRepositoryFactory create(
      Provider<UserProgressDao> userProgressDaoProvider) {
    return new RepositoryModule_ProvideUserProgressRepositoryFactory(userProgressDaoProvider);
  }

  public static UserProgressRepository provideUserProgressRepository(
      UserProgressDao userProgressDao) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideUserProgressRepository(userProgressDao));
  }
}
