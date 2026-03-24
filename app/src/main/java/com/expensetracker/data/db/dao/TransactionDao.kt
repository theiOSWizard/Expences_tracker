package com.expensetracker.data.db.dao

import androidx.room.*
import com.expensetracker.data.db.entities.TransactionEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(transaction: TransactionEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertAll(transactions: List<TransactionEntity>): List<Long>

    @Update
    suspend fun update(transaction: TransactionEntity)

    @Delete
    suspend fun delete(transaction: TransactionEntity)

    @Query("DELETE FROM transactions WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("SELECT * FROM transactions ORDER BY timestamp DESC")
    fun getAllTransactions(): Flow<List<TransactionEntity>>

    @Query("SELECT * FROM transactions WHERE id = :id")
    suspend fun getById(id: Long): TransactionEntity?

    @Query("""
        SELECT * FROM transactions 
        WHERE strftime('%m', datetime(timestamp/1000, 'unixepoch')) = :month
        AND strftime('%Y', datetime(timestamp/1000, 'unixepoch')) = :year
        ORDER BY timestamp DESC
    """)
    fun getTransactionsByMonth(month: String, year: String): Flow<List<TransactionEntity>>

    @Query("""
        SELECT * FROM transactions 
        WHERE timestamp BETWEEN :startTime AND :endTime
        ORDER BY timestamp DESC
    """)
    fun getTransactionsBetween(startTime: Long, endTime: Long): Flow<List<TransactionEntity>>

    @Query("""
        SELECT SUM(amount) FROM transactions 
        WHERE type = 'DEBIT'
        AND strftime('%m', datetime(timestamp/1000, 'unixepoch')) = :month
        AND strftime('%Y', datetime(timestamp/1000, 'unixepoch')) = :year
    """)
    suspend fun getTotalExpenseForMonth(month: String, year: String): Double?

    @Query("""
        SELECT SUM(amount) FROM transactions 
        WHERE type = 'CREDIT'
        AND strftime('%m', datetime(timestamp/1000, 'unixepoch')) = :month
        AND strftime('%Y', datetime(timestamp/1000, 'unixepoch')) = :year
    """)
    suspend fun getTotalIncomeForMonth(month: String, year: String): Double?

    @Query("""
        SELECT * FROM transactions 
        WHERE category = :category 
        ORDER BY timestamp DESC
    """)
    fun getTransactionsByCategory(category: String): Flow<List<TransactionEntity>>

    @Query("""
        SELECT * FROM transactions 
        WHERE merchant LIKE '%' || :query || '%'
        OR note LIKE '%' || :query || '%'
        ORDER BY timestamp DESC
    """)
    fun searchTransactions(query: String): Flow<List<TransactionEntity>>

    @Query("SELECT EXISTS(SELECT 1 FROM transactions WHERE smsHash = :hash)")
    suspend fun existsBySmsHash(hash: String): Boolean

    @Query("SELECT COUNT(*) FROM transactions")
    suspend fun getCount(): Int

    @Query("""
        SELECT category, SUM(amount) as total FROM transactions
        WHERE type = 'DEBIT'
        AND strftime('%m', datetime(timestamp/1000, 'unixepoch')) = :month
        AND strftime('%Y', datetime(timestamp/1000, 'unixepoch')) = :year
        GROUP BY category
    """)
    suspend fun getCategoryTotalsForMonth(month: String, year: String): List<CategoryTotal>

    @Query("""
        SELECT strftime('%d', datetime(timestamp/1000, 'unixepoch')) as day, 
               SUM(amount) as total
        FROM transactions
        WHERE type = 'DEBIT'
        AND strftime('%m', datetime(timestamp/1000, 'unixepoch')) = :month
        AND strftime('%Y', datetime(timestamp/1000, 'unixepoch')) = :year
        GROUP BY day
        ORDER BY day
    """)
    suspend fun getDailyTotalsForMonth(month: String, year: String): List<DailyTotal>

    @Query("SELECT * FROM transactions ORDER BY timestamp DESC LIMIT :limit")
    fun getRecentTransactions(limit: Int = 10): Flow<List<TransactionEntity>>
}

data class CategoryTotal(val category: String, val total: Double)
data class DailyTotal(val day: String, val total: Double)
