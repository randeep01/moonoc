package com.example.moonoclone.ui.stats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.moonoclone.data.dao.TransactionDao
import com.example.moonoclone.data.model.CategoryStat
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class StatsViewModel @Inject constructor(
    private val transactionDao: TransactionDao
) : ViewModel() {

    // Calculate stats for Expenses only for now
    val expenseStats: StateFlow<List<CategoryStat>> = transactionDao.getTransactionsWithCategory()
        .map { transactions ->
            val expenses = transactions.filter { it.transaction.type == "EXPENSE" }
            val totalExpense = expenses.sumOf { it.transaction.amount }
            
            val grouped = expenses.groupBy { it.category }
            
            grouped.map { (category, txs) ->
                val sum = txs.sumOf { it.transaction.amount }
                CategoryStat(
                    category = category,
                    totalAmount = sum,
                    percentage = if (totalExpense > 0) (sum / totalExpense).toFloat() else 0f
                )
            }.sortedByDescending { it.totalAmount }
        }
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
}
