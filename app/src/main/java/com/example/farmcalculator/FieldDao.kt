package com.example.farmcalculator

import androidx.room.*

@Dao
interface FieldDao {

    @Query("SELECT * FROM fields WHERE farmId = :farmId")
    suspend fun getByFarm(farmId: Int): List<FieldEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(field: FieldEntity): Long

    @Update
    suspend fun update(field: FieldEntity)

    @Delete
    suspend fun delete(field: FieldEntity)
}
