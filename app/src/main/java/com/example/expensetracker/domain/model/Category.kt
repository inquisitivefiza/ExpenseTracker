package com.example.expensetracker.domain.model



enum class Category(val label: String, val emoji: String) {
    FOOD("Food", "🍔"),
    TRAVEL("Travel", "✈️"),
    SHOPPING("Shopping", "🛍️"),
    BILLS("Bills", "🧾"),
    OTHER("Other", "📦")
}
