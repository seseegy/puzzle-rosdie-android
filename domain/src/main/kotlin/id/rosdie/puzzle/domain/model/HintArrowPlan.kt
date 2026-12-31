package id.rosdie.puzzle.domain.model

/** Panah petunjuk: arah dari sel asal ke sel tujuan. */
object HintArrowPlan {
    fun direction(fromIndex: Int, toIndex: Int, size: Int): String {
        if (size <= 0) return "NONE"
        val dRow = toIndex / size - fromIndex / size
        val dCol = toIndex % size - fromIndex % size
        return when {
            dRow < 0 -> "UP"; dRow > 0 -> "DOWN"; dCol < 0 -> "LEFT"; dCol > 0 -> "RIGHT"; else -> "NONE"
        }
    }
}
