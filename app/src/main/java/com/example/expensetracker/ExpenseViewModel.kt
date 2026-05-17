package com.example.expensetracker

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class ExpenseViewModel(application: Application) : AndroidViewModel(application) {
    private val dao = AppDatabase.getInstance(application).expenseDao()

    val expenses = dao.observeAll()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    val byCategory = dao.observeByCategory()
        .stateIn(viewModelScope, SharingStarted.Eagerly, emptyList())

    fun addExpense(amount: Double, category: String, note: String) {
        viewModelScope.launch {
            dao.insert(ExpenseEntity(amount = amount, category = category, note = note))
        }
    }

    fun deleteExpense(expense: ExpenseEntity) {
        viewModelScope.launch { dao.delete(expense) }
    }

    fun clearAll() {
        viewModelScope.launch { dao.clear() }
    }
}