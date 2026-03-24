package com.expensetracker.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.expensetracker.data.repository.TransactionRepository
import com.expensetracker.domain.model.MonthlyStats
import com.expensetracker.domain.model.Transaction
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

data class DashboardUiState(
    val recentTransactions: List<Transaction> = emptyList(),
    val monthlyStats: MonthlyStats? = null,
    val isLoading: Boolean = true,
    val currentMonth: LocalDate = LocalDate.now()
)

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: TransactionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(DashboardUiState())
    val uiState: StateFlow<DashboardUiState> = _uiState.asStateFlow()

    init {
        loadDashboard()
    }

    fun loadDashboard() {
        val now = LocalDate.now()
        viewModelScope.launch {
            repository.getRecentTransactions(5).collectLatest { transactions ->
                val stats = repository.getMonthlyStats(now.monthValue, now.year)
                _uiState.update { it.copy(
                    recentTransactions = transactions,
                    monthlyStats = stats,
                    isLoading = false,
                    currentMonth = now
                )}
            }
        }
    }

    fun deleteTransaction(transaction: Transaction) {
        viewModelScope.launch {
            repository.deleteTransaction(transaction)
        }
    }
}
