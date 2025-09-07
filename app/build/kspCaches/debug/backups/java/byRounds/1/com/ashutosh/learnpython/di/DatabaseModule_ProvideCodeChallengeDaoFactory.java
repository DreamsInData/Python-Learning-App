package com.ashutosh.learnpython.di;

import com.ashutosh.learnpython.data.database.AppDatabase;
import com.ashutosh.learnpython.data.database.dao.CodeChallengeDao;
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
public final class DatabaseModule_ProvideCodeChallengeDaoFactory implements Factory<CodeChallengeDao> {
  private final Provider<AppDatabase> databaseProvider;

  public DatabaseModule_ProvideCodeChallengeDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public CodeChallengeDao get() {
    return provideCodeChallengeDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideCodeChallengeDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new DatabaseModule_ProvideCodeChallengeDaoFactory(databaseProvider);
  }

  public static CodeChallengeDao provideCodeChallengeDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideCodeChallengeDao(database));
  }
}
