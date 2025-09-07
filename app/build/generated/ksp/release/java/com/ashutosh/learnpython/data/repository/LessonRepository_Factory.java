package com.ashutosh.learnpython.data.repository;

import com.ashutosh.learnpython.data.database.dao.LessonDao;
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
public final class LessonRepository_Factory implements Factory<LessonRepository> {
  private final Provider<LessonDao> lessonDaoProvider;

  private final Provider<UserProgressDao> userProgressDaoProvider;

  public LessonRepository_Factory(Provider<LessonDao> lessonDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    this.lessonDaoProvider = lessonDaoProvider;
    this.userProgressDaoProvider = userProgressDaoProvider;
  }

  @Override
  public LessonRepository get() {
    return newInstance(lessonDaoProvider.get(), userProgressDaoProvider.get());
  }

  public static LessonRepository_Factory create(Provider<LessonDao> lessonDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    return new LessonRepository_Factory(lessonDaoProvider, userProgressDaoProvider);
  }

  public static LessonRepository newInstance(LessonDao lessonDao, UserProgressDao userProgressDao) {
    return new LessonRepository(lessonDao, userProgressDao);
  }
}
