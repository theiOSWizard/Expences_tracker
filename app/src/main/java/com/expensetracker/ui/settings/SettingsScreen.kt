package com.expensetracker.ui.settings

import android.Manifest
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.rememberMultiplePermissionsState

@OptIn(ExperimentalPermissionsApi::class)
@Composable
fun SettingsScreen(viewModel: SettingsViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val smsPermissions = rememberMultiplePermissionsState(
        listOf(Manifest.permission.READ_SMS, Manifest.permission.RECEIVE_SMS)
    )

    Column(Modifier.fillMaxSize().padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text("Settings", style = MaterialTheme.typography.headlineMedium)

        // Permissions section
        SettingsCard {
            SettingsTile(
                icon = Icons.Default.Sms,
                title = "SMS Permission",
                subtitle = if (smsPermissions.allPermissionsGranted) "Granted ✓" else "Not granted — tap to enable",
                onClick = { if (!smsPermissions.allPermissionsGranted) smsPermissions.launchMultiplePermissionRequest() }
            )
        }

        // Stats section
        SettingsCard {
            Row(Modifier.fillMaxWidth().padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Default.Storage, null, tint = MaterialTheme.colorScheme.primary)
                Spacer(Modifier.width(12.dp))
                Column {
                    Text("Stored Transactions", style = MaterialTheme.typography.titleMedium)
                    Text("${state.transactionCount} records", style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        // Import / Export
        SettingsCard {
            SettingsTile(
                icon = Icons.Default.Download,
                title = "Import SMS History",
                subtitle = "Scan existing bank SMS messages",
                onClick = viewModel::importSmsHistory,
                trailing = {
                    if (state.isImporting) CircularProgressIndicator(Modifier.size(20.dp))
                }
            )
            Divider()
            SettingsTile(
                icon = Icons.Default.Upload,
                title = "Export to CSV",
                subtitle = "Download all transactions",
                onClick = viewModel::exportToCsv
            )
        }

        if (state.importStatus.isNotBlank()) {
            Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer)) {
                Text(state.importStatus, Modifier.padding(12.dp),
                    style = MaterialTheme.typography.bodyMedium)
            }
        }

        // About
        SettingsCard {
            SettingsTile(
                icon = Icons.Default.Info,
                title = "About",
                subtitle = "Expense Tracker v1.0 — Privacy-first, on-device only",
                onClick = {}
            )
        }
    }
}

@Composable
fun SettingsCard(content: @Composable ColumnScope.() -> Unit) {
    Card(Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(2.dp)) {
        Column(content = content)
    }
}

@Composable
fun SettingsTile(
    icon: ImageVector, title: String, subtitle: String,
    onClick: () -> Unit, trailing: @Composable (() -> Unit)? = null
) {
    Surface(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(24.dp))
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Text(subtitle, style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            trailing?.invoke()
        }
    }
}
