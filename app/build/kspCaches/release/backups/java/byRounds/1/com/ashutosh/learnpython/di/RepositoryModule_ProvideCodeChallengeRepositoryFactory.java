package com.ashutosh.learnpython.di;

import com.ashutosh.learnpython.data.database.dao.CodeChallengeDao;
import com.ashutosh.learnpython.data.database.dao.SubmissionDao;
import com.ashutosh.learnpython.data.database.dao.UserProgressDao;
import com.ashutosh.learnpython.data.repository.CodeChallengeRepository;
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
public final class RepositoryModule_ProvideCodeChallengeRepositoryFactory implements Factory<CodeChallengeRepository> {
  private final Provider<CodeChallengeDao> codeChallengeDaoProvider;

  private final Provider<SubmissionDao> submissionDaoProvider;

  private final Provider<UserProgressDao> userProgressDaoProvider;

  public RepositoryModule_ProvideCodeChallengeRepositoryFactory(
      Provider<CodeChallengeDao> codeChallengeDaoProvider,
      Provider<SubmissionDao> submissionDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    this.codeChallengeDaoProvider = codeChallengeDaoProvider;
    this.submissionDaoProvider = submissionDaoProvider;
    this.userProgressDaoProvider = userProgressDaoProvider;
  }

  @Override
  public CodeChallengeRepository get() {
    return provideCodeChallengeRepository(codeChallengeDaoProvider.get(), submissionDaoProvider.get(), userProgressDaoProvider.get());
  }

  public static RepositoryModule_ProvideCodeChallengeRepositoryFactory create(
      Provider<CodeChallengeDao> codeChallengeDaoProvider,
      Provider<SubmissionDao> submissionDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    return new RepositoryModule_ProvideCodeChallengeRepositoryFactory(codeChallengeDaoProvider, submissionDaoProvider, userProgressDaoProvider);
  }

  public static CodeChallengeRepository provideCodeChallengeRepository(
      CodeChallengeDao codeChallengeDao, SubmissionDao submissionDao,
      UserProgressDao userProgressDao) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideCodeChallengeRepository(codeChallengeDao, submissionDao, userProgressDao));
  }
}
