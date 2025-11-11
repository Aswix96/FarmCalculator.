package com.example.farmcalculator

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters

@Entity(tableName = "fields")
@TypeConverters(SuitabilityConverter::class)
data class FieldEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val farmId: Int,  // связь с фермой
    val name: String,
    val hectares: Double,
    val suitability: Map<String, Double>
)
