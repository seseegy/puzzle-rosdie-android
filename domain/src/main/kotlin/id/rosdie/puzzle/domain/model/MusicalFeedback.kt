package id.rosdie.puzzle.domain.model

import kotlin.math.pow

/**
 * Umpan balik musikal: nada klik naik mengikuti tangga pentatonik mayor seiring
 * makin banyak tile yang mencapai posisi rumahnya. Nada terendah saat papan kosong
 * dari tile benar, nada tertinggi (satu oktaf di atasnya) saat semua tile benar.
 */
object MusicalFeedback {
    /** Langkah semitone tangga pentatonik mayor dalam satu oktaf. */
    val PENTATONIC_STEPS = listOf(0, 2, 4, 7, 9, 12)

    /** Indeks langkah nada 0..5 dari kemajuan papan. */
    fun stepIndex(correctCount: Int, totalTiles: Int): Int {
        if (totalTiles <= 0) return 0
        val clamped = correctCount.coerceIn(0, totalTiles)
        return (clamped * (PENTATONIC_STEPS.size - 1) / totalTiles).coerceIn(0, PENTATONIC_STEPS.size - 1)
    }

    /** Semitone di atas nada dasar untuk kemajuan ini. */
    fun semitonesFor(correctCount: Int, totalTiles: Int): Int = PENTATONIC_STEPS[stepIndex(correctCount, totalTiles)]

    /** Pengali laju putar (pitch) SoundPool: 1.0 sampai 2.0 (satu oktaf). */
    fun rateFor(correctCount: Int, totalTiles: Int): Float =
        2.0.pow(semitonesFor(correctCount, totalTiles) / 12.0).toFloat()

    /** Frekuensi nada untuk frekuensi dasar tertentu, mis. klik 1250 Hz. */
    fun frequencyFor(baseHz: Double, correctCount: Int, totalTiles: Int): Double =
        baseHz * rateFor(correctCount, totalTiles)

    /** True bila langkah nada naik dari kemajuan sebelumnya (momen "naik tangga"). */
    fun stepRose(previousCorrect: Int, correctCount: Int, totalTiles: Int): Boolean =
        stepIndex(correctCount, totalTiles) > stepIndex(previousCorrect, totalTiles)
}
