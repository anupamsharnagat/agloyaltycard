package com.example.loyaltyvault.data

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Card::class, Category::class], version = 1, exportSchema = false)
abstract class LoyaltyDatabase : RoomDatabase() {
    abstract fun loyaltyDao(): LoyaltyDao
}
