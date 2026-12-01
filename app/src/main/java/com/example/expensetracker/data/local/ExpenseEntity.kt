package com.example.expensetracker.data.local



import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.expensetracker.domain.model.Category
import com.example.expensetracker.domain.model.Expense

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val title: String,
    val amount: Double,
    val category: String,
    val date: Long,
    val note: String
)

fun ExpenseEntity.toDomain() = Expense(
    id = id,
    title = title,
    amount = amount,
    category = runCatching { Category.valueOf(category) }.getOrDefault(Category.OTHER),
    date = date,
    note = note
)

fun Expense.toEntity() = ExpenseEntity(
    id = id,
    title = title.trim(),
    amount = amount,
    category = category.name,
    date = date,
    note = note.trim()
)