package com.ashutosh.learnpython.di;

import com.ashutosh.learnpython.data.database.AppDatabase;
import com.ashutosh.learnpython.data.database.dao.LessonDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideLessonDaoFactory implements Factory<LessonDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideLessonDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public LessonDao get() {
    return provideLessonDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideLessonDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideLessonDaoFactory(databaseProvider);
  }

  public static LessonDao provideLessonDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideLessonDao(database));
  }
}
