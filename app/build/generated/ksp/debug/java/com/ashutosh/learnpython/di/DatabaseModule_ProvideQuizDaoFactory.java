package com.ashutosh.learnpython.di;

import com.ashutosh.learnpython.data.database.AppDatabase;
import com.ashutosh.learnpython.data.database.dao.QuizDao;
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
public final class DatabaseModule_ProvideQuizDaoFactory implements Factory<QuizDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideQuizDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public QuizDao get() {
    return provideQuizDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideQuizDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideQuizDaoFactory(databaseProvider);
  }

  public static QuizDao provideQuizDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideQuizDao(database));
  }
}
