package id.rosdie.puzzle.domain.model

/** Selesai pertama tahun ini: bonus besar untuk selesai pertama. */
object FirstSolveYearPlan {
    fun bonus(solvesThisYear: Int): Int = if (solvesThisYear == 1) 500 else 0
    fun isFirst(solvesThisYear: Int): Boolean = solvesThisYear == 1
    fun label(solvesThisYear: Int): String = when {
        solvesThisYear <= 0 -> "WAITING"; isFirst(solvesThisYear) -> "FIRST"; else -> "DONE"
    }
}
