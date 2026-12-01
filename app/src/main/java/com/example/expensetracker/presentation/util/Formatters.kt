package com.example.expensetracker.presentation.util



import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

fun Long.toDateString(): String =
    SimpleDateFormat("dd MMM yyyy", Locale.getDefault()).format(Date(this))

fun Double.toCurrency(): String = "₹" + String.format(Locale.getDefault(), "%,.2f", this)