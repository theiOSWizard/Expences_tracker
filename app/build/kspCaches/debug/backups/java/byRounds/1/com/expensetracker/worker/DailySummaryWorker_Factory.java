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
public final class DailySummaryWorker_Factory {
  private final Provider<TransactionRepository> repositoryProvider;

  public DailySummaryWorker_Factory(Provider<TransactionRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  public DailySummaryWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, repositoryProvider.get());
  }

  public static DailySummaryWorker_Factory create(
      Provider<TransactionRepository> repositoryProvider) {
    return new DailySummaryWorker_Factory(repositoryProvider);
  }

  public static DailySummaryWorker newInstance(Context context, WorkerParameters params,
      TransactionRepository repository) {
    return new DailySummaryWorker(context, params, repository);
  }
}
