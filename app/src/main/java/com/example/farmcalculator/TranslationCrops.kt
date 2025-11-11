package com.example.farmcalculator

import androidx.compose.runtime.mutableStateOf

object TranslationCrops {

    // Активный язык (синхронизируется с Translation.kt)
    var currentLang = mutableStateOf("en")
        private set

    fun setLanguage(lang: String) {
        currentLang.value = lang
    }

    private val cropsEn = mapOf(
        "Soybean" to "Soybean",
        "Sorghum" to "Sorghum",
        "Pea" to "Pea",
        "Onion" to "Onion",
        "Barley" to "Barley",
        "Sunflower" to "Sunflower",
        "Peanut" to "Peanut",
        "Corn" to "Corn",
        "Canola" to "Canola",
        "Beetroot" to "Beetroot",
        "Cabbage" to "Cabbage",
        "Chickpea" to "Chickpea",
        "Rye" to "Rye",
        "Wetland rice" to "Wetland rice",
        "Dryland rice" to "Dryland rice",
        "Wheat" to "Wheat",
        "Carrot" to "Carrot",
        "Flax" to "Flax",
        "Purple yam" to "Purple yam",
        "Cocoyam" to "Cocoyam",
        "Yellow Yam" to "Yellow yam",
        "Cassava" to "Cassava",
        "Tobacco" to "Tobacco",
        "Pearl millet" to "Pearl millet",
        "Oat" to "Oat",
        "Buckwheat" to "Buckwheat",
        "White yam" to "White yam",
        "White potato" to "White potato",
        "Pumpkin" to "Pumpkin",
        "Sweet potato" to "Sweet potato",
        "Pigeonpea" to "Pigeonpea",
        "Cotton" to "Cotton",
        "Cowpea" to "Cowpea",
        "Tomato" to "Tomato",
        "Green bean" to "Green bean",
        "Sugarcane" to "Sugarcane",
        "Banana plantain" to "Banana plantain",
        "Arabica coffee" to "Arabica coffee",
        "Lemon" to "Lemon",
        "Robusta coffee" to "Robusta coffee",
        "Olive" to "Olive",
        "Rubber" to "Rubber",
        "Cacao commun" to "Cacao commun",
        "Tea" to "Tea",
        "Orange" to "Orange",
        "Coconut" to "Coconut"
    )

    private val cropsRu = mapOf(
        "Soybean" to "Соя",
        "Sorghum" to "Сорго",
        "Pea" to "Горох",
        "Onion" to "Лук",
        "Barley" to "Ячмень",
        "Sunflower" to "Подсолнух",
        "Peanut" to "Арахис",
        "Corn" to "Кукуруза",
        "Canola" to "Рапс",
        "Beetroot" to "Свекла",
        "Cabbage" to "Капуста",
        "Chickpea" to "Нут",
        "Rye" to "Рожь",
        "Wetland rice" to "Рисовые болота",
        "Dryland rice" to "Сухоземный рис",
        "Wheat" to "Пшеница",
        "Carrot" to "Морковь",
        "Flax" to "Лён",
        "Purple yam" to "Фиолетовый ямс",
        "Cocoyam" to "Кокоям",
        "Yellow Yam" to "Жёлтый ямс",
        "Cassava" to "Маниока",
        "Tobacco" to "Табак",
        "Pearl millet" to "Просо перловое",
        "Oat" to "Овёс",
        "Buckwheat" to "Гречка",
        "White yam" to "Белый ямс",
        "White potato" to "Белый картофель",
        "Pumpkin" to "Тыква",
        "Sweet potato" to "Сладкий картофель",
        "Pigeonpea" to "Горох (Cajanus cajan)",
        "Cotton" to "Хлопок",
        "Cowpea" to "Горох (Vigna unguiculata)",
        "Tomato" to "Помидор",
        "Green bean" to "Зелёная фасоль",
        "Sugarcane" to "Сахарный тростник",
        "Banana plantain" to "Плантан",
        "Arabica coffee" to "Кофе арабика",
        "Lemon" to "Лимон",
        "Robusta coffee" to "Кофе робуста",
        "Olive" to "Олива",
        "Rubber" to "Резина",
        "Cacao commun" to "Какао",
        "Tea" to "Чай",
        "Orange" to "Апельсин",
        "Coconut" to "Кокос"
    )

    fun getName(key: String): String {
        return when (currentLang.value) {
            "ru" -> cropsRu[key] ?: cropsEn[key] ?: key
            else -> cropsEn[key] ?: key
        }
    }
}
