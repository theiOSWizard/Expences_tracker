package com.expensetracker.data.sms;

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
    "KotlinInternalInJava",
    "cast"
})
public final class SmsParser_Factory implements Factory<SmsParser> {
  private final Provider<CategoryClassifier> categoryClassifierProvider;

  public SmsParser_Factory(Provider<CategoryClassifier> categoryClassifierProvider) {
    this.categoryClassifierProvider = categoryClassifierProvider;
  }

  @Override
  public SmsParser get() {
    return newInstance(categoryClassifierProvider.get());
  }

  public static SmsParser_Factory create(Provider<CategoryClassifier> categoryClassifierProvider) {
    return new SmsParser_Factory(categoryClassifierProvider);
  }

  public static SmsParser newInstance(CategoryClassifier categoryClassifier) {
    return new SmsParser(categoryClassifier);
  }
}
