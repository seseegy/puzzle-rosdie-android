package id.rosdie.puzzle.domain.model

/**
 * Mode penarik perhatian di Beranda: setelah layar diam, papan demo memutar
 * solusi solver berulang-ulang, berhenti sejenak di papan selesai, lalu mulai lagi.
 */
object AttractMode {
    const val IDLE_MS = 20_000L
    const val STEP_MS = 450L
    const val PAUSE_AT_SOLVED_MS = 2_200L
    const val DEMO_SIZE = 3
    const val DEMO_SEED = 20261220L

    fun shouldStart(idleMs: Long): Boolean = idleMs >= IDLE_MS

    /** Durasi satu putaran demo untuk solusi berisi [totalMoves] langkah. */
    fun cycleMs(totalMoves: Int): Long = totalMoves * STEP_MS + PAUSE_AT_SOLVED_MS

    /**
     * Bingkai demo pada [elapsedMs] sejak demo mulai. Bingkai terakhir
     * (papan selesai) ditahan selama jeda, lalu putaran mengulang.
     */
    fun frameAt(elapsedMs: Long, totalMoves: Int): Int {
        if (totalMoves <= 0) return 0
        val cycle = cycleMs(totalMoves)
        val t = ((elapsedMs % cycle) + cycle) % cycle
        val playMs = totalMoves * STEP_MS
        return if (t >= playMs) totalMoves else (t / STEP_MS).toInt()
    }
}
