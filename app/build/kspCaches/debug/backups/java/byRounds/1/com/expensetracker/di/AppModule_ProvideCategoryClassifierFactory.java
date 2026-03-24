package com.expensetracker.di;

import com.expensetracker.data.sms.CategoryClassifier;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
    "KotlinInternalInJava",
    "cast"
})
public final class AppModule_ProvideCategoryClassifierFactory implements Factory<CategoryClassifier> {
  @Override
  public CategoryClassifier get() {
    return provideCategoryClassifier();
  }

  public static AppModule_ProvideCategoryClassifierFactory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CategoryClassifier provideCategoryClassifier() {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCategoryClassifier());
  }

  private static final class InstanceHolder {
    private static final AppModule_ProvideCategoryClassifierFactory INSTANCE = new AppModule_ProvideCategoryClassifierFactory();
  }
}
