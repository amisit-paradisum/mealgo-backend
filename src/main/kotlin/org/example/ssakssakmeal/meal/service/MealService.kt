package org.example.ssakssakmeal.meal.service

import org.example.ssakssakmeal.benchmark.MealMetricsRecorder
import org.example.ssakssakmeal.meal.dto.MealRequestDto
import org.example.ssakssakmeal.meal.dto.MealResponseDto
import org.example.ssakssakmeal.meal.dto.NeisApiResponse
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.web.util.UriComponentsBuilder

@Service
class MealService(
    private val restClient: RestClient,
    @Value("\${NICE_API_KEY:blubblub}") val niceAPIKey: String,
    private val metricsRecorder: MealMetricsRecorder,
) {
    companion object{
        val logger: Logger = LoggerFactory.getLogger(MealService::class.java)
    }
    fun getMeal(request: MealRequestDto): MealResponseDto {
        val urlBuilder = UriComponentsBuilder.fromUriString("https://open.neis.go.kr/hub/mealServiceDietInfo")
            .queryParam("SD_SCHUL_CODE", request.schoolCode)
            .queryParam("MLSV_YMD", request.date)
            .queryParam("TYPE", "json")
            .queryParam("KEY", niceAPIKey)
            .queryParam("ATPT_OFCDC_SC_CODE", request.atptScCode)

        val url = urlBuilder.toUriString()

        val startNanos = System.nanoTime()
        val response = restClient.get().uri(url)
            .retrieve()
            .body(NeisApiResponse::class.java) // 변경: NeisApiResponse 사용
        val elapsedMs = (System.nanoTime() - startNanos) / 1_000_000.0
        metricsRecorder.record(elapsedMs)
        logger.info("[MEAL_API_TIMING] elapsedMs={} schoolCode={} date={}", elapsedMs, request.schoolCode, request.date)
        logger.info(response.toString())

        val rows = response?.mealServiceDietInfo?.getOrNull(1)?.row
        val firstMeal = rows?.firstOrNull()

        val schoolName = firstMeal?.SCHUL_NM ?: "학교명 정보 없음"
        val date = firstMeal?.MLSV_YMD ?: request.date

        val atpt = firstMeal?.ATPT_OFCDC_SC_CODE?: "코드 정보없음"

        val meals = if (rows != null) {
            rows.map { mealRow ->
                MealResponseDto.Meal(
                    mealCode = (mealRow.MMEAL_SC_CODE?.toInt() ?: 1),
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
        logger.info(meals.toString())
        return MealResponseDto(
            schoolName = schoolName,
            date = date,
            meals = meals,
            atptScCode = atpt
        )
    }
}