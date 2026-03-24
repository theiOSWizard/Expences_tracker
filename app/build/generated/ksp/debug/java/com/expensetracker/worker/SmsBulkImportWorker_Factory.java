package com.expensetracker.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.expensetracker.data.repository.TransactionRepository;
import dagger.internal.DaggerGenerated;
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
public final class SmsBulkImportWorker_Factory {
  private final Provider<TransactionRepository> repositoryProvider;

  public SmsBulkImportWorker_Factory(Provider<TransactionRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  public SmsBulkImportWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, repositoryProvider.get());
  }

  public static SmsBulkImportWorker_Factory create(
      Provider<TransactionRepository> repositoryProvider) {
    return new SmsBulkImportWorker_Factory(repositoryProvider);
  }

  public static SmsBulkImportWorker newInstance(Context context, WorkerParameters params,
      TransactionRepository repository) {
    return new SmsBulkImportWorker(context, params, repository);
  }
}
