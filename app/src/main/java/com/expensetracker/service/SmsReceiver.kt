package com.expensetracker.service

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony
import androidx.work.*
import com.expensetracker.worker.SmsProcessWorker
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SmsReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return
        val messages = Telephony.Sms.Intents.getMessagesFromIntent(intent)
        messages?.forEach { msg ->
            val body = msg.messageBody ?: return@forEach
            val sender = msg.originatingAddress ?: ""
            val data = workDataOf(
                SmsProcessWorker.KEY_BODY to body,
                SmsProcessWorker.KEY_SENDER to sender,
                SmsProcessWorker.KEY_TIMESTAMP to System.currentTimeMillis()
            )
            val request = OneTimeWorkRequestBuilder<SmsProcessWorker>()
                .setInputData(data)
                .setConstraints(Constraints.Builder().build())
                .build()
            WorkManager.getInstance(context).enqueue(request)
        }
    }
}
