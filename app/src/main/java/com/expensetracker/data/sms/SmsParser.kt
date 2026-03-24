package com.expensetracker.data.sms

import com.expensetracker.domain.model.Category
import com.expensetracker.domain.model.Transaction
import com.expensetracker.domain.model.TransactionSource
import com.expensetracker.domain.model.TransactionType
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import javax.inject.Inject
import javax.inject.Singleton

data class ParsedSms(
    val amount: Double,
    val type: TransactionType,
    val merchant: String,
    val timestamp: LocalDateTime,
    val rawSms: String
)

@Singleton
class SmsParser @Inject constructor(
    private val categoryClassifier: CategoryClassifier
) {

    companion object {
        // Amount patterns
        private val AMOUNT_PATTERNS = listOf(
            Regex("""(?:INR|Rs\.?|₹)\s*([\d,]+(?:\.\d{1,2})?)""", RegexOption.IGNORE_CASE),
            Regex("""([\d,]+(?:\.\d{1,2})?)\s*(?:INR|Rs\.?|₹)""", RegexOption.IGNORE_CASE),
            Regex("""(?:debited|credited|spent|paid|received)\s+(?:INR|Rs\.?|₹)?\s*([\d,]+(?:\.\d{1,2})?)""", RegexOption.IGNORE_CASE),
            Regex("""(?:amount|amt)(?:\s+of)?\s+(?:INR|Rs\.?|₹)?\s*([\d,]+(?:\.\d{1,2})?)""", RegexOption.IGNORE_CASE)
        )

        // Debit keywords
        private val DEBIT_KEYWORDS = listOf(
            "debited", "debit", "spent", "paid", "payment", "purchase",
            "withdrawn", "withdrawal", "charged", "deducted", "used at",
            "transaction at", "pos txn", "upi/dr", "neft/dr", "imps/dr"
        )

        // Credit keywords
        private val CREDIT_KEYWORDS = listOf(
            "credited", "credit", "received", "added", "deposited",
            "refund", "cashback", "reward", "upi/cr", "neft/cr", "imps/cr",
            "salary", "reversal"
        )

        // OTP/Spam filters
        private val IGNORE_PATTERNS = listOf(
            Regex("""otp\s+(?:is|:)\s+\d+""", RegexOption.IGNORE_CASE),
            Regex("""your\s+(?:otp|password|pin)\s+(?:is|for)""", RegexOption.IGNORE_CASE),
            Regex("""verification\s+code""", RegexOption.IGNORE_CASE),
            Regex("""click\s+here\s+to\s+verify""", RegexOption.IGNORE_CASE),
            Regex("""congratulations\s+you\s+(?:have\s+)?won""", RegexOption.IGNORE_CASE),
            Regex("""offer\s+expires""", RegexOption.IGNORE_CASE),
            Regex("""loan\s+(?:offer|approved|eligib)""", RegexOption.IGNORE_CASE)
        )

        // Bank sender IDs
        private val BANK_SENDERS = setOf(
            "HDFCBK", "ICICIB", "SBIINB", "AXISBK", "KOTAKB", "YESBNK",
            "PNBSMS", "PUNBNK", "BOIIND", "CENTBK", "CANBNK", "UNIONB", "INDBNK",
            "PAYTMB", "GPAY", "PHONEPE", "AMAZONP", "CREDCL", "AMZPAY",
            "IDFCFB", "RBLBNK", "FEDERL", "KVBBNK", "JUSPAY"
        )

        // Merchant extraction patterns
        private val MERCHANT_PATTERNS = listOf(
            Regex("""(?:at|to|from|@)\s+([A-Za-z0-9\s&'.\-]+?)(?:\s+on|\s+for|\s+via|\s+ref|\.|\n|$)""", RegexOption.IGNORE_CASE),
            Regex("""(?:merchant|shop|store|outlet):\s*([A-Za-z0-9\s&'.\-]+?)(?:\s+on|\.|,|\n|$)""", RegexOption.IGNORE_CASE),
            Regex("""(?:UPI|IMPS|NEFT)\s+(?:to|from)\s+([A-Za-z0-9\s&'.\-]+?)(?:\s+on|\.|,|\n|$)""", RegexOption.IGNORE_CASE),
            Regex("""(?:paid|transferred)\s+(?:to|at)\s+([A-Za-z0-9\s&'.\-]+?)(?:\s+via|\s+on|\.|$)""", RegexOption.IGNORE_CASE)
        )
    }

    fun parse(smsBody: String, sender: String = "", receivedAt: LocalDateTime = LocalDateTime.now()): ParsedSms? {
        val normalizedSms = smsBody.trim()

        // Filter out OTPs and spam
        if (shouldIgnore(normalizedSms)) return null

        // Check if it's a financial SMS
        if (!isFinancialSms(normalizedSms, sender)) return null

        val amount = extractAmount(normalizedSms) ?: return null
        val type = detectTransactionType(normalizedSms)
        val merchant = extractMerchant(normalizedSms)

        return ParsedSms(
            amount = amount,
            type = type,
            merchant = merchant,
            timestamp = receivedAt,
            rawSms = normalizedSms
        )
    }

    fun parsedSmsToTransaction(parsed: ParsedSms): Transaction {
        val category = categoryClassifier.classify(parsed.merchant, parsed.rawSms, parsed.type)
        return Transaction(
            amount = parsed.amount,
            type = parsed.type,
            category = category,
            merchant = parsed.merchant,
            timestamp = parsed.timestamp,
            source = TransactionSource.SMS,
            rawSms = parsed.rawSms
        )
    }

    private fun shouldIgnore(sms: String): Boolean {
        return IGNORE_PATTERNS.any { it.containsMatchIn(sms) }
    }

    private fun isFinancialSms(sms: String, sender: String): Boolean {
        val smsLower = sms.lowercase()
        val senderUpper = sender.uppercase()

        // Check if sender is known bank
        if (BANK_SENDERS.any { senderUpper.contains(it) }) return true

        // Check for financial keywords
        val financialKeywords = listOf(
            "debited", "credited", "rs.", "inr", "₹", "account", "a/c", "acct", "balance", "bal",
            "transaction", "txn", "payment", "upi", "imps", "neft", "rtgs",
            "card", "bank", "atm", "withdraw", "deposit"
        )
        val keywordCount = financialKeywords.count { smsLower.contains(it) }
        return keywordCount >= 2
    }

    private fun extractAmount(sms: String): Double? {
        for (pattern in AMOUNT_PATTERNS) {
            val match = pattern.find(sms)
            if (match != null) {
                val amountStr = match.groupValues[1].replace(",", "")
                return amountStr.toDoubleOrNull()
            }
        }
        return null
    }

    private fun detectTransactionType(sms: String): TransactionType {
        val smsLower = sms.lowercase()
        val debitScore = DEBIT_KEYWORDS.count { smsLower.contains(it) }
        val creditScore = CREDIT_KEYWORDS.count { smsLower.contains(it) }
        return if (creditScore > debitScore) TransactionType.CREDIT else TransactionType.DEBIT
    }

    private fun extractMerchant(sms: String): String {
        for (pattern in MERCHANT_PATTERNS) {
            val match = pattern.find(sms)
            if (match != null) {
                val merchant = match.groupValues[1].trim()
                if (merchant.length in 2..50) {
                    return cleanMerchantName(merchant)
                }
            }
        }
        return extractFallbackMerchant(sms)
    }

    private fun cleanMerchantName(name: String): String {
        return name
            .replace(Regex("""\s+"""), " ")
            .replace(Regex("""[^\w\s&'.\-]"""), "")
            .trim()
            .split(" ")
            .take(4)
            .joinToString(" ")
            .ifEmpty { "Unknown" }
    }

    private fun extractFallbackMerchant(sms: String): String {
        // Extract VPA or account info as fallback
        val vpaPattern = Regex("""[\w.]+@[\w.]+""")
        val vpaMatch = vpaPattern.find(sms)
        if (vpaMatch != null) return vpaMatch.value

        // Look for capitalized words that might be merchant names
        val words = sms.split(" ")
        val capitalized = words.filter { it.length > 3 && it[0].isUpperCase() && it.all { c -> c.isLetterOrDigit() } }
        return capitalized.take(2).joinToString(" ").ifEmpty { "Unknown" }
    }

    fun computeHash(sms: String, sender: String): String {
        return "${sender}_${sms.hashCode()}"
    }
}
