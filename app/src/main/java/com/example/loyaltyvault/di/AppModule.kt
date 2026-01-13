package com.example.loyaltyvault.di

import android.content.Context
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.loyaltyvault.data.Category
import com.example.loyaltyvault.data.LoyaltyDao
import com.example.loyaltyvault.data.LoyaltyDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): LoyaltyDatabase {
        return Room.databaseBuilder(
            context,
            LoyaltyDatabase::class.java,
            "loyalty_vault_db"
        )
        .addCallback(object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)
                // Pre-populate default categories
                CoroutineScope(Dispatchers.IO).launch {
                    val dao = provideDatabase(context).loyaltyDao()
                    dao.insertCategory(Category(name = "Retail", iconName = "shopping_cart", colorHex = "#4CAF50"))
                    dao.insertCategory(Category(name = "Food & Drink", iconName = "restaurant", colorHex = "#FF9800"))
                    dao.insertCategory(Category(name = "Travel", iconName = "flight", colorHex = "#2196F3"))
                    dao.insertCategory(Category(name = "Health", iconName = "local_hospital", colorHex = "#F44336"))
                }
            }
        })
        .build()
    }

    @Provides
    fun provideLoyaltyDao(database: LoyaltyDatabase): LoyaltyDao {
        return database.loyaltyDao()
    }
}
