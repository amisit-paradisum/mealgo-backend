package org.example.ssakssakmeal.meal.service

import org.example.ssakssakmeal.meal.dto.MealRequestDto
import org.example.ssakssakmeal.meal.dto.MealResponseDto
import org.example.ssakssakmeal.meal.dto.NeisApiResponse
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.web.util.UriComponentsBuilder

@Service
class MealService(
    private val restClient: RestClient,
) {
    fun getMeal(request: MealRequestDto): MealResponseDto {
        val url = UriComponentsBuilder.fromUriString("https://open.neis.go.kr/hub/mealServiceDietInfo")
            .queryParam("SD_SCHUL_CODE", request.schoolCode)
            .queryParam("MLSV_YMD", request.date)
            .queryParam("TYPE", "json")
            .queryParam("KEY", "f401e3b21fb6453ba3c0b0e4fec85650")
            .queryParam("ATPT_OFCDC_SC_CODE", request.atptScCode)
            .toUriString()

        val response = restClient.get().uri(url)
            .retrieve()
            .body(NeisApiResponse::class.java) // 변경: NeisApiResponse 사용

        val rows = response?.mealServiceDietInfo?.getOrNull(1)?.row
        val firstMeal = rows?.firstOrNull()

        val schoolName = firstMeal?.SCHUL_NM ?: "학교명 정보 없음"
        val date = firstMeal?.MLSV_YMD ?: request.date

        val atpt = firstMeal?.ATPT_OFCDC_SC_CODE?: "코드 정보없음"

        val meals = if (rows != null) {
            rows.map { mealRow ->
                MealResponseDto.Meal(
                    menu = (mealRow.DDISH_NM ?: "").replace("<br/>", "\n")
                        .split("\n")
                        .map { dish -> dish.trim() }
                        .filter { dish -> dish.isNotBlank() },
                    categories = mealRow.MMEAL_SC_NM.toString()
                )
            }
        } else {
            emptyList()
        }

        return MealResponseDto(
            schoolName = schoolName,
            date = date,
            meals = meals,
            atptScCode = atpt
        )
    }
}