package id.rosdie.puzzle.domain.model

/** Perjalanan ubin: hitung langkah tiap ubin dan ubin tersibuk. */
data class TileJourney(val steps: Map<Int, Int> = emptyMap()) {

    /** Catat satu gerak ubin [tile]. */
    fun record(tile: Int): TileJourney =
        if (tile <= 0) this else copy(steps = steps + (tile to ((steps[tile] ?: 0) + 1)))

    fun stepsOf(tile: Int): Int = steps[tile] ?: 0

    val totalSteps: Int get() = steps.values.sum()

    /** Ubin dengan langkah terbanyak, null bila belum ada gerak. */
    fun busiest(): Int? = steps.maxByOrNull { it.value }?.key

    /** Ubin yang belum pernah bergerak dari 1 sampai [maxTile]. */
    fun untouched(maxTile: Int): List<Int> =
        (1..maxTile.coerceAtLeast(0)).filter { stepsOf(it) == 0 }

    /** Rata-rata langkah per ubin yang pernah bergerak. */
    fun average(): Double =
        if (steps.isEmpty()) 0.0 else totalSteps.toDouble() / steps.size
}
