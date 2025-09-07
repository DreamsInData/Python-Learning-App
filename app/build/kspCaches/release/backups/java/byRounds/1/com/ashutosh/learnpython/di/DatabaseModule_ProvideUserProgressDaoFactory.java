package com.ashutosh.learnpython.di;

import com.ashutosh.learnpython.data.database.AppDatabase;
import com.ashutosh.learnpython.data.database.dao.UserProgressDao;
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
public final class DatabaseModule_ProvideUserProgressDaoFactory implements Factory<UserProgressDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideUserProgressDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public UserProgressDao get() {
    return provideUserProgressDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideUserProgressDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideUserProgressDaoFactory(databaseProvider);
  }

  public static UserProgressDao provideUserProgressDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideUserProgressDao(database));
  }
}
