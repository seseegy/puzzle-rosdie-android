package id.rosdie.puzzle.domain.model

/** Gaya getar yang bisa dipilih pemain. */
enum class HapticStyle { SOFT, STANDARD, PUNCHY }

/**
 * Pola getar per gaya: durasi dan amplitudo relatif (0..1) untuk gerakan, gerakan
 * tidak valid, dan perayaan menang. Amplitudo akhir tetap dikalikan intensitas
 * getar di Pengaturan oleh lapisan aplikasi.
 */
object HapticPatterns {

    fun moveDurationMs(style: HapticStyle): Long = when (style) {
        HapticStyle.SOFT -> 8L
        HapticStyle.STANDARD -> 12L
        HapticStyle.PUNCHY -> 20L
    }

    fun moveAmplitude(style: HapticStyle): Float = when (style) {
        HapticStyle.SOFT -> 0.35f
        HapticStyle.STANDARD -> 0.55f
        HapticStyle.PUNCHY -> 0.9f
    }

    fun invalidDurationMs(style: HapticStyle): Long = when (style) {
        HapticStyle.SOFT -> 18L
        HapticStyle.STANDARD -> 28L
        HapticStyle.PUNCHY -> 40L
    }

    /** Timings waveform menang (ms), mulai dengan jeda 0. */
    fun winTimings(style: HapticStyle): List<Long> = when (style) {
        HapticStyle.SOFT -> listOf(0L, 30L, 70L, 30L, 70L, 90L)
        HapticStyle.STANDARD -> listOf(0L, 40L, 60L, 40L, 60L, 120L)
        HapticStyle.PUNCHY -> listOf(0L, 50L, 40L, 50L, 40L, 180L)
    }

    /** Amplitudo relatif waveform menang, sejajar dengan [winTimings]. */
    fun winAmplitudes(style: HapticStyle): List<Float> = when (style) {
        HapticStyle.SOFT -> listOf(0f, 0.4f, 0f, 0.55f, 0f, 0.7f)
        HapticStyle.STANDARD -> listOf(0f, 0.6f, 0f, 0.8f, 0f, 1f)
        HapticStyle.PUNCHY -> listOf(0f, 0.85f, 0f, 1f, 0f, 1f)
    }

    /** Total durasi pola menang dalam ms. */
    fun winDurationMs(style: HapticStyle): Long = winTimings(style).sum()
}
