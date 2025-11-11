@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.farmcalculator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import kotlin.math.roundToInt

// Модель результата
data class CalcItem(
    val crop: CropInfo,
    val realYield: Double,
    val suitability: Double,
    val usedCycles: Int,
    val seedCost: Double?,
    val income: Double?,
    val profit: Double?,
    val profitHour: Double?,
    val totalTime: Double
)

// Перевод "HH:MM:SS" → часы
fun parseTimeToHours(time: String): Double {
    val parts = time.split(":").mapNotNull { it.toIntOrNull() }
    val h = parts.getOrNull(0) ?: 0
    val m = parts.getOrNull(1) ?: 0
    val s = parts.getOrNull(2) ?: 0
    return h + m / 60.0 + s / 3600.0
}

@Composable
fun CalculationScreen(
    field: FieldEntry,
    fertilizer: Boolean,
    irrigation: Boolean,
    countCycles: Boolean,
    seedPriceMap: Map<String, Double>,
    sellPriceMap: Map<String, Double>,
    onBack: () -> Unit
) {
    val lang by Translation.currentLang
    var sortMode by remember { mutableStateOf("profitHour") }

    val calcList = remember(
        field, fertilizer, irrigation, countCycles, seedPriceMap, sellPriceMap
    ) {
        cropsList.map { crop ->

            val suitability = field.suitability[crop.name] ?: 0.0
            val cycles = if (countCycles) crop.cycles else 1

            val maxYield = crop.yieldPerHa * field.hectares * cycles
            var realYield = maxYield * (suitability / 100.0) * 0.64
            if (fertilizer) realYield *= 1.43
            if (irrigation) realYield *= 1.20

            val totalSeedsKg = crop.seedsPerHa * field.hectares
            val seedPrice = seedPriceMap[crop.name]
            val sellPrice = sellPriceMap[crop.name]

            val seedCost = seedPrice?.let { it * totalSeedsKg }
            val income = sellPrice?.let { (realYield / 1000.0) * it }
            val profit = if (income != null && seedCost != null) income - seedCost else null

            val hours = parseTimeToHours(crop.cycleTime) * cycles
            val profitHour = if (profit != null && hours > 0) profit / hours else null

            CalcItem(
                crop = crop,
                realYield = realYield,
                suitability = suitability,
                usedCycles = cycles,
                seedCost = seedCost,
                income = income,
                profit = profit,
                profitHour = profitHour,
                totalTime = hours
            )
        }
    }

    val sorted = when (sortMode) {
        "yield" -> calcList.sortedByDescending { it.realYield }
        "profit" -> calcList.sortedByDescending { it.profit ?: -1.0 }
        "profitHour" -> calcList.sortedByDescending { it.profitHour ?: -1.0 }
        else -> calcList
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("${Translation.get("calculation")} — ${field.name}") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = Translation.get("back"))
                    }
                }
            )
        }
    ) { padding ->

        Column(
            Modifier.padding(padding).padding(12.dp)
        ) {
            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                SortRadio("yield", Translation.get("yield"), sortMode) { sortMode = it }
                SortRadio("profit", Translation.get("profit"), sortMode) { sortMode = it }
                SortRadio("profitHour", Translation.get("profit_hour"), sortMode) { sortMode = it }
            }

            Spacer(Modifier.height(8.dp))

            LazyColumn {
                items(sorted) { item ->

                    Card(
                        Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text(
                                TranslationCrops.getName(item.crop.name),
                                style = MaterialTheme.typography.titleMedium
                            )

                            Spacer(Modifier.height(6.dp))

                            Text("${Translation.get("seed_price")}: " +
                                    (seedPriceMap[item.crop.name]?.let { "%.2f $/kg".format(it) } ?: "-"))

                            Text("${Translation.get("sell_price")}: " +
                                    (sellPriceMap[item.crop.name]?.let { "%.2f $/1000kg".format(it) } ?: "-"))

                            Spacer(Modifier.height(6.dp))

                            Text("${Translation.get("harvest")}: ${item.realYield.roundToInt()} kg")
                            Text("${Translation.get("income")}: ${item.income?.let { "%.1f $".format(it) } ?: "-"}")
                            Text("${Translation.get("seeds_cost")}: ${item.seedCost?.let { "%.1f $".format(it) } ?: "-"}")
                            Text("${Translation.get("profit")}: ${item.profit?.let { "%.1f $".format(it) } ?: "-"}")
                            Text("${Translation.get("profit_hour")}: ${item.profitHour?.let { "%.1f $".format(it) } ?: "-"}")

                            Spacer(Modifier.height(8.dp))

                            Text(
                                "${Translation.get("suitability")}: ${"%.1f".format(item.suitability)}% • " +
                                        "${Translation.get("cycles")}: ${item.usedCycles} • " +
                                        "${Translation.get("time")}: ${"%.2f".format(item.totalTime)} h",
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SortRadio(
    value: String,
    label: String,
    current: String,
    onSelect: (String) -> Unit
) {
    Row(
        verticalAlignment = androidx.compose.ui.Alignment.CenterVertically,
        modifier = Modifier.padding(4.dp)
    ) {
        RadioButton(
            selected = value == current,
            onClick = { onSelect(value) }
        )
        Text(label)
    }
}
