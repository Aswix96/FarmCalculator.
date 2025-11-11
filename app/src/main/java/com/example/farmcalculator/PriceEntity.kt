package com.example.farmcalculator

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "prices")
data class PriceEntity(
    @PrimaryKey val cropName: String,    // Ключ – имя культуры
    val seedPrice: Double?,               // Seed$
    val sellPrice: Double?                // Sell/1k
)
