package com.expensetracker.domain.model

data class MonthlyStats(
    val month: Int,
    val year: Int,
    val totalIncome: Double,
    val totalExpense: Double,
    val categoryBreakdown: Map<Category, Double>,
    val transactionCount: Int
) {
    val balance: Double get() = totalIncome - totalExpense
}

data class CategoryStat(
    val category: Category,
    val amount: Double,
    val percentage: Float,
    val count: Int
)

data class DailySpend(val date: String, val amount: Double)
