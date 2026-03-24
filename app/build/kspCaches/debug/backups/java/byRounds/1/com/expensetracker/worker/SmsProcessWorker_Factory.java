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
public final class SmsProcessWorker_Factory {
  private final Provider<TransactionRepository> repositoryProvider;

  public SmsProcessWorker_Factory(Provider<TransactionRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  public SmsProcessWorker get(Context context, WorkerParameters params) {
    return newInstance(context, params, repositoryProvider.get());
  }

  public static SmsProcessWorker_Factory create(
      Provider<TransactionRepository> repositoryProvider) {
    return new SmsProcessWorker_Factory(repositoryProvider);
  }

  public static SmsProcessWorker newInstance(Context context, WorkerParameters params,
      TransactionRepository repository) {
    return new SmsProcessWorker(context, params, repository);
  }
}
