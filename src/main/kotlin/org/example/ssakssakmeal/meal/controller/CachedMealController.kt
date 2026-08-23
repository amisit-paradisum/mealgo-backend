package org.example.ssakssakmeal.meal.controller

import org.example.ssakssakmeal.meal.dto.MealRequestDto
import org.example.ssakssakmeal.meal.dto.MealResponseDto
import org.example.ssakssakmeal.meal.service.MealCacheService
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/meal/cached")
class CachedMealController(
    private val mealCacheService: MealCacheService
) {

    @GetMapping
    fun getMealCached(
        @RequestParam schoolCode: String,
        @RequestParam date: String,
        @RequestParam atptScCode: String
    ): MealResponseDto {
        val request = MealRequestDto(
            schoolCode = schoolCode,
            date = date,
            atptScCode = atptScCode
        )
        return mealCacheService.getMealCached(request)
    }
}
