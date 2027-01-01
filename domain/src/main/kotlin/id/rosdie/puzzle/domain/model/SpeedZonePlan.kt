package id.rosdie.puzzle.domain.model

/** Zona kecepatan: zona dari gerak per menit. */
object SpeedZonePlan {
    fun zone(movesPerMinute: Int): String = when {
        movesPerMinute >= 60 -> "FAST"; movesPerMinute >= 30 -> "STEADY"; movesPerMinute >= 10 -> "SLOW"; else -> "CALM"
    }
    fun bonus(movesPerMinute: Int): Int = when (zone(movesPerMinute)) { "FAST" -> 50; "STEADY" -> 25; else -> 0 }
}
