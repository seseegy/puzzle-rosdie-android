package id.rosdie.puzzle.domain.model

/** Bonus baris sempurna: baris bersih memberi poin. */
object PerfectRowBonus {
    fun points(perfectRows: Int): Int = perfectRows.coerceAtLeast(0) * 75
    fun label(perfectRows: Int, size: Int): String = when {
        size > 0 && perfectRows >= size -> "FLAWLESS"; perfectRows >= 2 -> "GREAT"; perfectRows == 1 -> "GOOD"; else -> "NONE"
    }
    fun isFlawless(perfectRows: Int, size: Int): Boolean = size > 0 && perfectRows >= size
}
