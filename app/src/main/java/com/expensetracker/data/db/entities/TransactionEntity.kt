package com.expensetracker.data.db.entities

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.expensetracker.domain.model.*
import java.time.LocalDateTime
import java.time.ZoneOffset

@Entity(
    tableName = "transactions",
    indices = [
        Index(value = ["timestamp"]),
        Index(value = ["type"]),
        Index(value = ["category"]),
        Index(value = ["smsHash"], unique = true)
    ]
)
data class TransactionEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val amount: Double,
    val type: String,
    val category: String,
    val merchant: String,
    val timestamp: Long,
    val source: String,
    val rawSms: String? = null,
    val note: String? = null,
    val smsHash: String? = null
)

fun TransactionEntity.toDomain(): Transaction = Transaction(
    id = id,
    amount = amount,
    type = TransactionType.valueOf(type),
    category = Category.valueOf(category),
    merchant = merchant,
    timestamp = LocalDateTime.ofEpochSecond(timestamp / 1000, 0, ZoneOffset.UTC),
    source = TransactionSource.valueOf(source),
    rawSms = rawSms,
    note = note
)

fun Transaction.toEntity(smsHash: String? = null): TransactionEntity = TransactionEntity(
    id = id,
    amount = amount,
    type = type.name,
    category = category.name,
    merchant = merchant,
    timestamp = timestamp.toEpochSecond(ZoneOffset.UTC) * 1000,
    source = source.name,
    rawSms = rawSms,
    note = note,
    smsHash = smsHash
)
