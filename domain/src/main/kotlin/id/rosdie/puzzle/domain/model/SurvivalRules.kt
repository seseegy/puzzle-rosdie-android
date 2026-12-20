package id.rosdie.puzzle.domain.model

/**
 * Aturan mode Bertahan: waktu mulai terbatas, dan tiap baris yang baru selesai
 * menambah waktu. Bonus hanya diberikan saat jumlah baris selesai melewati
 * rekor terbaik permainan ini, jadi merusak lalu memperbaiki baris yang sama
 * tidak memberi bonus lagi.
 */
object SurvivalRules {

    fun baseBudgetSeconds(gridSize: Int): Long = when (gridSize) {
        2 -> 20L
        3 -> 45L
        4 -> 120L
        5 -> 240L
        6 -> 360L
        else -> throw IllegalArgumentException("Ukuran grid tidak didukung: $gridSize")
    }

    fun rowBonusSeconds(gridSize: Int): Long = when (gridSize) {
        2 -> 5L
        3 -> 10L
        4 -> 20L
        5 -> 30L
        6 -> 45L
        else -> throw IllegalArgumentException("Ukuran grid tidak didukung: $gridSize")
    }

    /** Bonus detik untuk kemajuan dari [bestRows] ke [currentRows] baris selesai. */
    fun bonusSeconds(gridSize: Int, bestRows: Int, currentRows: Int): Long {
        val gained = (currentRows - bestRows).coerceAtLeast(0)
        return gained * rowBonusSeconds(gridSize)
    }

    /** Total anggaran waktu (ms) termasuk bonus yang sudah terkumpul. */
    fun budgetMs(gridSize: Int, bonusMs: Long): Long = baseBudgetSeconds(gridSize) * 1000 + bonusMs

    /** Sisa waktu (ms) untuk waktu berjalan [elapsedMs]. */
    fun remainingMs(gridSize: Int, bonusMs: Long, elapsedMs: Long): Long =
        (budgetMs(gridSize, bonusMs) - elapsedMs).coerceAtLeast(0)
}
