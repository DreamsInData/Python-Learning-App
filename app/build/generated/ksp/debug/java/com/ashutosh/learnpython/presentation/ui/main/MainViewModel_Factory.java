package com.ashutosh.learnpython.presentation.ui.main;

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
public final class MainViewModel_Factory implements Factory<MainViewModel> {
  private final Provider<UserProgressRepository> userProgressRepositoryProvider;

  public MainViewModel_Factory(Provider<UserProgressRepository> userProgressRepositoryProvider) {
    this.userProgressRepositoryProvider = userProgressRepositoryProvider;
  }

  @Override
  public MainViewModel get() {
    return newInstance(userProgressRepositoryProvider.get());
  }

  public static MainViewModel_Factory create(
      Provider<UserProgressRepository> userProgressRepositoryProvider) {
    return new MainViewModel_Factory(userProgressRepositoryProvider);
  }

  public static MainViewModel newInstance(UserProgressRepository userProgressRepository) {
    return new MainViewModel(userProgressRepository);
  }
}
