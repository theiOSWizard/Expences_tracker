package com.expensetracker.ui.dashboard

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.TrendingDown
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.expensetracker.ui.components.SmsPermissionGate
import com.expensetracker.ui.components.TransactionCard
import java.time.format.TextStyle
import java.util.Locale

@Composable
fun DashboardScreen(navController: NavController, viewModel: DashboardViewModel = hiltViewModel()) {
    SmsPermissionGate {
        val state by viewModel.uiState.collectAsStateWithLifecycle()
        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                val monthName = state.currentMonth.month.getDisplayName(TextStyle.FULL, Locale.getDefault())
                Text("$monthName ${state.currentMonth.year}",
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold)
            }
            item {
                state.monthlyStats?.let { stats ->
                    BalanceCard(
                        income = stats.totalIncome,
                        expense = stats.totalExpense,
                        balance = stats.balance
                    )
                }
            }
            if (state.recentTransactions.isNotEmpty()) {
                item {
                    Text("Recent Transactions",
                        style = MaterialTheme.typography.titleLarge,
                        fontWeight = FontWeight.SemiBold)
                }
                items(state.recentTransactions, key = { it.id }) { tx ->
                    TransactionCard(
                        transaction = tx,
                        onDelete = { viewModel.deleteTransaction(tx) }
                    )
                }
            } else if (!state.isLoading) {
                item {
                    Box(Modifier.fillMaxWidth().padding(32.dp), contentAlignment = Alignment.Center) {
                        Text("No transactions yet.\nSMS alerts will appear here automatically.",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                }
            }
        }
    }
}

@Composable
fun BalanceCard(income: Double, expense: Double, balance: Double) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
    ) {
        Column(Modifier.padding(20.dp)) {
            Text("Net Balance", style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.onPrimaryContainer)
            Spacer(Modifier.height(4.dp))
            Text("₹%.2f".format(balance),
                style = MaterialTheme.typography.displayLarge.copy(fontWeight = FontWeight.Bold),
                color = if (balance >= 0) Color(0xFF43A047) else Color(0xFFE53935))
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth()) {
                StatChip(label = "Income", amount = income,
                    icon = Icons.Default.TrendingUp, color = Color(0xFF43A047),
                    modifier = Modifier.weight(1f))
                Spacer(Modifier.width(12.dp))
                StatChip(label = "Expense", amount = expense,
                    icon = Icons.Default.TrendingDown, color = Color(0xFFE53935),
                    modifier = Modifier.weight(1f))
            }
        }
    }
}

@Composable
fun StatChip(label: String, amount: Double, icon: androidx.compose.ui.graphics.vector.ImageVector, color: Color, modifier: Modifier = Modifier) {
    Surface(modifier, shape = RoundedCornerShape(12.dp), color = color.copy(alpha = 0.15f)) {
        Row(Modifier.padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
            Spacer(Modifier.width(8.dp))
            Column {
                Text(label, style = MaterialTheme.typography.labelSmall, color = color)
                Text("₹%.2f".format(amount), style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold, color = color)
            }
        }
    }
}
