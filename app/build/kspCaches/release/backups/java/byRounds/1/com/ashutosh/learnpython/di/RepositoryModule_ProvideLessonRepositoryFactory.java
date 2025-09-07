package com.ashutosh.learnpython.di;

import com.ashutosh.learnpython.data.database.dao.LessonDao;
import com.ashutosh.learnpython.data.database.dao.UserProgressDao;
import com.ashutosh.learnpython.data.repository.LessonRepository;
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
public final class RepositoryModule_ProvideLessonRepositoryFactory implements Factory<LessonRepository> {
  private final Provider<LessonDao> lessonDaoProvider;

  private final Provider<UserProgressDao> userProgressDaoProvider;

  public RepositoryModule_ProvideLessonRepositoryFactory(Provider<LessonDao> lessonDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    this.lessonDaoProvider = lessonDaoProvider;
    this.userProgressDaoProvider = userProgressDaoProvider;
  }

  @Override
  public LessonRepository get() {
    return provideLessonRepository(lessonDaoProvider.get(), userProgressDaoProvider.get());
  }

  public static RepositoryModule_ProvideLessonRepositoryFactory create(
      Provider<LessonDao> lessonDaoProvider, Provider<UserProgressDao> userProgressDaoProvider) {
    return new RepositoryModule_ProvideLessonRepositoryFactory(lessonDaoProvider, userProgressDaoProvider);
  }

  public static LessonRepository provideLessonRepository(LessonDao lessonDao,
      UserProgressDao userProgressDao) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideLessonRepository(lessonDao, userProgressDao));
  }
}
