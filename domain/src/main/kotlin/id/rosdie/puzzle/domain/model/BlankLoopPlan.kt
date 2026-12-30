package id.rosdie.puzzle.domain.model

/** Putaran kosong: kunjungan ulang sel kosong. */
object BlankLoopPlan {
    fun revisitCount(path: List<Int>): Int = path.size - path.distinct().size
    fun isLoop(path: List<Int>): Boolean = revisitCount(path) > 0
    fun label(path: List<Int>): String = when {
        revisitCount(path) >= 3 -> "LOOP"; isLoop(path) -> "RETURN"; else -> "FRESH"
    }
}
