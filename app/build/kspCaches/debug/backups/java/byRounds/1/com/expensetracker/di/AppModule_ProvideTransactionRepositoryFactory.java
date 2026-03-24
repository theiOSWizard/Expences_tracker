package com.expensetracker.di;

import com.expensetracker.data.db.dao.TransactionDao;
import com.expensetracker.data.repository.TransactionRepository;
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
public final class AppModule_ProvideTransactionRepositoryFactory implements Factory<TransactionRepository> {
  private final Provider<TransactionDao> daoProvider;

  private final Provider<SmsParser> parserProvider;

  public AppModule_ProvideTransactionRepositoryFactory(Provider<TransactionDao> daoProvider,
      Provider<SmsParser> parserProvider) {
    this.daoProvider = daoProvider;
    this.parserProvider = parserProvider;
  }

  @Override
  public TransactionRepository get() {
    return provideTransactionRepository(daoProvider.get(), parserProvider.get());
  }

  public static AppModule_ProvideTransactionRepositoryFactory create(
      Provider<TransactionDao> daoProvider, Provider<SmsParser> parserProvider) {
    return new AppModule_ProvideTransactionRepositoryFactory(daoProvider, parserProvider);
  }

  public static TransactionRepository provideTransactionRepository(TransactionDao dao,
      SmsParser parser) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideTransactionRepository(dao, parser));
  }
}
