package com.ashutosh.learnpython.data.service;

import android.content.Context;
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
public final class PythonExecutionService_Factory implements Factory<PythonExecutionService> {
  private final Provider<Context> contextProvider;

  public PythonExecutionService_Factory(Provider<Context> contextProvider) {
    this.contextProvider = contextProvider;
  }

  @Override
  public PythonExecutionService get() {
    return newInstance(contextProvider.get());
  }

  public static PythonExecutionService_Factory create(Provider<Context> contextProvider) {
    return new PythonExecutionService_Factory(contextProvider);
  }

  public static PythonExecutionService newInstance(Context context) {
    return new PythonExecutionService(context);
  }
}
