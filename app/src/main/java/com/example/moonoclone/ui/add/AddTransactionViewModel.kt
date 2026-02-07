package com.example.moonoclone.ui.add

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moonoclone.data.dao.AccountDao
import com.example.moonoclone.data.dao.CategoryDao
import com.example.moonoclone.data.dao.TransactionDao
import com.example.moonoclone.data.model.Account
import com.example.moonoclone.data.model.Category
import com.example.moonoclone.data.model.Transaction
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.util.Date
import javax.inject.Inject

@HiltViewModel
class AddTransactionViewModel @Inject constructor(
    private val transactionDao: TransactionDao,
    private val categoryDao: CategoryDao,
    private val accountDao: AccountDao
) : ViewModel() {

    private val _transactionType = MutableStateFlow("EXPENSE") // EXPENSE or INCOME
    val transactionType = _transactionType.asStateFlow()

    val categories = _transactionType.combine(categoryDao.getAllCategories()) { type, allCategories ->
        allCategories.filter { it.type == type }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val accounts = accountDao.getAllAccounts()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    init {
        seedDataIfNeeded()
    }

    fun setTransactionType(type: String) {
        _transactionType.value = type
    }
    
    fun saveTransaction(amount: Double, note: String, categoryId: Long, accountId: Long, date: Date) {
        viewModelScope.launch {
            transactionDao.insertTransaction(
                Transaction(
                    amount = amount,
                    note = note,
                    date = date,
                    categoryId = categoryId,
                    accountId = accountId,
                    type = _transactionType.value
                )
            )
        }
    }

    private fun seedDataIfNeeded() {
        viewModelScope.launch {
            if (categoryDao.getAllCategories().first().isEmpty()) {
                val defaultCategories = listOf(
                    Category(name = "Food", icon = "🍔", color = 0xFFFFCC80.toInt(), type = "EXPENSE"),
                    Category(name = "Transport", icon = "🚌", color = 0xFF90CAF9.toInt(), type = "EXPENSE"),
                    Category(name = "Shopping", icon = "🛍️", color = 0xFFF48FB1.toInt(), type = "EXPENSE"),
                    Category(name = "Salary", icon = "💰", color = 0xFFA5D6A7.toInt(), type = "INCOME")
                )
                defaultCategories.forEach { categoryDao.insertCategory(it) }
            }
            
            if (accountDao.getAllAccounts().first().isEmpty()) {
                accountDao.insertAccount(Account(name = "Cash", color = 0xFFBDBDBD.toInt()))
                accountDao.insertAccount(Account(name = "Bank", color = 0xFF9FA8DA.toInt()))
            }
        }
    }
}
