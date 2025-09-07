package com.ashutosh.learnpython.presentation.codepractice;

import com.ashutosh.learnpython.data.repository.CodingChallengeRepository;
import com.ashutosh.learnpython.data.service.PythonExecutionService;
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
public final class CodePracticeViewModel_Factory implements Factory<CodePracticeViewModel> {
  private final Provider<PythonExecutionService> pythonExecutionServiceProvider;

  private final Provider<CodingChallengeRepository> codingChallengeRepositoryProvider;

  public CodePracticeViewModel_Factory(
      Provider<PythonExecutionService> pythonExecutionServiceProvider,
      Provider<CodingChallengeRepository> codingChallengeRepositoryProvider) {
    this.pythonExecutionServiceProvider = pythonExecutionServiceProvider;
    this.codingChallengeRepositoryProvider = codingChallengeRepositoryProvider;
  }

  @Override
  public CodePracticeViewModel get() {
    return newInstance(pythonExecutionServiceProvider.get(), codingChallengeRepositoryProvider.get());
  }

  public static CodePracticeViewModel_Factory create(
      Provider<PythonExecutionService> pythonExecutionServiceProvider,
      Provider<CodingChallengeRepository> codingChallengeRepositoryProvider) {
    return new CodePracticeViewModel_Factory(pythonExecutionServiceProvider, codingChallengeRepositoryProvider);
  }

  public static CodePracticeViewModel newInstance(PythonExecutionService pythonExecutionService,
      CodingChallengeRepository codingChallengeRepository) {
    return new CodePracticeViewModel(pythonExecutionService, codingChallengeRepository);
  }
}
