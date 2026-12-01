package com.example.expensetracker.presentation.addedit



import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.expensetracker.domain.model.Category
import com.example.expensetracker.domain.model.Expense
import com.example.expensetracker.domain.usecase.AddExpenseUseCase
import com.example.expensetracker.domain.usecase.GetExpenseByIdUseCase
import com.example.expensetracker.domain.usecase.UpdateExpenseUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class AddEditUiState(
    val title: String = "",
    val amount: String = "",
    val category: Category = Category.FOOD,
    val date: Long = System.currentTimeMillis(),
    val note: String = "",
    val error: String? = null,
    val isEditing: Boolean = false,
    val saved: Boolean = false
)

@HiltViewModel
class AddEditExpenseViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getExpenseById: GetExpenseByIdUseCase,
    private val addExpense: AddExpenseUseCase,
    private val updateExpense: UpdateExpenseUseCase
) : ViewModel() {

    private val expenseId: Long = savedStateHandle.get<Long>("expenseId") ?: -1L

    private val _state = MutableStateFlow(AddEditUiState(isEditing = expenseId != -1L))
    val state: StateFlow<AddEditUiState> = _state.asStateFlow()

    init {
        if (expenseId != -1L) {
            viewModelScope.launch {
                getExpenseById(expenseId)?.let { e ->
                    _state.update {
                        it.copy(
                            title = e.title,
                            amount = e.amount.toString(),
                            category = e.category,
                            date = e.date,
                            note = e.note
                        )
                    }
                }
            }
        }
    }

    fun onTitleChange(v: String) = _state.update { it.copy(title = v, error = null) }
    fun onAmountChange(v: String) {
        if (v.isEmpty() || v.matches(Regex("""\d*\.?\d{0,2}"""))) {
            _state.update { it.copy(amount = v, error = null) }
        }
    }
    fun onCategoryChange(c: Category) = _state.update { it.copy(category = c) }
    fun onDateChange(d: Long) = _state.update { it.copy(date = d) }
    fun onNoteChange(v: String) = _state.update { it.copy(note = v) }

    fun save() {
        val s = _state.value
        val amount = s.amount.toDoubleOrNull()
        if (s.title.isBlank()) { _state.update { it.copy(error = "Title cannot be empty") }; return }
        if (amount == null || amount <= 0) { _state.update { it.copy(error = "Enter a valid amount") }; return }

        val expense = Expense(
            id = if (s.isEditing) expenseId else 0,
            title = s.title,
            amount = amount,
            category = s.category,
            date = s.date,
            note = s.note
        )
        viewModelScope.launch {
            try {
                if (s.isEditing) updateExpense(expense) else addExpense(expense)
                _state.update { it.copy(saved = true) }
            } catch (e: IllegalArgumentException) {
                _state.update { it.copy(error = e.message) }
            }
        }
    }
}
