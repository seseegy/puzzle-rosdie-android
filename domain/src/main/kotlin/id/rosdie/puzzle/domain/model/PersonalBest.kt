package id.rosdie.puzzle.domain.model

/** Rekor pribadi per ukuran grid: gerakan dan waktu terbaik. */
object PersonalBest {

    data class Record(val moves: Int, val elapsedMs: Long)

    /** Benar bila hasil baru mengalahkan rekor (gerakan lebih sedikit, lalu waktu). */
    fun isNewBest(candidate: Record, best: Record?): Boolean {
        if (best == null) return true
        if (candidate.moves != best.moves) return candidate.moves < best.moves
        return candidate.elapsedMs < best.elapsedMs
    }

    /** Rekor setelah hasil baru. */
    fun updated(candidate: Record, best: Record?): Record =
        if (isNewBest(candidate, best)) candidate else best!!

    /** Selisih gerakan dari rekor; negatif berarti lebih baik. */
    fun moveDelta(candidate: Record, best: Record?): Int =
        if (best == null) 0 else candidate.moves - best.moves
}
