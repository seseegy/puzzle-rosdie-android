package id.rosdie.puzzle.domain.model

/** Bonus selesai cepat: poin dari sisa anggaran waktu. */
object FastFinishBonus {
    fun bonus(usedSeconds: Int, budgetSeconds: Int): Int {
        if (budgetSeconds <= 0 || usedSeconds < 0) return 0
        val left = (budgetSeconds - usedSeconds).coerceAtLeast(0)
        return left * 100 / budgetSeconds * 2
    }
    fun label(usedSeconds: Int, budgetSeconds: Int): String = when {
        budgetSeconds <= 0 -> "NONE"; usedSeconds * 2 <= budgetSeconds -> "FAST"
        usedSeconds <= budgetSeconds -> "OK"; else -> "LATE"
    }
}
