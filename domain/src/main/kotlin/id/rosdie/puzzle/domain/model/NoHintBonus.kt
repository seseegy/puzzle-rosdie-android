package id.rosdie.puzzle.domain.model

/** Bonus tanpa petunjuk: hadiah main mandiri. */
object NoHintBonus {
    fun bonus(hints: Int, size: Int): Int = if (hints > 0) 0 else size.coerceAtLeast(0) * 40
    fun label(hints: Int): String = if (hints <= 0) "SOLO" else "HELPED"
    fun isSolo(hints: Int): Boolean = hints <= 0
}
