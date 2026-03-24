package com.expensetracker.ui.manual

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.expensetracker.data.repository.TransactionRepository
import com.expensetracker.domain.model.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.time.LocalDateTime
import javax.inject.Inject

data class ManualEntryUiState(
    val amount: String = "",
    val merchant: String = "",
    val note: String = "",
    val type: TransactionType = TransactionType.DEBIT,
    val category: Category = Category.OTHER,
    val isSuccess: Boolean = false,
    val error: String? = null
)

@HiltViewModel
class ManualEntryViewModel @Inject constructor(
    private val repository: TransactionRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(ManualEntryUiState())
    val uiState: StateFlow<ManualEntryUiState> = _uiState.asStateFlow()

    fun onAmountChange(v: String) { _uiState.value = _uiState.value.copy(amount = v) }
    fun onMerchantChange(v: String) { _uiState.value = _uiState.value.copy(merchant = v) }
    fun onNoteChange(v: String) { _uiState.value = _uiState.value.copy(note = v) }
    fun onTypeChange(v: TransactionType) { _uiState.value = _uiState.value.copy(type = v) }
    fun onCategoryChange(v: Category) { _uiState.value = _uiState.value.copy(category = v) }

    fun submit() {
        val state = _uiState.value
        val amount = state.amount.toDoubleOrNull()
        if (amount == null || amount <= 0) {
            _uiState.value = state.copy(error = "Enter a valid amount")
            return
        }
        if (state.merchant.isBlank()) {
            _uiState.value = state.copy(error = "Enter merchant name")
            return
        }
        viewModelScope.launch {
            val tx = Transaction(
                amount = amount,
                type = state.type,
                category = state.category,
                merchant = state.merchant,
                timestamp = LocalDateTime.now(),
                source = TransactionSource.MANUAL,
                note = state.note.ifBlank { null }
            )
            repository.insertTransaction(tx)
            _uiState.value = ManualEntryUiState(isSuccess = true)
        }
    }
}
