package com.expensetracker.worker

import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.expensetracker.data.repository.TransactionRepository
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject
import java.time.Instant
import java.time.LocalDateTime
import java.time.ZoneId

@HiltWorker
class SmsProcessWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted params: WorkerParameters,
    private val repository: TransactionRepository
) : CoroutineWorker(context, params) {

    companion object {
        const val KEY_BODY = "sms_body"
        const val KEY_SENDER = "sms_sender"
        const val KEY_TIMESTAMP = "sms_timestamp"
    }

    override suspend fun doWork(): Result {
        val body = inputData.getString(KEY_BODY) ?: return Result.failure()
        val sender = inputData.getString(KEY_SENDER) ?: ""
        val ts = inputData.getLong(KEY_TIMESTAMP, System.currentTimeMillis())
        val receivedAt = LocalDateTime.ofInstant(Instant.ofEpochMilli(ts), ZoneId.systemDefault())

        val inserted = repository.processSms(body, sender, receivedAt)
        if (inserted) showNotification()
        return Result.success()
    }

    private fun showNotification() {
        if (ContextCompat.checkSelfPermission(applicationContext,
                android.Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) return
        val nm = applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val notification = NotificationCompat.Builder(applicationContext, "transactions")
            .setSmallIcon(android.R.drawable.ic_dialog_info)
            .setContentTitle("New Transaction Detected")
            .setContentText("Tap to view details")
            .setAutoCancel(true)
            .build()
        nm.notify(System.currentTimeMillis().toInt(), notification)
    }
}
