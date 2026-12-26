package id.rosdie.puzzle.domain.model

/** Umur ubin: gerakan sejak ubin sampai rumah. */
object TileAgePlan {
    fun age(currentMove: Int, homeMove: Int): Int = (currentMove - homeMove).coerceAtLeast(0)
    fun isSettled(currentMove: Int, homeMove: Int): Boolean = age(currentMove, homeMove) >= 20
    fun points(currentMove: Int, homeMove: Int): Int = age(currentMove, homeMove) * 2
    fun label(currentMove: Int, homeMove: Int): String = when {
        age(currentMove, homeMove) >= 20 -> "SETTLED"; age(currentMove, homeMove) >= 5 -> "STABLE"; else -> "NEW"
    }
}
