package com.example.moonoclone.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.Date

@Entity(tableName = "accounts")
data class Account(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val balance: Double = 0.0,
    val color: Int // Store color as Int
)

@Entity(tableName = "categories")
data class Category(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val icon: String, // Resource name or emoji
    val color: Int,
    val type: String // "INCOME" or "EXPENSE"
)

@Entity(tableName = "transactions")
data class Transaction(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val amount: Double,
    val note: String?,
    val date: Date,
    val accountId: Long,
    val categoryId: Long,
    val type: String // "INCOME" or "EXPENSE" - denormalized for easier querying
)
