package com.expensetracker.data.sms;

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
    "KotlinInternalInJava",
    "cast"
})
public final class CategoryClassifier_Factory implements Factory<CategoryClassifier> {
  @Override
  public CategoryClassifier get() {
    return newInstance();
  }

  public static CategoryClassifier_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static CategoryClassifier newInstance() {
    return new CategoryClassifier();
  }

  private static final class InstanceHolder {
    private static final CategoryClassifier_Factory INSTANCE = new CategoryClassifier_Factory();
  }
}
