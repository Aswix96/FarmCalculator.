package com.example.farmcalculator

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [PriceEntity::class, FarmEntity::class, FieldEntity::class],
    version = 3,
    exportSchema = false
)
@TypeConverters(SuitabilityConverter::class)
abstract class AppDatabase : RoomDatabase() {

    abstract fun priceDao(): PriceDao
    abstract fun farmDao(): FarmDao
    abstract fun fieldDao(): FieldDao

    companion object {
        @Volatile private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "farm_data.db"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
