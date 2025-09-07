package com.ashutosh.learnpython.presentation.ui.profile;

import com.ashutosh.learnpython.data.repository.AchievementRepository;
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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<AchievementRepository> achievementRepositoryProvider;

  private final Provider<UserProgressRepository> userProgressRepositoryProvider;

  public ProfileViewModel_Factory(Provider<AchievementRepository> achievementRepositoryProvider,
      Provider<UserProgressRepository> userProgressRepositoryProvider) {
    this.achievementRepositoryProvider = achievementRepositoryProvider;
    this.userProgressRepositoryProvider = userProgressRepositoryProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(achievementRepositoryProvider.get(), userProgressRepositoryProvider.get());
  }

  public static ProfileViewModel_Factory create(
      Provider<AchievementRepository> achievementRepositoryProvider,
      Provider<UserProgressRepository> userProgressRepositoryProvider) {
    return new ProfileViewModel_Factory(achievementRepositoryProvider, userProgressRepositoryProvider);
  }

  public static ProfileViewModel newInstance(AchievementRepository achievementRepository,
      UserProgressRepository userProgressRepository) {
    return new ProfileViewModel(achievementRepository, userProgressRepository);
  }
}
