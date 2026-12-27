package id.rosdie.puzzle.domain.model

/** Split speedrun: selisih waktu per bagian. */
object SpeedrunSplit {
    fun delta(currentSeconds: Int, bestSeconds: Int): Int = currentSeconds - bestSeconds
    fun label(currentSeconds: Int, bestSeconds: Int): String = when {
        delta(currentSeconds, bestSeconds) < 0 -> "AHEAD"
        delta(currentSeconds, bestSeconds) > 0 -> "BEHIND"
        else -> "EVEN"
    }
    fun totalSplit(splits: List<Int>): Int = splits.sumOf { it.coerceAtLeast(0) }
    fun isAhead(currentSeconds: Int, bestSeconds: Int): Boolean = delta(currentSeconds, bestSeconds) < 0
}
