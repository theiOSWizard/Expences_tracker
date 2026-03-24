package com.expensetracker.data.repository;

import com.expensetracker.data.db.dao.TransactionDao;
import com.expensetracker.data.sms.SmsParser;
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
public final class TransactionRepository_Factory implements Factory<TransactionRepository> {
  private final Provider<TransactionDao> daoProvider;

  private final Provider<SmsParser> smsParserProvider;

  public TransactionRepository_Factory(Provider<TransactionDao> daoProvider,
      Provider<SmsParser> smsParserProvider) {
    this.daoProvider = daoProvider;
    this.smsParserProvider = smsParserProvider;
  }

  @Override
  public TransactionRepository get() {
    return newInstance(daoProvider.get(), smsParserProvider.get());
  }

  public static TransactionRepository_Factory create(Provider<TransactionDao> daoProvider,
      Provider<SmsParser> smsParserProvider) {
    return new TransactionRepository_Factory(daoProvider, smsParserProvider);
  }

  public static TransactionRepository newInstance(TransactionDao dao, SmsParser smsParser) {
    return new TransactionRepository(dao, smsParser);
  }
}
