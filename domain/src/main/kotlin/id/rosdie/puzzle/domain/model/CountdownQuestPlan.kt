package id.rosdie.puzzle.domain.model

/** Misi hitung mundur: hadiah naik saat hari tersisa kecil. */
object CountdownQuestPlan {
    fun isOpen(daysLeft: Int): Boolean = daysLeft in 0..7
    fun reward(daysLeft: Int, solves: Int): Int =
        if (!isOpen(daysLeft) || solves <= 0) 0 else (8 - daysLeft) * 10 + solves * 5
    fun label(daysLeft: Int): String = when {
        daysLeft == 0 -> "TODAY"; isOpen(daysLeft) -> "OPEN"; else -> "WAIT"
    }
}
