package com.ashutosh.learnpython.presentation.practice;

import com.ashutosh.learnpython.data.repository.CodeChallengeRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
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
public final class PracticeViewModel_Factory implements Factory<PracticeViewModel> {
  private final Provider<CodeChallengeRepository> challengeRepositoryProvider;

  public PracticeViewModel_Factory(Provider<CodeChallengeRepository> challengeRepositoryProvider) {
    this.challengeRepositoryProvider = challengeRepositoryProvider;
  }

  @Override
  public PracticeViewModel get() {
    return newInstance(challengeRepositoryProvider.get());
  }

  public static PracticeViewModel_Factory create(
      Provider<CodeChallengeRepository> challengeRepositoryProvider) {
    return new PracticeViewModel_Factory(challengeRepositoryProvider);
  }

  public static PracticeViewModel newInstance(CodeChallengeRepository challengeRepository) {
    return new PracticeViewModel(challengeRepository);
  }
}
