package com.example.expensetracker.domain.usecase



import com.example.expensetracker.domain.model.Expense
import com.example.expensetracker.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetExpensesUseCase @Inject constructor(private val repo: ExpenseRepository) {
    operator fun invoke(): Flow<List<Expense>> = repo.getExpenses()
}

class GetTotalSpendingUseCase @Inject constructor(private val repo: ExpenseRepository) {
    operator fun invoke(): Flow<Double> = repo.getTotalSpending()
}

class GetExpenseByIdUseCase @Inject constructor(private val repo: ExpenseRepository) {
    suspend operator fun invoke(id: Long): Expense? = repo.getExpenseById(id)
}

class AddExpenseUseCase @Inject constructor(private val repo: ExpenseRepository) {
    suspend operator fun invoke(expense: Expense) {
        require(expense.title.isNotBlank()) { "Title cannot be empty" }
        require(expense.amount > 0) { "Amount must be greater than zero" }
        repo.addExpense(expense)
    }
}

class UpdateExpenseUseCase @Inject constructor(private val repo: ExpenseRepository) {
    suspend operator fun invoke(expense: Expense) {
        require(expense.title.isNotBlank()) { "Title cannot be empty" }
        require(expense.amount > 0) { "Amount must be greater than zero" }
        repo.updateExpense(expense)
    }
}

class DeleteExpenseUseCase @Inject constructor(private val repo: ExpenseRepository) {
    suspend operator fun invoke(expense: Expense) = repo.deleteExpense(expense)
}