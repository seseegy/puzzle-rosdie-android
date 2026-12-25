package id.rosdie.puzzle.domain.model

/** Suasana puzzle: label dari kecepatan dan kesalahan pemain. */
object PuzzleMood {

    /** Label suasana dari gerakan per menit dan jumlah kesalahan. */
    fun mood(movesPerMinute: Int, mistakes: Int): String = when {
        mistakes >= 10 -> "FRUSTRATED"
        movesPerMinute >= 30 && mistakes <= 2 -> "FLOW"
        movesPerMinute >= 15 -> "FOCUSED"
        movesPerMinute >= 5 -> "CALM"
        else -> "THINKING"
    }

    /** Benar bila suasana positif. */
    fun isPositive(movesPerMinute: Int, mistakes: Int): Boolean =
        mood(movesPerMinute, mistakes) in setOf("FLOW", "FOCUSED", "CALM")

    /** Saran singkat untuk suasana ini. */
    fun advice(movesPerMinute: Int, mistakes: Int): String = when (mood(movesPerMinute, mistakes)) {
        "FRUSTRATED" -> "TAKE_BREAK"
        "FLOW" -> "KEEP_GOING"
        "THINKING" -> "USE_HINT"
        else -> "STAY_STEADY"
    }
}
