package id.rosdie.puzzle.domain.model

/** Mulai tahun baru: hadiah dari selesai di hari pertama. */
object NewYearKickoffPlan {
    fun reward(solvesToday: Int): Int = (solvesToday.coerceAtLeast(0) * 50).coerceAtMost(300)
    fun label(solvesToday: Int): String = when {
        solvesToday >= 6 -> "KICKOFF"; solvesToday >= 1 -> "STARTED"; else -> "READY"
    }
    fun remaining(solvesToday: Int): Int = (6 - solvesToday).coerceAtLeast(0)
}
