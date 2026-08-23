package org.example.ssakssakmeal.benchmark.dto

import java.time.Instant

data class MealMetricsSnapshotDto(
    val count: Int,
    val collectingSince: Instant,
    val avgMs: Double,
    val minMs: Double,
    val maxMs: Double,
    val medianMs: Double,
    val p95Ms: Double,
    val p99Ms: Double,
    val stdDevMs: Double,
    val histogram: List<HistogramBucketDto>,
    val hitCount: Int = 0,
    val missCount: Int = 0
)

data class HistogramBucketDto(
    val rangeLabel: String,
    val count: Int
)
