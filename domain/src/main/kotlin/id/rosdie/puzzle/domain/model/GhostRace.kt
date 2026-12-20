package id.rosdie.puzzle.domain.model

/**
 * Balapan hantu: solver menyelesaikan papan yang sama di latar belakang dan
 * papan hantu maju satu langkah tiap interval. Pemain harus selesai lebih dulu.
 */
object GhostRace {

    /** Interval langkah hantu (ms) per ukuran grid. */
    fun intervalMs(size: Int): Long = when (size) {
        2 -> 900L
        3 -> 700L
        4 -> 550L
        5 -> 450L
        6 -> 380L
        else -> 550L
    }

    /** Indeks langkah hantu pada waktu berjalan [elapsedMs] dari [totalMoves] langkah. */
    fun ghostIndexAt(elapsedMs: Long, totalMoves: Int, intervalMs: Long): Int {
        if (totalMoves <= 0 || intervalMs <= 0) return 0
        return (elapsedMs / intervalMs).toInt().coerceIn(0, totalMoves)
    }

    /** Kemajuan hantu 0..1. */
    fun progress(index: Int, totalMoves: Int): Float =
        if (totalMoves <= 0) 0f else index.coerceIn(0, totalMoves).toFloat() / totalMoves

    /** Benar bila hantu sudah menyelesaikan semua langkahnya. */
    fun ghostFinished(elapsedMs: Long, totalMoves: Int, intervalMs: Long): Boolean =
        totalMoves > 0 && ghostIndexAt(elapsedMs, totalMoves, intervalMs) >= totalMoves

    /** Papan hantu pada [index] dari daftar papan hantu (indeks 0 = papan awal). */
    fun boardAt(boards: List<List<Int>>, index: Int): List<Int>? =
        if (boards.isEmpty()) null else boards[index.coerceIn(0, boards.size - 1)]
}
