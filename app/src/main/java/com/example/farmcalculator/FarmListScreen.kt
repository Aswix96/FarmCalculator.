@file:OptIn(ExperimentalMaterial3Api::class)

package com.example.farmcalculator

import kotlin.math.absoluteValue
import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// Для LanguageSelector
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.wrapContentSize


@Composable
fun FarmListScreen(
    farms: List<FarmEntry>,
    onAddFarm: (String) -> Unit,
    onDeleteFarm: (FarmEntry) -> Unit,
    onOpenFarm: (FarmEntry) -> Unit,
    onEditFarm: (FarmEntry, String) -> Unit,
    onOpenSettings: () -> Unit
) {
    val ctx = LocalContext.current

    // 🔥 следим за состоянием языка
    val lang by Translation.currentLang

    var showAddDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf<FarmEntry?>(null) }
    var newFarmName by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(Translation.get("farms"), fontWeight = FontWeight.Bold) },
                actions = {
                    // 🌐 Кнопка смены языка
                        LanguageSelector()
                        IconButton(onClick = onOpenSettings) {
                            Icon(Icons.Default.Settings, contentDescription = Translation.get("settings"))
                        }
                }
            )
        }
    )
    { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(farms) { farm ->
                    FarmCard(
                        farm = farm,
                        onOpen = { onOpenFarm(farm) },
                        onEdit = { showEditDialog = farm },
                        onDelete = { onDeleteFarm(farm) }
                    )
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedButton(
                onClick = { showAddDialog = true },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                shape = RoundedCornerShape(16.dp)
            ) {
                Text(
                    "${Translation.get("add")} ${Translation.get("farms")}",
                    fontSize = 18.sp
                )
            }
        }
    }

    // === Диалог добавления фермы ===
    if (showAddDialog) {
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            confirmButton = {
                TextButton(onClick = {
                    if (newFarmName.isNotBlank()) {
                        onAddFarm(newFarmName)
                        newFarmName = ""
                        showAddDialog = false
                    }
                }) { Text(Translation.get("add")) }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) {
                    Text(Translation.get("cancel"))
                }
            },
            title = { Text("${Translation.get("add")} ${Translation.get("farms")}") },
            text = {
                OutlinedTextField(
                    value = newFarmName,
                    onValueChange = { newFarmName = it },
                    label = { Text(Translation.get("input_name")) },
                    singleLine = true
                )
            }
        )
    }

    // === Диалог редактирования фермы ===
    showEditDialog?.let { farm ->
        var editedName by remember { mutableStateOf(farm.name) }

        AlertDialog(
            onDismissRequest = { showEditDialog = null },
            confirmButton = {
                TextButton(onClick = {
                    if (editedName.isNotBlank()) {
                        onEditFarm(farm, editedName)
                        showEditDialog = null
                    }
                }) { Text(Translation.get("save")) }
            },
            dismissButton = {
                TextButton(onClick = { showEditDialog = null }) {
                    Text(Translation.get("cancel"))
                }
            },
            title = { Text(Translation.get("edit")) },
            text = {
                OutlinedTextField(
                    value = editedName,
                    onValueChange = { editedName = it },
                    label = { Text(Translation.get("input_name")) },
                    singleLine = true
                )
            }
        )
    }
}

@Composable
fun FarmCard(
    farm: FarmEntry,
    onOpen: () -> Unit,
    onEdit: () -> Unit,
    onDelete: () -> Unit
) {
    val imageList = listOf(
        R.drawable.farm_1,
        R.drawable.farm_2,
        R.drawable.farm_3,
        R.drawable.farm_4,
        R.drawable.farm_5,
        R.drawable.farm_6
    )

    val imageRes = remember(farm.name) {
        val index = (farm.name.hashCode().absoluteValue % imageList.size)
        imageList[index]
    }

    Card(
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(6.dp),
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onOpen)
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically,
            modifier = Modifier.padding(12.dp)
        ) {
            Image(
                painter = painterResource(id = imageRes),
                contentDescription = null,
                modifier = Modifier
                    .size(70.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )

            Spacer(modifier = Modifier.width(16.dp))

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    farm.name,
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold
                )
            }

            Column(
                horizontalAlignment = Alignment.End,
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                OutlinedButton(onClick = onEdit, contentPadding = PaddingValues(6.dp)) {
                    Text(Translation.get("edit"), fontSize = 14.sp)
                }
                OutlinedButton(
                    onClick = onDelete,
                    contentPadding = PaddingValues(6.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text(Translation.get("delete"), fontSize = 14.sp)
                }
            }
        }
    }
}
@Composable
fun LanguageSelector() {
    val ctx = LocalContext.current
    var expanded by remember { mutableStateOf(false) }
    val currentLang by Translation.currentLang

    val availableLangs = Translation.availableLanguages()

    Box(
        modifier = Modifier.wrapContentSize(Alignment.TopEnd)
    ) {
        OutlinedButton(
            onClick = { expanded = true },
            contentPadding = PaddingValues(horizontal = 12.dp, vertical = 6.dp)
        ) {
            Text(
                text = currentLang.uppercase(),
                style = MaterialTheme.typography.bodyLarge
            )
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            availableLangs.forEach { lang ->
                DropdownMenuItem(
                    text = { Text(lang.uppercase()) },
                    onClick = {
                        expanded = false
                        Translation.setLanguage(lang)
                        LanguageManager.saveLanguage(ctx, lang)
                    }
                )
            }
        }
    }
}
