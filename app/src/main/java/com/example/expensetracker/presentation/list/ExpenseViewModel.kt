package com.example.expensetracker.presentation.list



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetracker.domain.model.Expense
import com.example.expensetracker.domain.usecase.DeleteExpenseUseCase
import com.example.expensetracker.domain.usecase.GetExpensesUseCase
import com.example.expensetracker.domain.usecase.GetTotalSpendingUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class ExpenseListUiState(
    val expenses: List<Expense> = emptyList(),
    val total: Double = 0.0,
    val isLoading: Boolean = true
)

@HiltViewModel
class ExpenseListViewModel @Inject constructor(
    getExpenses: GetExpensesUseCase,
    getTotal: GetTotalSpendingUseCase,
    private val deleteExpense: DeleteExpenseUseCase
) : ViewModel() {

    val state: StateFlow<ExpenseListUiState> =
        combine(getExpenses(), getTotal()) { list, total ->
            ExpenseListUiState(expenses = list, total = total, isLoading = false)
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), ExpenseListUiState())

    fun delete(expense: Expense) {
        viewModelScope.launch { deleteExpense(expense) }
    }
}
