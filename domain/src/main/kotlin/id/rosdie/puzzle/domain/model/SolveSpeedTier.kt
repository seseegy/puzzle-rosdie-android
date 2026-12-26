package id.rosdie.puzzle.domain.model

/** Tingkat kecepatan: label dari detik selesai. */
object SolveSpeedTier {
    fun tier(seconds: Int, size: Int): String {
        val base = size.coerceAtLeast(2) * size.coerceAtLeast(2) * 10
        return when { seconds <= 0 -> "NONE"; seconds <= base / 2 -> "BLAZING"; seconds <= base -> "FAST"; seconds <= base * 2 -> "STEADY"; else -> "CALM" }
    }
    fun bonus(seconds: Int, size: Int): Int = when (tier(seconds, size)) {
        "BLAZING" -> 300; "FAST" -> 200; "STEADY" -> 100; "CALM" -> 50; else -> 0
    }
    fun isFast(seconds: Int, size: Int): Boolean = bonus(seconds, size) >= 200
}
