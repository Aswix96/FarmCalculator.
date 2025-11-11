package com.example.farmcalculator

import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.jsoup.Jsoup
import org.jsoup.nodes.Document

// ============================================================
// Загружаем HTML и парсим Seed$ и Sell/1k
// ============================================================

object PriceParser {

    private val client = OkHttpClient()

    // Грузим HTML как текст
    suspend fun loadHtml(): String = withContext(Dispatchers.IO) {
        val req = Request.Builder()
            .url("https://webapp.farmmanager.cc/")
            .header("User-Agent", "Mozilla/5.0")
            .build()

        client.newCall(req).execute().use { resp ->
            if (!resp.isSuccessful) error("HTTP ${resp.code}")
            resp.body?.string() ?: error("Empty HTML")
        }
    }

    // Парсим HTML → карты цен
    suspend fun loadPrices(): Pair<Map<String, Double>, Map<String, Double>> =
        withContext(Dispatchers.Default) {

            val html = loadHtml()

            val doc: Document = Jsoup.parse(html)

            val seedMap = mutableMapOf<String, Double>()
            val sellMap = mutableMapOf<String, Double>()

            val blocks = doc.select("pre.pre--mobile")

            for (pre in blocks) {

                val lines = pre.text()
                    .trim()
                    .lines()
                    .map { it.trim() }

                if (lines.isEmpty()) continue

                //  имя культуры
                val name = lines[0]
                if (name.isBlank()) continue

                //  ищем объект CropInfo с таким именем
                val crop = cropsList.firstOrNull {
                    it.name.equals(name, ignoreCase = true)
                } ?: continue

                //  Ищем строки Seed$ и Sell/1k
                val seedLine = lines.find { it.startsWith("Seed$:", true) }
                val sellLine = lines.find { it.startsWith("Sell/1k:", true) }

                seedLine?.let {
                    extractNumber(it)?.let { price ->
                        seedMap[crop.name] = price
                    }
                }

                sellLine?.let {
                    extractNumber(it)?.let { price ->
                        sellMap[crop.name] = price
                    }
                }
            }

            seedMap to sellMap
        }

    // ============================================================
    //  Вспомогательная функция: вытаскиваем число
    // ============================================================

    private fun extractNumber(line: String): Double? {
        val match = Regex("[-\\d,.]+")
            .find(line.substringAfter(":").trim())
            ?.value
            ?.replace(",", ".")

        return match?.toDoubleOrNull()
    }
}
