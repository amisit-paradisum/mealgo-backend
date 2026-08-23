package org.example.ssakssakmeal.benchmark

import org.springframework.stereotype.Component
import java.time.Instant
import java.util.concurrent.CopyOnWriteArrayList
import java.util.concurrent.atomic.AtomicReference

@Component
class MealMetricsRecorder {
    private val samples = CopyOnWriteArrayList<Double>()
    private val collectingSince = AtomicReference(Instant.now())

    fun record(elapsedMs: Double) {
        samples.add(elapsedMs)
    }

    fun snapshot(): List<Double> = samples.toList()

    fun collectingSince(): Instant = collectingSince.get()

    fun reset() {
        samples.clear()
        collectingSince.set(Instant.now())
    }
}
