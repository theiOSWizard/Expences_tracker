package com.expensetracker.di;

import com.expensetracker.data.sms.CategoryClassifier;
import com.expensetracker.data.sms.SmsParser;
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
    "KotlinInternalInJava",
    "cast"
})
public final class AppModule_ProvideSmsParserFactory implements Factory<SmsParser> {
  private final Provider<CategoryClassifier> classifierProvider;

  public AppModule_ProvideSmsParserFactory(Provider<CategoryClassifier> classifierProvider) {
    this.classifierProvider = classifierProvider;
  }

  @Override
  public SmsParser get() {
    return provideSmsParser(classifierProvider.get());
  }

  public static AppModule_ProvideSmsParserFactory create(
      Provider<CategoryClassifier> classifierProvider) {
    return new AppModule_ProvideSmsParserFactory(classifierProvider);
  }

  public static SmsParser provideSmsParser(CategoryClassifier classifier) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideSmsParser(classifier));
  }
}
