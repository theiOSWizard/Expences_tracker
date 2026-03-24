package com.expensetracker.ui.manual;

import com.expensetracker.data.repository.TransactionRepository;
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
    "KotlinInternalInJava",
    "cast"
})
public final class ManualEntryViewModel_Factory implements Factory<ManualEntryViewModel> {
  private final Provider<TransactionRepository> repositoryProvider;

  public ManualEntryViewModel_Factory(Provider<TransactionRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public ManualEntryViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static ManualEntryViewModel_Factory create(
      Provider<TransactionRepository> repositoryProvider) {
    return new ManualEntryViewModel_Factory(repositoryProvider);
  }

  public static ManualEntryViewModel newInstance(TransactionRepository repository) {
    return new ManualEntryViewModel(repository);
  }
}
