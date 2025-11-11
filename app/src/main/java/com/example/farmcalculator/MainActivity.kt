package com.example.farmcalculator

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.farmcalculator.ui.theme.FarmCalculatorTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val lang = LanguageManager.loadLanguage(this)
        Translation.setLanguage(lang)

        setContent {
            FarmCalculatorTheme {
                val ctx = this
                val db = remember { AppDatabase.getInstance(ctx) }
                val farmDao = db.farmDao()
                val fieldDao = db.fieldDao()
                val priceDao = db.priceDao()

                val scope = rememberCoroutineScope()
                val navController = rememberNavController()

                // ===== Глобальные состояния =====
                val farms = remember { mutableStateListOf<FarmEntry>() }
                val fields = remember { mutableStateListOf<FieldEntry>() }
                var selectedFarm by remember { mutableStateOf<FarmEntry?>(null) }
                var selectedField by remember { mutableStateOf<FieldEntry?>(null) }

                var calcFert by remember { mutableStateOf(false) }
                var calcIrr by remember { mutableStateOf(false) }
                var calcCycles by remember { mutableStateOf(false) }

                var seedPrices by remember { mutableStateOf<Map<String, Double>>(emptyMap()) }
                var sellPrices by remember { mutableStateOf<Map<String, Double>>(emptyMap()) }

                // ===== Загрузка ферм и цен =====
                LaunchedEffect(Unit) {
                    val savedFarms = farmDao.getAll()
                    farms.clear()
                    farms.addAll(savedFarms.map { FarmEntry(it.name) })

                    val savedPrices = priceDao.getAll()
                    if (savedPrices.isNotEmpty()) {
                        seedPrices = savedPrices.associate { it.cropName to (it.seedPrice ?: 0.0) }
                        sellPrices = savedPrices.associate { it.cropName to (it.sellPrice ?: 0.0) }
                    }
                }

                // ===== Навигация между экранами =====
                NavHost(
                    navController = navController,
                    startDestination = "farms"
                ) {

                    // ---------- СПИСОК ФЕРМ ----------
                    composable("farms") {
                        FarmListScreen(
                            farms = farms,
                            onAddFarm = { name ->
                                val newFarm = FarmEntity(name = name)
                                scope.launch(Dispatchers.IO) {
                                    farmDao.insert(newFarm)
                                    withContext(Dispatchers.Main) {
                                        farms.add(FarmEntry(name))
                                    }
                                }
                            },
                            onDeleteFarm = { farm ->
                                scope.launch(Dispatchers.IO) {
                                    val all = farmDao.getAll()
                                    all.find { it.name == farm.name }?.let { farmDao.delete(it) }
                                    withContext(Dispatchers.Main) { farms.remove(farm) }
                                }
                            },
                            onOpenFarm = { farm ->
                                selectedFarm = farm
                                navController.navigate("fields")

                                scope.launch(Dispatchers.IO) {
                                    val allFarms = farmDao.getAll()
                                    val farmEntity = allFarms.find { it.name == farm.name }

                                    if (farmEntity != null) {
                                        val fieldEntities = fieldDao.getByFarm(farmEntity.id)
                                        val loadedFields = fieldEntities.map {
                                            FieldEntry(it.name, it.hectares, it.suitability.toMutableMap())
                                        }
                                        withContext(Dispatchers.Main) {
                                            fields.clear()
                                            fields.addAll(loadedFields)
                                        }
                                    }
                                }
                            },
                            onEditFarm = { farm, newName ->
                                scope.launch(Dispatchers.IO) {
                                    val all = farmDao.getAll()
                                    all.find { it.name == farm.name }?.let {
                                        farmDao.update(it.copy(name = newName))
                                    }
                                    withContext(Dispatchers.Main) {
                                        val index = farms.indexOf(farm)
                                        if (index >= 0) farms[index] = farm.copy(name = newName)
                                    }
                                }
                            },
                            onOpenSettings = { navController.navigate("settings") }
                        )
                    }

                    // ---------- СПИСОК ПОЛЕЙ ----------
                    composable("fields") {
                        FieldListScreen(
                            farmName = selectedFarm?.name ?: "",
                            fields = fields,
                            onBack = { navController.navigateUp() },
                            onAdd = { name, ha, suitability ->
                                val farmName = selectedFarm?.name ?: return@FieldListScreen
                                scope.launch(Dispatchers.IO) {
                                    val farmEntity = farmDao.getAll().find { it.name == farmName }
                                    val newField = FieldEntity(
                                        farmId = farmEntity?.id ?: 0,
                                        name = name,
                                        hectares = ha,
                                        suitability = suitability
                                    )
                                    fieldDao.insert(newField)
                                    withContext(Dispatchers.Main) {
                                        fields.add(FieldEntry(name, ha, suitability))
                                    }
                                }
                            },
                            onDelete = { field ->
                                val farmName = selectedFarm?.name ?: return@FieldListScreen
                                scope.launch(Dispatchers.IO) {
                                    val farmEntity = farmDao.getAll().find { it.name == farmName }
                                    val allFields = fieldDao.getByFarm(farmEntity?.id ?: 0)
                                    allFields.find { it.name == field.name }?.let { fieldDao.delete(it) }
                                    withContext(Dispatchers.Main) { fields.remove(field) }
                                }
                            },
                            onEditField = { field, newName, newHa ->
                                val farmName = selectedFarm?.name ?: return@FieldListScreen
                                scope.launch(Dispatchers.IO) {
                                    val farmEntity = farmDao.getAll().find { it.name == farmName }
                                    val allFields = fieldDao.getByFarm(farmEntity?.id ?: 0)
                                    allFields.find { it.name == field.name }?.let {
                                        fieldDao.update(
                                            it.copy(
                                                name = newName,
                                                hectares = newHa,
                                                suitability = field.suitability
                                            )
                                        )
                                    }
                                    withContext(Dispatchers.Main) {
                                        val index = fields.indexOf(field)
                                        if (index >= 0)
                                            fields[index] = field.copy(name = newName, hectares = newHa)
                                    }
                                }
                            },
                            onOpenField = { field ->
                                selectedField = field
                                navController.navigate("fieldDetails")
                            }
                        )
                    }

                    // ---------- ДЕТАЛИ ПОЛЯ ----------
                    composable("fieldDetails") {
                        FieldDetailsScreen(
                            field = selectedField!!,
                            onBack = { navController.navigateUp() },
                            onCalculate = { fert, irrig, cyc ->
                                calcFert = fert
                                calcIrr = irrig
                                calcCycles = cyc
                                navController.navigate("results")
                            }
                        )
                    }

                    // ---------- РЕЗУЛЬТАТЫ ----------
                    composable("results") {
                        CalculationScreen(
                            field = selectedField!!,
                            fertilizer = calcFert,
                            irrigation = calcIrr,
                            countCycles = calcCycles,
                            seedPriceMap = seedPrices,
                            sellPriceMap = sellPrices,
                            onBack = { navController.navigateUp() }
                        )
                    }

                    // ---------- НАСТРОЙКИ ----------
                    composable("settings") {
                        SettingsScreen(
                            onBack = { navController.navigateUp() },
                            onPricesUpdated = { seedMap, sellMap ->
                                seedPrices = seedMap
                                sellPrices = sellMap

                                scope.launch(Dispatchers.IO) {
                                    val entities = seedMap.map { (name, seed) ->
                                        PriceEntity(
                                            cropName = name,
                                            seedPrice = seed,
                                            sellPrice = sellMap[name]
                                        )
                                    }
                                    priceDao.insertAll(entities)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}
