package id.rosdie.puzzle.domain.model

import kotlin.math.roundToInt

/**
 * Logika linimasa urung: slider 0..1 memetakan ke jumlah langkah urung.
 * Nilai slider 1 berarti posisi sekarang; 0 berarti urung semua.
 */
object UndoTimeline {

    /** Jumlah urung untuk posisi slider [sliderValue] dengan kedalaman [depth]. */
    fun stepsBack(sliderValue: Float, depth: Int): Int {
        if (depth <= 0) return 0
        val clamped = sliderValue.coerceIn(0f, 1f)
        return ((1f - clamped) * depth).roundToInt().coerceIn(0, depth)
    }

    /** Posisi slider untuk [stepsBack] urung dari kedalaman [depth]. */
    fun sliderFor(stepsBack: Int, depth: Int): Float {
        if (depth <= 0) return 1f
        return 1f - stepsBack.coerceIn(0, depth).toFloat() / depth
    }

    /** Jumlah posisi tile yang berbeda antara dua papan. */
    fun boardDelta(current: List<Int>, target: List<Int>): Int {
        var diff = 0
        val n = minOf(current.size, target.size)
        for (i in 0 until n) if (current[i] != target[i]) diff++
        return diff + kotlin.math.abs(current.size - target.size)
    }
}
