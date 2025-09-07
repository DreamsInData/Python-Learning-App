package com.ashutosh.learnpython.data.repository;

import com.ashutosh.learnpython.data.database.dao.CodeChallengeDao;
import com.ashutosh.learnpython.data.database.dao.SubmissionDao;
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
public final class CodeChallengeRepository_Factory implements Factory<CodeChallengeRepository> {
  private final Provider<CodeChallengeDao> codeChallengeDaoProvider;

  private final Provider<SubmissionDao> submissionDaoProvider;

  private final Provider<UserProgressDao> userProgressDaoProvider;

  public CodeChallengeRepository_Factory(Provider<CodeChallengeDao> codeChallengeDaoProvider,
      Provider<SubmissionDao> submissionDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    this.codeChallengeDaoProvider = codeChallengeDaoProvider;
    this.submissionDaoProvider = submissionDaoProvider;
    this.userProgressDaoProvider = userProgressDaoProvider;
  }

  @Override
  public CodeChallengeRepository get() {
    return newInstance(codeChallengeDaoProvider.get(), submissionDaoProvider.get(), userProgressDaoProvider.get());
  }

  public static CodeChallengeRepository_Factory create(
      Provider<CodeChallengeDao> codeChallengeDaoProvider,
      Provider<SubmissionDao> submissionDaoProvider,
      Provider<UserProgressDao> userProgressDaoProvider) {
    return new CodeChallengeRepository_Factory(codeChallengeDaoProvider, submissionDaoProvider, userProgressDaoProvider);
  }

  public static CodeChallengeRepository newInstance(CodeChallengeDao codeChallengeDao,
      SubmissionDao submissionDao, UserProgressDao userProgressDao) {
    return new CodeChallengeRepository(codeChallengeDao, submissionDao, userProgressDao);
  }
}
