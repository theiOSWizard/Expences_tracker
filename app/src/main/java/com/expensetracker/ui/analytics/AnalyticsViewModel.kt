package com.expensetracker.ui.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.expensetracker.data.repository.TransactionRepository
import com.expensetracker.domain.model.CategoryStat
import com.expensetracker.domain.model.DailySpend
import com.expensetracker.domain.model.MonthlyStats
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.LocalDate
import javax.inject.Inject

data class AnalyticsUiState(
    val monthlyStats: MonthlyStats? = null,
    val categoryStats: List<CategoryStat> = emptyList(),
    val dailySpends: List<DailySpend> = emptyList(),
    val selectedMonth: LocalDate = LocalDate.now(),
    val isLoading: Boolean = true
)

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    private val repository: TransactionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(AnalyticsUiState())
    val uiState: StateFlow<AnalyticsUiState> = _uiState.asStateFlow()

    init { loadAnalytics(LocalDate.now()) }

    fun loadAnalytics(month: LocalDate) {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, selectedMonth = month) }
            val stats = repository.getMonthlyStats(month.monthValue, month.year)
            val catStats = repository.getCategoryStats(month.monthValue, month.year)
            val dailySpends = repository.getDailySpends(month.monthValue, month.year)
            _uiState.update { it.copy(
                monthlyStats = stats,
                categoryStats = catStats,
                dailySpends = dailySpends,
                isLoading = false
            )}
        }
    }

    fun goToPreviousMonth() {
        loadAnalytics(_uiState.value.selectedMonth.minusMonths(1))
    }

    fun goToNextMonth() {
        val next = _uiState.value.selectedMonth.plusMonths(1)
        if (!next.isAfter(LocalDate.now())) loadAnalytics(next)
    }
}
