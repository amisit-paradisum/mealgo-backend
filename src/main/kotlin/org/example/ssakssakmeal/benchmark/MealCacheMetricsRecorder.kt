package org.example.ssakssakmeal.benchmark

import org.springframework.stereotype.Component
import java.time.Instant
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicInteger
import java.util.concurrent.atomic.AtomicReference

@Component
class MealCacheMetricsRecorder {
    private val samples = CopyOnWriteArrayList<Double>()
    private val hitCount = AtomicInteger(0)
    private val missCount = AtomicInteger(0)
    private val collectingSince = AtomicReference(Instant.now())

    fun recordHit(elapsedMs: Double) {
        samples.add(elapsedMs)
        hitCount.incrementAndGet()
    }

    fun recordMiss(elapsedMs: Double) {
        samples.add(elapsedMs)
        missCount.incrementAndGet()
    }

    fun snapshot(): List<Double> = samples.toList()

    fun hitCount(): Int = hitCount.get()

    fun missCount(): Int = missCount.get()

    fun collectingSince(): Instant = collectingSince.get()

    fun reset() {
        samples.clear()
        hitCount.set(0)
        missCount.set(0)
        collectingSince.set(Instant.now())
    }
}
