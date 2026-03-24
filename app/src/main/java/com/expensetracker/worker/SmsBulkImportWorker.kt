package com.expensetracker.worker

import android.content.Context
import android.provider.Telephony
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import androidx.work.workDataOf
import com.expensetracker.data.repository.TransactionRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

@HiltWorker
class SmsBulkImportWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val repository: TransactionRepository
) : CoroutineWorker(context, params) {

    override suspend fun doWork(): Result {
        var count = 0
        try {
            val cursor = applicationContext.contentResolver.query(
                Telephony.Sms.Inbox.CONTENT_URI,
                arrayOf(Telephony.Sms.ADDRESS, Telephony.Sms.BODY, Telephony.Sms.DATE),
                null, null,
                "${Telephony.Sms.DATE} DESC"
            )
            cursor?.use {
                val addrIdx = it.getColumnIndex(Telephony.Sms.ADDRESS)
                val bodyIdx = it.getColumnIndex(Telephony.Sms.BODY)
                val dateIdx = it.getColumnIndex(Telephony.Sms.DATE)
                while (it.moveToNext()) {
                    val sender = it.getString(addrIdx) ?: ""
                    val body = it.getString(bodyIdx) ?: continue
                    val date = it.getLong(dateIdx)
                    val ts = LocalDateTime.ofInstant(Instant.ofEpochMilli(date), ZoneId.systemDefault())
                    val inserted = repository.processSms(body, sender, ts)
                    if (inserted) count++
                }
            }
        } catch (e: Exception) {
            return Result.failure()
        }
        return Result.success(workDataOf("inserted_count" to count))
    }
}
