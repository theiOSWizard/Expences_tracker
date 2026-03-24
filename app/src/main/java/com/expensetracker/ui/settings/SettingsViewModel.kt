package com.expensetracker.ui.settings

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import com.expensetracker.data.repository.TransactionRepository
import com.expensetracker.worker.SmsBulkImportWorker
import dagger.hilt.android.lifecycle.HiltViewModel
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val transactionCount: Int = 0,
    val importStatus: String = "",
    val isImporting: Boolean = false
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repository: TransactionRepository,
    @ApplicationContext private val context: Context
) : ViewModel() {

    private val _uiState = MutableStateFlow(SettingsUiState())
    val uiState: StateFlow<SettingsUiState> = _uiState

    init { loadStats() }

    fun loadStats() {
        viewModelScope.launch {
            val count = repository.getTransactionCount()
            _uiState.value = _uiState.value.copy(transactionCount = count)
        }
    }

    fun importSmsHistory() {
        _uiState.value = _uiState.value.copy(isImporting = true, importStatus = "Importing SMS history…")
        val request = OneTimeWorkRequestBuilder<SmsBulkImportWorker>().build()
        WorkManager.getInstance(context).enqueue(request)
        _uiState.value = _uiState.value.copy(isImporting = false, importStatus = "Import started in background")
        loadStats()
    }

    fun exportToCsv() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(importStatus = "Export feature coming soon!")
        }
    }
}
