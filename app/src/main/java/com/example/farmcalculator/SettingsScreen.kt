@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.farmcalculator

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

@Composable
fun SettingsScreen(
    onBack: () -> Unit,
    onPricesUpdated: (Map<String, Double>, Map<String, Double>) -> Unit
) {
    val ctx = LocalContext.current
    val scope = rememberCoroutineScope()
    val dao = AppDatabase.getInstance(ctx).priceDao()

    val lang by Translation.currentLang
    var loading by remember { mutableStateOf(false) }
    var msg by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(Translation.get("settings")) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = Translation.get("back"))
                    }
                }
            )
        }
    ) { padding ->

        Column(
            Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {

            Button(
                onClick = {
                    loading = true
                    msg = null

                    scope.launch {
                        try {
                            val (seedMap, sellMap) = PriceParser.loadPrices()

                            val entities = seedMap.keys.map { name ->
                                PriceEntity(
                                    cropName = name,
                                    seedPrice = seedMap[name],
                                    sellPrice = sellMap[name]
                                )
                            }

                            dao.insertAll(entities)
                            onPricesUpdated(seedMap, sellMap)
                            msg = Translation.get("updated")

                        } catch (e: Exception) {
                            msg = Translation.get("error")
                        } finally {
                            loading = false
                        }
                    }
                }
            ) {
                Text(Translation.get("update_prices"))
            }

            if (loading) {
                Text(
                    Translation.get("loading_prices"),
                    color = MaterialTheme.colorScheme.primary
                )
            }

            msg?.let { Text(it) }
        }
    }
}
