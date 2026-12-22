package id.rosdie.puzzle.domain.model

/** Sensitivitas geser: ambang jarak dan kecepatan untuk satu gerak ubin. */
object SwipeSensitivity {

    enum class Preset { GENTLE, NORMAL, FAST }

    /** Jarak minimum geser dalam dp. */
    fun minDistanceDp(preset: Preset): Int = when (preset) {
        Preset.GENTLE -> 48
        Preset.NORMAL -> 32
        Preset.FAST -> 18
    }

    /** Kecepatan minimum geser dalam dp per detik. */
    fun minVelocityDp(preset: Preset): Int = when (preset) {
        Preset.GENTLE -> 120
        Preset.NORMAL -> 200
        Preset.FAST -> 320
    }

    /** Benar bila geser cukup jauh atau cukup cepat untuk bergerak. */
    fun accepts(preset: Preset, distanceDp: Float, velocityDp: Float): Boolean =
        distanceDp >= minDistanceDp(preset) || velocityDp >= minVelocityDp(preset)

    /** Arah dominan geser: 0 kanan, 1 bawah, 2 kiri, 3 atas, -1 diam. */
    fun direction(dx: Float, dy: Float): Int {
        if (dx == 0f && dy == 0f) return -1
        return if (kotlin.math.abs(dx) >= kotlin.math.abs(dy)) {
            if (dx > 0) 0 else 2
        } else {
            if (dy > 0) 1 else 3
        }
    }
}
