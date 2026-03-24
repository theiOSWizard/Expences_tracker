package com.expensetracker.worker;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class SmsProcessWorker_AssistedFactory_Impl implements SmsProcessWorker_AssistedFactory {
  private final SmsProcessWorker_Factory delegateFactory;

  SmsProcessWorker_AssistedFactory_Impl(SmsProcessWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public SmsProcessWorker create(Context p0, WorkerParameters p1) {
    return delegateFactory.get(p0, p1);
  }

  public static Provider<SmsProcessWorker_AssistedFactory> create(
      SmsProcessWorker_Factory delegateFactory) {
    return InstanceFactory.create(new SmsProcessWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<SmsProcessWorker_AssistedFactory> createFactoryProvider(
      SmsProcessWorker_Factory delegateFactory) {
    return InstanceFactory.create(new SmsProcessWorker_AssistedFactory_Impl(delegateFactory));
  }
}
