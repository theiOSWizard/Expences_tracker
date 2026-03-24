package com.expensetracker.di

import android.content.Context
import androidx.room.Room
import com.expensetracker.data.db.AppDatabase
import com.expensetracker.data.db.dao.TransactionDao
import com.expensetracker.data.repository.TransactionRepository
import com.expensetracker.data.sms.CategoryClassifier
import com.expensetracker.data.sms.SmsParser
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides @Singleton
    fun provideDatabase(@ApplicationContext ctx: Context): AppDatabase =
        Room.databaseBuilder(ctx, AppDatabase::class.java, AppDatabase.DATABASE_NAME)
            .fallbackToDestructiveMigration()
            .build()

    @Provides @Singleton
    fun provideTransactionDao(db: AppDatabase): TransactionDao = db.transactionDao()

    @Provides @Singleton
    fun provideCategoryClassifier() = CategoryClassifier()

    @Provides @Singleton
    fun provideSmsParser(classifier: CategoryClassifier) = SmsParser(classifier)

    @Provides @Singleton
    fun provideTransactionRepository(dao: TransactionDao, parser: SmsParser) =
        TransactionRepository(dao, parser)
}
