package com.example.moonoclone.di

import android.content.Context
import androidx.room.Room
import com.example.moonoclone.data.AppDatabase
import com.example.moonoclone.data.dao.AccountDao
import com.example.moonoclone.data.dao.CategoryDao
import com.example.moonoclone.data.dao.TransactionDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            "moono_clone_db"
        )
        // .createFromAsset("database/myapp.db") // Pre-populate if needed
        .fallbackToDestructiveMigration()
        .build()
    }

    @Provides
    fun provideAccountDao(database: AppDatabase): AccountDao {
        return database.accountDao()
    }

    @Provides
    fun provideCategoryDao(database: AppDatabase): CategoryDao {
        return database.categoryDao()
    }

    @Provides
    fun provideTransactionDao(database: AppDatabase): TransactionDao {
        return database.transactionDao()
    }
}
