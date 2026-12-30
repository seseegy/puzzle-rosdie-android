package id.rosdie.puzzle.domain.model

/** Simpan otomatis: simpan sesudah langkah atau menit cukup. */
object AutoSavePlan {
    fun shouldSave(movesSinceSave: Int, minutesSinceSave: Int): Boolean =
        movesSinceSave >= 10 || minutesSinceSave >= 2
    fun movesToSave(movesSinceSave: Int): Int = (10 - movesSinceSave.coerceAtLeast(0)).coerceAtLeast(0)
    fun label(movesSinceSave: Int, minutesSinceSave: Int): String =
        if (shouldSave(movesSinceSave, minutesSinceSave)) "SAVE" else "WAIT"
}
