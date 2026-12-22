package id.rosdie.puzzle.domain.model

/** Pelatih langkah solver: jelaskan mengapa ubin berikutnya bergerak. */
object SolverStepCoach {

    enum class Reason { TO_HOME, FREE_ROW, OPEN_PATH, AVOID_LOOP, SETUP_CORNER }

    /** Alasan gerak ubin [tile] dari [from] ke [to] pada papan [size]. */
    fun reason(tile: Int, from: Int, to: Int, size: Int): Reason {
        if (size <= 0 || tile <= 0) return Reason.OPEN_PATH
        val home = tile - 1
        if (to == home) return Reason.TO_HOME
        val homeRow = home / size
        val fromRow = from / size
        val toRow = to / size
        if (homeRow == 0 && (from % size == 0 || from % size == size - 1)) return Reason.SETUP_CORNER
        if (fromRow == homeRow && toRow != homeRow) return Reason.FREE_ROW
        val distFrom = kotlin.math.abs(from / size - homeRow) + kotlin.math.abs(from % size - home % size)
        val distTo = kotlin.math.abs(to / size - homeRow) + kotlin.math.abs(to % size - home % size)
        return if (distTo < distFrom) Reason.OPEN_PATH else Reason.AVOID_LOOP
    }

    /** Skor kualitas langkah: 3 ke rumah, 2 mendekat, 1 lain, 0 menjauh jauh. */
    fun quality(tile: Int, from: Int, to: Int, size: Int): Int {
        if (size <= 0 || tile <= 0) return 0
        val home = tile - 1
        if (to == home) return 3
        fun dist(p: Int) = kotlin.math.abs(p / size - home / size) + kotlin.math.abs(p % size - home % size)
        val d = dist(from) - dist(to)
        return when {
            d > 0 -> 2
            d == 0 -> 1
            else -> 0
        }
    }
}
