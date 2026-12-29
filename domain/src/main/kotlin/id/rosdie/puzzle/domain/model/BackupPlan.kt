package id.rosdie.puzzle.domain.model

/** Rencana cadangan: ingatkan cadangan tiap beberapa hari. */
object BackupPlan {
    fun isDue(daysSinceBackup: Int): Boolean = daysSinceBackup >= 7
    fun daysLeft(daysSinceBackup: Int): Int = (7 - daysSinceBackup.coerceAtLeast(0)).coerceAtLeast(0)
    fun label(daysSinceBackup: Int): String = when {
        daysSinceBackup >= 14 -> "URGENT"; isDue(daysSinceBackup) -> "DUE"; else -> "OK"
    }
}
