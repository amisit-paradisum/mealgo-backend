package org.example.ssakssakmeal.meal.controller

import org.example.ssakssakmeal.meal.dto.MealRequestDto
import org.example.ssakssakmeal.meal.dto.MealResponseDto
import org.example.ssakssakmeal.meal.service.MealService
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/meal")
class ApiMealController(
    private val mealService: MealService
) {

    @GetMapping
    fun getMeal(
        @RequestParam schoolCode: String,
        @RequestParam date: String,
        @RequestParam atptScCode:String?
    ): MealResponseDto {
        val request = MealRequestDto(
            schoolCode = schoolCode,
            date = date,
            atptScCode = atptScCode?:""
        )
        return mealService.getMeal(request)
    }

    @PostMapping
    fun getMealByPost(
        @RequestBody request: MealRequestDto
    ): MealResponseDto {
        return mealService.getMeal(request)
    }
}