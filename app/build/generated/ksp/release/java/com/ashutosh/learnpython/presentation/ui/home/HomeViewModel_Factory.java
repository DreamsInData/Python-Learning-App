package com.ashutosh.learnpython.presentation.ui.home;

import com.ashutosh.learnpython.data.repository.ChapterRepository;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<ChapterRepository> chapterRepositoryProvider;

  private final Provider<UserProgressRepository> userProgressRepositoryProvider;

  public HomeViewModel_Factory(Provider<ChapterRepository> chapterRepositoryProvider,
      Provider<UserProgressRepository> userProgressRepositoryProvider) {
    this.chapterRepositoryProvider = chapterRepositoryProvider;
    this.userProgressRepositoryProvider = userProgressRepositoryProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(chapterRepositoryProvider.get(), userProgressRepositoryProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<ChapterRepository> chapterRepositoryProvider,
      Provider<UserProgressRepository> userProgressRepositoryProvider) {
    return new HomeViewModel_Factory(chapterRepositoryProvider, userProgressRepositoryProvider);
  }

  public static HomeViewModel newInstance(ChapterRepository chapterRepository,
      UserProgressRepository userProgressRepository) {
    return new HomeViewModel(chapterRepository, userProgressRepository);
  }
}
