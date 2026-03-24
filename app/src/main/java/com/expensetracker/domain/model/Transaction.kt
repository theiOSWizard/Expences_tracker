package com.expensetracker.domain.model

import java.time.LocalDateTime

data class Transaction(
    val id: Long = 0,
    val amount: Double,
    val type: TransactionType,
    val category: Category,
    val merchant: String,
    val timestamp: LocalDateTime,
    val source: TransactionSource,
    val rawSms: String? = null,
    val note: String? = null
)

enum class TransactionType { CREDIT, DEBIT }
enum class TransactionSource { SMS, MANUAL }

enum class Category(val displayName: String, val emoji: String) {
    FOOD("Food & Dining", "🍔"),
    TRANSPORT("Transport", "🚗"),
    BILLS("Bills & Utilities", "💡"),
    SHOPPING("Shopping", "🛍️"),
    ENTERTAINMENT("Entertainment", "🎬"),
    HEALTH("Health & Medical", "💊"),
    EDUCATION("Education", "📚"),
    TRAVEL("Travel", "✈️"),
    GROCERIES("Groceries", "🛒"),
    FUEL("Fuel", "⛽"),
    RECHARGE("Recharge & Plans", "📱"),
    TRANSFER("Transfer", "🏦"),
    INCOME("Income", "💰"),
    OTHER("Other", "💳");
    companion object {
        fun fromDisplayName(name: String): Category =
            values().find { it.displayName.equals(name, ignoreCase = true) } ?: OTHER
    }
}
