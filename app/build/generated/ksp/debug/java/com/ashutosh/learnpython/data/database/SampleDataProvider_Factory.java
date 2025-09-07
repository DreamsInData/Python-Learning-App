package com.ashutosh.learnpython.data.database;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class SampleDataProvider_Factory implements Factory<SampleDataProvider> {
  @Override
  public SampleDataProvider get() {
    return newInstance();
  }

  public static SampleDataProvider_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static SampleDataProvider newInstance() {
    return new SampleDataProvider();
  }

  private static final class InstanceHolder {
    private static final SampleDataProvider_Factory INSTANCE = new SampleDataProvider_Factory();
  }
}
