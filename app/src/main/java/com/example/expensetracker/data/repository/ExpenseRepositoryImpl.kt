package com.example.expensetracker.data.repository



import com.example.expensetracker.data.local.ExpenseDao
import com.example.expensetracker.data.local.toDomain
import com.example.expensetracker.data.local.toEntity
import com.example.expensetracker.domain.model.Expense
import com.example.expensetracker.domain.repository.ExpenseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject


class ExpenseRepositoryImpl @Inject constructor(
    private val dao: ExpenseDao
) : ExpenseRepository {

    override fun getExpenses(): Flow<List<Expense>> =
        dao.getAll().map { list -> list.map { it.toDomain() } }

    override fun getTotalSpending(): Flow<Double> = dao.getTotal()

    override suspend fun getExpenseById(id: Long): Expense? = dao.getById(id)?.toDomain()

    override suspend fun addExpense(expense: Expense) = dao.insert(expense.toEntity())

    override suspend fun updateExpense(expense: Expense) = dao.update(expense.toEntity())

    override suspend fun deleteExpense(expense: Expense) = dao.delete(expense.toEntity())
}
