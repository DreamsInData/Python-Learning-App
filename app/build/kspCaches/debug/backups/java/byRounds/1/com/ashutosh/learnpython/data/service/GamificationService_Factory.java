package com.ashutosh.learnpython.data.service;

import com.ashutosh.learnpython.data.database.dao.AchievementDao;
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
public final class GamificationService_Factory implements Factory<GamificationService> {
  private final Provider<AchievementDao> achievementDaoProvider;

  private final Provider<UserProgressDao> userProgressDaoProvider;

  public GamificationService_Factory(Provider<AchievementDao> achievementDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    this.achievementDaoProvider = achievementDaoProvider;
    this.userProgressDaoProvider = userProgressDaoProvider;
  }

  @Override
  public GamificationService get() {
    return newInstance(achievementDaoProvider.get(), userProgressDaoProvider.get());
  }

  public static GamificationService_Factory create(Provider<AchievementDao> achievementDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    return new GamificationService_Factory(achievementDaoProvider, userProgressDaoProvider);
  }

  public static GamificationService newInstance(AchievementDao achievementDao,
      UserProgressDao userProgressDao) {
    return new GamificationService(achievementDao, userProgressDao);
  }
}
