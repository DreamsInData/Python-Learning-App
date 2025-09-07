package com.ashutosh.learnpython.di;

import com.ashutosh.learnpython.data.database.dao.ChapterDao;
import com.ashutosh.learnpython.data.repository.ChapterRepository;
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
public final class RepositoryModule_ProvideChapterRepositoryFactory implements Factory<ChapterRepository> {
  private final Provider<ChapterDao> chapterDaoProvider;

  public RepositoryModule_ProvideChapterRepositoryFactory(Provider<ChapterDao> chapterDaoProvider) {
    this.chapterDaoProvider = chapterDaoProvider;
  }

  @Override
  public ChapterRepository get() {
    return provideChapterRepository(chapterDaoProvider.get());
  }

  public static RepositoryModule_ProvideChapterRepositoryFactory create(
      Provider<ChapterDao> chapterDaoProvider) {
    return new RepositoryModule_ProvideChapterRepositoryFactory(chapterDaoProvider);
  }

  public static ChapterRepository provideChapterRepository(ChapterDao chapterDao) {
    return Preconditions.checkNotNullFromProvides(RepositoryModule.INSTANCE.provideChapterRepository(chapterDao));
  }
}
