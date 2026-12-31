package id.rosdie.puzzle.domain.model

/** Hadiah urung: selesai bersih jadi urung gratis. */
object UndoGiftPlan {
    fun freeUndos(cleanSolves: Int): Int = (cleanSolves.coerceAtLeast(0) / 3).coerceAtMost(4)
    fun label(cleanSolves: Int): String = if (freeUndos(cleanSolves) > 0) "GIFT" else "NONE"
}
