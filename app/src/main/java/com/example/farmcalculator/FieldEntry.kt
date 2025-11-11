package com.example.farmcalculator

data class FieldEntry(
    val name: String,
    val hectares: Double,
    val suitability: MutableMap<String, Double> = mutableMapOf()
)
