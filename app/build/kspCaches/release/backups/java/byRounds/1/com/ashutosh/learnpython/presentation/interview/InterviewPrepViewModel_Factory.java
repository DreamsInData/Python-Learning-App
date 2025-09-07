package com.ashutosh.learnpython.presentation.interview;

import com.ashutosh.learnpython.data.repository.InterviewRepository;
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
public final class InterviewPrepViewModel_Factory implements Factory<InterviewPrepViewModel> {
  private final Provider<InterviewRepository> interviewRepositoryProvider;

  public InterviewPrepViewModel_Factory(Provider<InterviewRepository> interviewRepositoryProvider) {
    this.interviewRepositoryProvider = interviewRepositoryProvider;
  }

  @Override
  public InterviewPrepViewModel get() {
    return newInstance(interviewRepositoryProvider.get());
  }

  public static InterviewPrepViewModel_Factory create(
      Provider<InterviewRepository> interviewRepositoryProvider) {
    return new InterviewPrepViewModel_Factory(interviewRepositoryProvider);
  }

  public static InterviewPrepViewModel newInstance(InterviewRepository interviewRepository) {
    return new InterviewPrepViewModel(interviewRepository);
  }
}
