package org.example.ssakssakmeal.benchmark

import org.example.ssakssakmeal.benchmark.dto.HistogramBucketDto
import org.example.ssakssakmeal.benchmark.dto.MealMetricsSnapshotDto
import java.time.Instant
import kotlin.math.sqrt

private val HISTOGRAM_BUCKETS_MS = listOf(50.0, 100.0, 200.0, 500.0, 1000.0, 2000.0)

object MetricsStatsCalculator {

    fun build(samplesMs: List<Double>, since: Instant, hitCount: Int = 0, missCount: Int = 0): MealMetricsSnapshotDto {
        if (samplesMs.isEmpty()) {
            return MealMetricsSnapshotDto(
                count = 0,
                collectingSince = since,
                avgMs = 0.0,
                minMs = 0.0,
                maxMs = 0.0,
                medianMs = 0.0,
                p95Ms = 0.0,
                p99Ms = 0.0,
                stdDevMs = 0.0,
                histogram = emptyList(),
                hitCount = hitCount,
                missCount = missCount
            )
        }

        val sorted = samplesMs.sorted()
        val n = sorted.size
        val avg = sorted.sum() / n
        val variance = sorted.sumOf { (it - avg) * (it - avg) } / n
        val stdDev = sqrt(variance)

        fun percentile(p: Double): Double {
            val index = ((p / 100.0) * (n - 1)).toInt().coerceIn(0, n - 1)
            return sorted[index]
        }

        return MealMetricsSnapshotDto(
            count = n,
            collectingSince = since,
            avgMs = avg,
            minMs = sorted.first(),
            maxMs = sorted.last(),
            medianMs = percentile(50.0),
            p95Ms = percentile(95.0),
            p99Ms = percentile(99.0),
            stdDevMs = stdDev,
            histogram = buildHistogram(sorted),
            hitCount = hitCount,
            missCount = missCount
        )
    }

    private fun buildHistogram(sortedSamplesMs: List<Double>): List<HistogramBucketDto> {
        val edges = listOf(0.0) + HISTOGRAM_BUCKETS_MS + listOf(Double.POSITIVE_INFINITY)
        return (0 until edges.size - 1).map { i ->
            val lower = edges[i]
            val upper = edges[i + 1]
            val label = if (upper.isInfinite()) "${lower.toInt()}ms+" else "${lower.toInt()}~${upper.toInt()}ms"
            val count = sortedSamplesMs.count { it >= lower && it < upper }
            HistogramBucketDto(rangeLabel = label, count = count)
        }
    }
}
