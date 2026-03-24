package com.expensetracker.data.repository

import com.expensetracker.data.db.dao.TransactionDao
import com.expensetracker.data.db.entities.toDomain
import com.expensetracker.data.db.entities.toEntity
import com.expensetracker.data.sms.SmsParser
import com.expensetracker.domain.model.*
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.time.LocalDateTime
import java.time.ZoneOffset
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class TransactionRepository @Inject constructor(
    private val dao: TransactionDao,
    private val smsParser: SmsParser
) {

    fun getAllTransactions(): Flow<List<Transaction>> =
        dao.getAllTransactions().map { list -> list.map { it.toDomain() } }

    fun getRecentTransactions(limit: Int = 10): Flow<List<Transaction>> =
        dao.getRecentTransactions(limit).map { list -> list.map { it.toDomain() } }

    fun getTransactionsByMonth(month: Int, year: Int): Flow<List<Transaction>> {
        val monthStr = month.toString().padStart(2, '0')
        val yearStr = year.toString()
        return dao.getTransactionsByMonth(monthStr, yearStr)
            .map { list -> list.map { it.toDomain() } }
    }

    fun searchTransactions(query: String): Flow<List<Transaction>> =
        dao.searchTransactions(query).map { list -> list.map { it.toDomain() } }

    fun getTransactionsByCategory(category: Category): Flow<List<Transaction>> =
        dao.getTransactionsByCategory(category.name).map { list -> list.map { it.toDomain() } }

    suspend fun insertTransaction(transaction: Transaction): Long =
        dao.insert(transaction.toEntity())

    suspend fun insertTransactionWithHash(transaction: Transaction, hash: String): Long =
        dao.insert(transaction.toEntity(hash))

    suspend fun updateTransaction(transaction: Transaction) =
        dao.update(transaction.toEntity())

    suspend fun deleteTransaction(transaction: Transaction) =
        dao.delete(transaction.toEntity())

    suspend fun deleteTransactionById(id: Long) =
        dao.deleteById(id)

    suspend fun isDuplicate(hash: String): Boolean =
        dao.existsBySmsHash(hash)

    suspend fun getMonthlyStats(month: Int, year: Int): MonthlyStats {
        val monthStr = month.toString().padStart(2, '0')
        val yearStr = year.toString()

        val totalExpense = dao.getTotalExpenseForMonth(monthStr, yearStr) ?: 0.0
        val totalIncome = dao.getTotalIncomeForMonth(monthStr, yearStr) ?: 0.0
        val categoryTotals = dao.getCategoryTotalsForMonth(monthStr, yearStr)

        val categoryBreakdown = categoryTotals.associate { ct ->
            Category.valueOf(ct.category) to ct.total
        }

        return MonthlyStats(
            month = month,
            year = year,
            totalIncome = totalIncome,
            totalExpense = totalExpense,
            categoryBreakdown = categoryBreakdown,
            transactionCount = categoryTotals.size
        )
    }

    suspend fun getDailySpends(month: Int, year: Int): List<DailySpend> {
        val monthStr = month.toString().padStart(2, '0')
        val yearStr = year.toString()
        return dao.getDailyTotalsForMonth(monthStr, yearStr).map {
            DailySpend(date = it.day, amount = it.total)
        }
    }

    suspend fun getCategoryStats(month: Int, year: Int): List<CategoryStat> {
        val monthStr = month.toString().padStart(2, '0')
        val yearStr = year.toString()
        val totals = dao.getCategoryTotalsForMonth(monthStr, yearStr)
        val grandTotal = totals.sumOf { it.total }
        return totals.map { ct ->
            CategoryStat(
                category = Category.valueOf(ct.category),
                amount = ct.total,
                percentage = if (grandTotal > 0) (ct.total / grandTotal * 100).toFloat() else 0f,
                count = 1
            )
        }.sortedByDescending { it.amount }
    }

    suspend fun processSms(smsBody: String, sender: String, receivedAt: LocalDateTime): Boolean {
        val hash = smsParser.computeHash(smsBody, sender)
        if (isDuplicate(hash)) return false

        val parsed = smsParser.parse(smsBody, sender, receivedAt) ?: return false
        val transaction = smsParser.parsedSmsToTransaction(parsed)
        val result = insertTransactionWithHash(transaction, hash)
        return result > 0
    }

    suspend fun getTransactionCount(): Int = dao.getCount()
}
