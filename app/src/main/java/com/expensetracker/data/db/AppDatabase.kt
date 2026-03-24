package com.expensetracker.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.expensetracker.data.db.dao.TransactionDao
import com.expensetracker.data.db.entities.TransactionEntity

@Database(
    entities = [TransactionEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun transactionDao(): TransactionDao

    companion object {
        const val DATABASE_NAME = "expense_tracker_db"
    }
}
