@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.farmcalculator

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FieldDetailsScreen(
    field: FieldEntry,
    onBack: () -> Unit,
    onCalculate: (Boolean, Boolean, Boolean) -> Unit
) {
    val lang by Translation.currentLang

    var fertilizerEnabled by remember { mutableStateOf(false) }
    var irrigationEnabled by remember { mutableStateOf(false) }
    var cyclesEnabled by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("${Translation.get("field")}: ${field.name}") },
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
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Text("${Translation.get("field_name")}: ${field.name}", style = MaterialTheme.typography.titleMedium)
            Text("${Translation.get("field_area")}: ${field.hectares}")

            Spacer(Modifier.height(10.dp))
            Divider()
            Spacer(Modifier.height(10.dp))

            Text(
                Translation.get("options"),
                style = MaterialTheme.typography.titleMedium
            )

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(Translation.get("fertilizer_bonus"))
                Switch(
                    checked = fertilizerEnabled,
                    onCheckedChange = { fertilizerEnabled = it }
                )
            }

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(Translation.get("irrigation_bonus"))
                Switch(
                    checked = irrigationEnabled,
                    onCheckedChange = { irrigationEnabled = it }
                )
            }

            Row(
                Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(Translation.get("use_cycles"))
                Switch(
                    checked = cyclesEnabled,
                    onCheckedChange = { cyclesEnabled = it }
                )
            }

            Spacer(Modifier.height(20.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    onCalculate(
                        fertilizerEnabled,
                        irrigationEnabled,
                        cyclesEnabled
                    )
                }
            ) {
                Text(Translation.get("calculate_harvest"))
            }
        }
    }
}
