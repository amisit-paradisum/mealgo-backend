package org.example.ssakssakmeal.meal.dto

data class MealResponseDto (
    val schoolName : String,
    val date: String,
    val meals: List<Meal>,
    val atptScCode : String
) {
    data class Meal (
        val mealCode: Int,
        val menu : List<String>,
        val categories : String,
    )
}