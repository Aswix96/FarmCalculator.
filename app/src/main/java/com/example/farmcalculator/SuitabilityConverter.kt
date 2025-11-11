package com.example.farmcalculator

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class SuitabilityConverter {
    private val gson = Gson()

    @TypeConverter
    fun fromMap(map: Map<String, Double>): String = gson.toJson(map)

    @TypeConverter
    fun toMap(json: String): Map<String, Double> {
        val type = object : TypeToken<Map<String, Double>>() {}.type
        return gson.fromJson(json, type)
    }
}
