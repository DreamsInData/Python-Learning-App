package com.ashutosh.learnpython.data.repository;

import com.ashutosh.learnpython.data.database.dao.ChapterDao;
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
public final class ChapterRepository_Factory implements Factory<ChapterRepository> {
  private final Provider<ChapterDao> chapterDaoProvider;

  public ChapterRepository_Factory(Provider<ChapterDao> chapterDaoProvider) {
    this.chapterDaoProvider = chapterDaoProvider;
  }

  @Override
  public ChapterRepository get() {
    return newInstance(chapterDaoProvider.get());
  }

  public static ChapterRepository_Factory create(Provider<ChapterDao> chapterDaoProvider) {
    return new ChapterRepository_Factory(chapterDaoProvider);
  }

  public static ChapterRepository newInstance(ChapterDao chapterDao) {
    return new ChapterRepository(chapterDao);
  }
}
