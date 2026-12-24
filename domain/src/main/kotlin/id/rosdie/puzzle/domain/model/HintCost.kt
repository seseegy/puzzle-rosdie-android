package id.rosdie.puzzle.domain.model

/** Biaya petunjuk: petunjuk pertama gratis, berikutnya naik bertahap. */
object HintCost {

    /** Biaya poin untuk petunjuk ke-[used] (mulai 0). */
    fun cost(used: Int): Int = when {
        used <= 0 -> 0
        used == 1 -> 10
        used == 2 -> 25
        else -> 25 + (used - 2) * 25
    }

    /** Total biaya [count] petunjuk pertama. */
    fun totalCost(count: Int): Int =
        (0 until count.coerceAtLeast(0)).sumOf { cost(it) }

    /** Benar bila poin cukup untuk petunjuk berikutnya. */
    fun canAfford(points: Int, used: Int): Boolean = points >= cost(used)
}
