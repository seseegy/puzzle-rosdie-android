package id.rosdie.puzzle.domain.model

/** Tonggak kemenangan: target jumlah selesai yang makin besar. */
object SolveMilestones {

    val milestones = listOf(1, 5, 10, 25, 50, 100, 250, 500, 1000)

    /** Jumlah tonggak yang sudah dicapai. */
    fun reached(solves: Int): Int = milestones.count { solves >= it }

    /** Tonggak berikutnya, atau -1 bila semua tercapai. */
    fun next(solves: Int): Int = milestones.firstOrNull { solves < it } ?: -1

    /** Selesai lagi untuk tonggak berikutnya, 0 bila semua tercapai. */
    fun remaining(solves: Int): Int {
        val target = next(solves)
        return if (target < 0) 0 else target - solves.coerceAtLeast(0)
    }

    /** Persen jalan dari tonggak terakhir ke tonggak berikutnya. */
    fun progressPercent(solves: Int): Int {
        val target = next(solves)
        if (target < 0) return 100
        val previous = milestones.lastOrNull { solves >= it } ?: 0
        val span = target - previous
        if (span <= 0) return 100
        return (solves.coerceAtLeast(0) - previous) * 100 / span
    }
}
