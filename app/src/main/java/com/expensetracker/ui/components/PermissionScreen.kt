package com.expensetracker.ui.components

import android.Manifest
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Sms
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.google.accompanist.permissions.*

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun SmsPermissionGate(content: @Composable () -> Unit) {
    val permissions = rememberMultiplePermissionsState(
        listOf(Manifest.permission.READ_SMS, Manifest.permission.RECEIVE_SMS)
    )
    if (permissions.allPermissionsGranted) {
        content()
    } else {
        PermissionRationaleScreen(onGrant = { permissions.launchMultiplePermissionRequest() })
    }
}

@Composable
fun PermissionRationaleScreen(onGrant: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Icon(Icons.Default.Sms, contentDescription = null,
            modifier = Modifier.size(72.dp),
            tint = MaterialTheme.colorScheme.primary)
        Spacer(Modifier.height(24.dp))
        Text("SMS Permission Required",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))
        Text(
            "This app reads bank SMS alerts to automatically track your expenses. " +
            "Your data stays only on your device — nothing is sent to any server.",
            style = MaterialTheme.typography.bodyMedium,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Spacer(Modifier.height(32.dp))
        Button(onClick = onGrant, modifier = Modifier.fillMaxWidth()) {
            Text("Grant SMS Permission")
        }
    }
}
