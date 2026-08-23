package org.example.ssakssakmeal.meal.service

import org.example.ssakssakmeal.benchmark.MealCacheMetricsRecorder
import org.example.ssakssakmeal.meal.dto.MealRequestDto
import org.example.ssakssakmeal.meal.dto.MealResponseDto
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.data.redis.core.RedisTemplate
import org.springframework.stereotype.Service
import java.time.Duration

@Service
class MealCacheService(
    private val mealService: MealService,
    private val redisTemplate: RedisTemplate<String, Any>,
    private val metricsRecorder: MealCacheMetricsRecorder,
) {
    companion object {
        val logger: Logger = LoggerFactory.getLogger(MealCacheService::class.java)
        val CACHE_TTL: Duration = Duration.ofDays(1)
    }

    fun getMealCached(request: MealRequestDto): MealResponseDto {
        val key = buildKey(request)
        val startNanos = System.nanoTime()

        val cached = try {
            redisTemplate.opsForValue().get(key) as? MealResponseDto
        } catch (e: Exception) {
            logger.warn("[MEAL_CACHE_READ_ERROR] key={} error={}", key, e.message)
            null
        }
        if (cached != null) {
            val elapsedMs = (System.nanoTime() - startNanos) / 1_000_000.0
            metricsRecorder.recordHit(elapsedMs)
            logger.info("[MEAL_CACHE_HIT] key={} elapsedMs={}", key, elapsedMs)
            return cached
        }

        val result = mealService.getMeal(request)
        redisTemplate.opsForValue().set(key, result, CACHE_TTL)
        val elapsedMs = (System.nanoTime() - startNanos) / 1_000_000.0
        metricsRecorder.recordMiss(elapsedMs)
        logger.info("[MEAL_CACHE_MISS] key={} elapsedMs={}", key, elapsedMs)
        return result
    }

    private fun buildKey(request: MealRequestDto): String =
        "meal:${request.schoolCode}:${request.date}:${request.atptScCode}"
}
