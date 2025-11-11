package com.example.farmcalculator

import androidx.room.*

@Dao
interface FarmDao {

    @Query("SELECT * FROM farms")
    suspend fun getAll(): List<FarmEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(farm: FarmEntity): Long

    @Update
    suspend fun update(farm: FarmEntity)

    @Delete
    suspend fun delete(farm: FarmEntity)
}
