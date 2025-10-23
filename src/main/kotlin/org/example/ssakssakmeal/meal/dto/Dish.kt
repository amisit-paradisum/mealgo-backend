package org.example.ssakssakmeal.meal.dto

class Dish(
    val name: String,
    val allergy: ArrayList<String>,
    val kal:Double,
    val isFavorite: Boolean = false
)