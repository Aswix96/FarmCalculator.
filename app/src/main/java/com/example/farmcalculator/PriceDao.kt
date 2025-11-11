package com.example.farmcalculator

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface PriceDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(list: List<PriceEntity>)

    @Query("SELECT * FROM prices")
    suspend fun getAll(): List<PriceEntity>

    @Query("SELECT * FROM prices WHERE cropName = :name LIMIT 1")
    suspend fun getByName(name: String): PriceEntity?
}
