package com.example.farmcalculator

data class CropInfo(
    val name: String,        // crop name
    val seedsPerHa: Double,  // seeds per hectare (kg)
    val yieldPerHa: Double,  // yield per hectare (kg)
    val cycles: Int,         // number of harvest cycles
    val cycleTime: String    // duration of one cycle
)

val cropsList = listOf(
    CropInfo("Soybean", 90.0, 2711.0, 1, "01:00:00"),
    CropInfo("Sorghum", 45.0, 1438.0, 1, "01:36:12"),
    CropInfo("Pea", 213.0, 8075.0, 1, "01:36:12"),
    CropInfo( "Onion", 22.0, 22567.0, 1, "01:51:53"),
    CropInfo("Barley", 101.0, 3151.0, 1, "01:51:53"),
    CropInfo("Sunflower", 16.0, 1943.0, 1, "01:53:53"),
    CropInfo("Peanut", 45.0, 1755.0, 1, "02:19:41"),
    CropInfo("Corn", 25.0, 7526.0, 1, "02:43:46"),
    CropInfo("Canola", 19.0, 2114.0, 1, "03:05:00"),
    CropInfo("Beetroot", 21.0, 62209.0, 1, "03:05:00"),
    CropInfo("Cabbage", 21.0, 31297.0, 1, "03:24:00"),
    CropInfo("Chickpea", 97.0, 1172.0, 1, "03:24:00"),
    CropInfo("Rye", 101.0, 3185.0, 1, "03:56:53"),
    CropInfo("Wetland rice", 168.0, 4845.0, 1, "04:12:12"),
    CropInfo("Dryland rice", 224.0, 4752.0, 1, "04:12:24"),
    CropInfo("Wheat", 101.0, 3625.0, 1, "04:24:41"),
    CropInfo("Carrot", 19.0, 36698.0, 1, "04:37:07"),
    CropInfo("Flax", 30.0, 4287.0, 1, "04:37:07"),
    CropInfo("Purple yam", 2000.0, 8422.0, 1, "05:37:48"),
    CropInfo("Cocoyam", 2000.0, 8422.0, 1, "06:42:07"),
    CropInfo("Yellow Yam", 2000.0, 8422.0, 1, "06:42:07"),
    CropInfo("Cassava", 1000.0, 10357.0, 1, "07:14:59"),
    CropInfo("Tobacco", 15.0, 1869.0, 1, "01:19:00"),
    CropInfo("Pearl millet", 16.0, 1008.0, 1, "02:43:46"),
    CropInfo("Oat", 112.0, 2340.0, 1, "03:05:00"),
    CropInfo("Buckwheat", 67.0, 1008.0, 1, "02:43:46"),
    CropInfo("White yam", 2000.0, 8422.0, 1, "06:01:52"),
    CropInfo("White potato", 2300.0, 22804.0, 1, "02:32:07"),
    CropInfo("Pumpkin", 75.0, 26000.0, 1, "04:04:14"),
    CropInfo("Sweet potato", 1460.0, 12354.0, 1, "02:43:46"),
    CropInfo("Pigeonpea", 20.0, 851.0, 2, "05:10:00"),
    CropInfo("Cotton", 25.0, 2305.0, 2, "04:54:18"),
    CropInfo("Cowpea", 40.0, 635.0, 2, "01:51:53"),
    CropInfo("Tomato", 75.0, 35533.0, 3, "02:19:41"),
    CropInfo("Green bean", 75.0, 14912.0, 3, "01:19:00"),
    CropInfo("Sugarcane", 10000.0, 74951.0, 3, "07:14:59"),
    CropInfo("Banana plantain", 2000.0, 23317.0, 5, "06:59:18"),
    CropInfo("Arabica coffee", 250.0, 908.0, 15, "12:40:35"),
    CropInfo("Lemon", 350.0, 17032.0, 16, "12:40:35"),
    CropInfo("Robusta coffee", 125.0, 908.0, 16, "11:03:23"),
    CropInfo("Olive", 200.0, 1822.0, 16, "10:35:35"),
    CropInfo("Rubber", 138.0, 1087.0, 20, "12:55:01"),
    CropInfo("Cacao commun", 70.0, 481.0, 20, "12:07:42"),
    CropInfo("Tea", 75.0, 6664.0, 21, "11:27:28"),
    CropInfo("Orange", 270.0, 20459.0, 22, "14:45:34"),
    CropInfo("Coconut", 175.0, 5747.0, 25, "15:00:00")
)
