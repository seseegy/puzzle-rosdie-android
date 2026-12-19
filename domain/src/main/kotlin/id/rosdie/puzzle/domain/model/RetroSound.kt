package id.rosdie.puzzle.domain.model

import kotlin.math.exp

/**
 * Bunyi klik retro 8-bit: gelombang persegi dengan arpeggio tiga nada cepat
 * (440 -> 660 -> 880 Hz), seperti blip konsol klasik. Fungsi murni per sampel,
 * disintesis menjadi WAV oleh lapisan aplikasi.
 */
object RetroSound {
    const val DURATION_SECONDS = 0.07
    const val NOTE_SECONDS = 0.02

    /** Frekuensi nada arpeggio pada waktu [t] detik. */
    fun frequencyAt(t: Double): Double = when {
        t < NOTE_SECONDS -> 440.0
        t < NOTE_SECONDS * 2 -> 660.0
        else -> 880.0
    }

    /** Gelombang persegi: +1 pada paruh pertama fase, -1 pada paruh kedua. */
    fun square(phase: Double): Double {
        val p = phase - kotlin.math.floor(phase)
        return if (p < 0.5) 1.0 else -1.0
    }

    /** Sampel bunyi klik retro pada waktu [t] detik, rentang -1..1. */
    fun sampleAt(t: Double): Double {
        if (t < 0 || t >= DURATION_SECONDS) return 0.0
        // Fase diakumulasi per nada agar gelombang tidak melompat di batas nada.
        val phase = when {
            t < NOTE_SECONDS -> t * 440.0
            t < NOTE_SECONDS * 2 -> NOTE_SECONDS * 440.0 + (t - NOTE_SECONDS) * 660.0
            else -> NOTE_SECONDS * 440.0 + NOTE_SECONDS * 660.0 + (t - NOTE_SECONDS * 2) * 880.0
        }
        return square(phase) * exp(-t * 55.0)
    }

    /** Jumlah sampel untuk laju sampel tertentu. */
    fun sampleCount(sampleRate: Int): Int = (DURATION_SECONDS * sampleRate).toInt()
}
