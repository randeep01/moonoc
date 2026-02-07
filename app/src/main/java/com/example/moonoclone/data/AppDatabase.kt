package com.example.moonoclone.data

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverter
import androidx.room.TypeConverters
import com.example.moonoclone.data.dao.AccountDao
import com.example.moonoclone.data.dao.CategoryDao
import com.example.moonoclone.data.dao.TransactionDao
import com.example.moonoclone.data.model.Account
import com.example.moonoclone.data.model.Category
import com.example.moonoclone.data.model.Transaction
import java.util.Date

@Database(entities = [Account::class, Category::class, Transaction::class], version = 1, exportSchema = false)
@TypeConverters(Converters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun accountDao(): AccountDao
    abstract fun categoryDao(): CategoryDao
    abstract fun transactionDao(): TransactionDao
}

class Converters {
    @TypeConverter
    fun fromTimestamp(value: Long?): Date? {
        return value?.let { Date(it) }
    }

    @TypeConverter
    fun dateToTimestamp(date: Date?): Long? {
        return date?.time
    }
}
