package com.ashutosh.learnpython.di;

import com.ashutosh.learnpython.data.database.dao.AchievementDao;
import com.ashutosh.learnpython.data.repository.AchievementRepository;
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
public final class RepositoryModule_ProvideAchievementRepositoryFactory implements Factory<AchievementRepository> {
  private final Provider<AchievementDao> achievementDaoProvider;

  public RepositoryModule_ProvideAchievementRepositoryFactory(
      Provider<AchievementDao> achievementDaoProvider) {
    this.achievementDaoProvider = achievementDaoProvider;
  }

  @Override
  public AchievementRepository get() {
    return provideAchievementRepository(achievementDaoProvider.get());
  }

  public static RepositoryModule_ProvideAchievementRepositoryFactory create(
      Provider<AchievementDao> achievementDaoProvider) {
    return new RepositoryModule_ProvideAchievementRepositoryFactory(achievementDaoProvider);
  }

  public static AchievementRepository provideAchievementRepository(AchievementDao achievementDao) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideAchievementRepository(achievementDao));
  }
}
