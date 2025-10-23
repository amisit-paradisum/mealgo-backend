package org.example.ssakssakmeal.meal.controller

import org.example.ssakssakmeal.meal.dto.GetShukisResponseDto
import org.example.ssakssakmeal.meal.dto.MealRequestDto
import org.example.ssakssakmeal.meal.service.MealService
import org.example.ssakssakmeal.meal.service.ShukisService
import org.example.ssakssakmeal.userIO.auth.oauth2.JwtUtil
import org.springframework.http.ResponseEntity
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestParam
import org.springframework.web.bind.annotation.RestController

@RestController(value = "/meals")
class MealController(
    val mealService: MealService,
    val shukiService: ShukisService,
    val jwtUtil: JwtUtil
) {
    @GetMapping("/getMeals")
    fun getMeals(): List<MealRequestDto> {
        return listOf(MealRequestDto())
    }
    @GetMapping("/getshuki")
    fun getShuki(): ResponseEntity<GetShukisResponseDto> {
        try {
            val id: String? = SecurityContextHolder.getContext().authentication?.name
            if(id !=null){
                val shukis = shukiService.getKeywords(id)
                return ResponseEntity.ok(GetShukisResponseDto(shukis))
            }
            return ResponseEntity.notFound().build()
        }
        catch(ex: Exception) {
            println(ex.message)
            return ResponseEntity.notFound().build()
        }
    }
    @GetMapping("/deleteshuki")
    fun deleteShuki(@RequestParam keywordId: Long): ResponseEntity<String> {
        try{
            val id: String? = SecurityContextHolder.getContext().authentication?.name
            if(id !=null){
                shukiService.deleteKeyword(id,keywordId)
            }

        }
    }

}