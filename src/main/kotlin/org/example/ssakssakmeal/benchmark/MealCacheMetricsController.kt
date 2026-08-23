package org.example.ssakssakmeal.benchmark

import org.example.ssakssakmeal.benchmark.dto.MealMetricsSnapshotDto
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RequestMapping
import org.springframework.web.bind.annotation.RestController

@RestController
@RequestMapping("/api/meal/cached/metrics")
class MealCacheMetricsController(
    private val metricsRecorder: MealCacheMetricsRecorder
) {

    @GetMapping
    fun getMetrics(): MealMetricsSnapshotDto {
        return MetricsStatsCalculator.build(
            metricsRecorder.snapshot(),
            metricsRecorder.collectingSince(),
            metricsRecorder.hitCount(),
            metricsRecorder.missCount()
        )
    }

    @DeleteMapping
    fun resetMetrics() {
        metricsRecorder.reset()
    }
}
