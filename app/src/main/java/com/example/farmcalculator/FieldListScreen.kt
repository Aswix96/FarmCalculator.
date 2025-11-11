@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.farmcalculator

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun FieldListScreen(
    farmName: String,
    fields: List<FieldEntry>,
    onBack: () -> Unit,
    onAdd: (String, Double, MutableMap<String, Double>) -> Unit,
    onDelete: (FieldEntry) -> Unit,
    onEditField: (FieldEntry, String, Double) -> Unit,
    onOpenField: (FieldEntry) -> Unit
) {
    val lang by Translation.currentLang

    var showAddDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf<FieldEntry?>(null) }
    var fieldName by remember { mutableStateOf("") }
    var hectares by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("${Translation.get("fields")}: $farmName") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = Translation.get("back"))
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(fields) { field ->
                    FieldCard(
                        field = field,
                        onOpen = { onOpenField(field) },
                        onEdit = { showEditDialog = field },
                        onDelete = { onDelete(field) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = { showAddDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp)
            ) {
                Text("${Translation.get("add")} ${Translation.get("fields")}")
            }
        }
    }

    // === Диалог добавления поля ===
    if (showAddDialog) {
        val suitabilityMap = remember { mutableStateMapOf<String, Double>() }

        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            confirmButton = {
                TextButton(onClick = {
                    val ha = hectares.toDoubleOrNull()
                    if (fieldName.isNotBlank() && ha != null && ha > 0) {
                        onAdd(fieldName, ha, suitabilityMap.toMutableMap())
                        fieldName = ""
                        hectares = ""
                        showAddDialog = false
                    }
                }) {
                    Text(Translation.get("add"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text(Translation.get("cancel"))
                }
            },
            title = { Text("${Translation.get("add")} ${Translation.get("fields")}") },
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = fieldName,
                        onValueChange = { fieldName = it },
                        label = { Text(Translation.get("field_name")) },
                        singleLine = true
                    )

                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = hectares,
                        onValueChange = { hectares = it },
                        label = { Text(Translation.get("field_area")) },
                        singleLine = true
                    )

                    Spacer(Modifier.height(12.dp))
                    Text(Translation.get("suitability"), style = MaterialTheme.typography.titleSmall)

                    LazyColumn(
                        modifier = Modifier
                            .height(200.dp)
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(cropsList) { crop ->
                            var textValue by remember { mutableStateOf("") }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = TranslationCrops.getName(crop.name),
                                    modifier = Modifier.weight(1f),
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                OutlinedTextField(
                                    value = textValue,
                                    onValueChange = { newText ->
                                        textValue = newText
                                        val num = newText.toDoubleOrNull()
                                        if (newText.isBlank()) {
                                            suitabilityMap.remove(crop.name)
                                        } else if (num != null && num in 0.0..100.0) {
                                            suitabilityMap[crop.name] = num
                                        }
                                    },
                                    label = { Text("%") },
                                    modifier = Modifier
                                        .width(80.dp)
                                        .height(56.dp),
                                    singleLine = true
                                )
                            }
                        }
                    }
                }
            }
        )
    }

    // === Диалог редактирования поля ===
    showEditDialog?.let { field ->
        var editName by remember { mutableStateOf(field.name) }
        var editHectares by remember { mutableStateOf(field.hectares.toString()) }
        var suitabilityMap by remember { mutableStateOf(field.suitability.toMutableMap()) }
        var inputError by remember { mutableStateOf(false) }

        AlertDialog(
            onDismissRequest = { showEditDialog = null },
            confirmButton = {
                TextButton(onClick = {
                    val newHa = editHectares.toDoubleOrNull()
                    if (editName.isNotBlank() && newHa != null && newHa > 0) {
                        onEditField(field, editName, newHa)
                        field.suitability.clear()
                        field.suitability.putAll(suitabilityMap)
                        showEditDialog = null
                    } else {
                        inputError = true
                    }
                }) {
                    Text(Translation.get("save"))
                }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = null }) {
                    Text(Translation.get("cancel"))
                }
            },
            title = { Text(Translation.get("edit_field")) },
            text = {
                Column(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = editName,
                        onValueChange = {
                            editName = it
                            inputError = false
                        },
                        label = { Text(Translation.get("field_name")) },
                        singleLine = true
                    )

                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = editHectares,
                        onValueChange = {
                            editHectares = it
                            inputError = false
                        },
                        isError = inputError,
                        label = { Text(Translation.get("field_area")) },
                        singleLine = true
                    )

                    if (inputError) {
                        Text(
                            text = Translation.get("invalid_number"),
                            color = MaterialTheme.colorScheme.error,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    Spacer(Modifier.height(12.dp))
                    Text(Translation.get("suitability"), style = MaterialTheme.typography.titleSmall)

                    LazyColumn(
                        modifier = Modifier
                            .height(200.dp)
                            .fillMaxWidth()
                            .padding(top = 8.dp),
                        verticalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        items(cropsList) { crop ->
                            var textValue by remember {
                                mutableStateOf(
                                    suitabilityMap[crop.name]?.takeIf { it != 0.0 }?.toString() ?: ""
                                )
                            }

                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween,
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = TranslationCrops.getName(crop.name),
                                    modifier = Modifier.weight(1f),
                                    style = MaterialTheme.typography.bodyMedium
                                )

                                OutlinedTextField(
                                    value = textValue,
                                    onValueChange = { newText ->
                                        textValue = newText
                                        if (newText.isBlank()) {
                                            suitabilityMap.remove(crop.name)
                                        } else {
                                            val num = newText.toDoubleOrNull()
                                            if (num != null && num in 0.0..100.0) {
                                                suitabilityMap[crop.name] = num
                                            }
                                        }
                                    },
                                    label = { Text("%") },
                                    modifier = Modifier
                                        .width(80.dp)
                                        .height(56.dp),
                                    singleLine = true
                                )
                            }
                        }
                    }
                }
            }
        )
    }
}

@Composable
fun FieldCard(
    field: FieldEntry,
    onOpen: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val lang by Translation.currentLang

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier.padding(12.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp)
        ) {
            Text(text = field.name, style = MaterialTheme.typography.titleMedium)
            Text("${Translation.get("field_area")}: ${field.hectares} га", color = MaterialTheme.colorScheme.onSurfaceVariant)

            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                OutlinedButton(onClick = onOpen, modifier = Modifier.weight(1f)) {
                    Text(Translation.get("open"))
                }
                OutlinedButton(onClick = onEdit, modifier = Modifier.weight(1f)) {
                    Text(Translation.get("edit"))
                }
                OutlinedButton(
                    onClick = onDelete,
                    modifier = Modifier.weight(1f),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text(Translation.get("delete"))
                }
            }
        }
    }
}
