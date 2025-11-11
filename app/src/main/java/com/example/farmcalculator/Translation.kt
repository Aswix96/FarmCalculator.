package com.example.farmcalculator
import androidx.compose.runtime.mutableStateOf

object Translation {

    private val translations = mapOf(
        "en" to mapOf(
            "settings" to "Settings",
            "update_prices" to "Update Prices",
            "loading_prices" to "Loading prices…",
            "updated" to "Prices updated successfully ✅",
            "farms" to "Farms",
            "fields" to "Fields",
            "profit" to "Profit",
            "yield" to "Yield",
            "profit_hour" to "Profit/h",
            "add" to "Add",
            "delete" to "Delete",
            "back" to "Back",
            "language" to "Language",
            "input_name" to "Enter farm name",
            "edit" to "Edit farm",
            "save" to "Save",
            "cancel" to "Cancel",
            "field_name" to "Field name",
            "field_area" to "Field area (ha)",
            "suitability" to "Suitability (%)",
            "edit_field" to "Edit field",
            "open" to "Open",
            "invalid_number" to "Please enter a valid number greater than 0",
            "field" to "Field",
            "options" to "Settings",
            "fertilizer_bonus" to "Fertilizer (+43%)",
            "irrigation_bonus" to "Irrigation (+20%)",
            "use_cycles" to "Take cycles into account",
            "calculate_harvest" to "Calculate the harvest",
            "calculation" to "Calculation",
            "seed_price" to "Seed price",
            "sell_price" to "Selling price",
            "harvest" to "Harvest",
            "income" to "Income",
            "seeds_cost" to "Seeds cost",
            "cycles" to "Cycles",
            "time" to "Time",
            "error" to "Error while updating prices"
        ),
        "ru" to mapOf(
            "settings" to "Настройки",
            "update_prices" to "Обновить цены",
            "loading_prices" to "Загрузка цен…",
            "updated" to "Цены успешно обновлены ✅",
            "farms" to "Фермы",
            "fields" to "Поля",
            "profit" to "Прибыль",
            "yield" to "Урожай",
            "profit_hour" to "Прибыль/ч",
            "add" to "Добавить",
            "delete" to "Удалить",
            "back" to "Назад",
            "language" to "Язык",
            "input_name" to "Введите название фермы",
            "edit" to "Редактировать",
            "save" to "Сохранить",
            "cancel" to "Отмена",
            "field_name" to "Название поля",
            "field_area" to "Площадь поля (га)",
            "suitability" to "Пригодность (%)",
            "edit_field" to "Редактировать поле",
            "open" to "Открыть",
            "invalid_number" to "Введите число больше 0",
            "field" to "Поле",
            "options" to "Параметры",
            "fertilizer_bonus" to "Удобрения (+43%)",
            "irrigation_bonus" to "Орошение (+20%)",
            "use_cycles" to "Учитывать циклы",
            "calculate_harvest" to "Рассчитать урожай",
            "calculation" to "Расчёт",
            "seed_price" to "Цена семян",
            "sell_price" to "Цена продажи",
            "harvest" to "Урожай",
            "income" to "Доход",
            "seeds_cost" to "Стоимость семян",
            "cycles" to "Циклы",
            "time" to "Время",
            "error" to "Ошибка при обновлении цен"
        )
    )

    // Текущее состояние языка
    var currentLang = mutableStateOf("en")
        private set

    fun setLanguage(lang: String) {
        if (translations.containsKey(lang)) {
            currentLang.value = lang
            TranslationCrops.setLanguage(lang)
        }
    }


    fun get(key: String): String {
        val langMap = translations[currentLang.value]
        return langMap?.get(key)
            ?: translations["en"]?.get(key)
            ?: key
    }

    fun availableLanguages(): List<String> = translations.keys.toList()
}
