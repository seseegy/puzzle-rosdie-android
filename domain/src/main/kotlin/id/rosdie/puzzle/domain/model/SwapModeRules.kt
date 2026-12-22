package id.rosdie.puzzle.domain.model

/** Mode tukar: tukar dua ubin mana pun, jumlah tukar terbatas. */
object SwapModeRules {

    fun swapLimit(size: Int): Int = when {
        size <= 3 -> 3
        size == 4 -> 5
        else -> 8
    }

    /** Benar bila tukar masih boleh. */
    fun canSwap(swapsUsed: Int, size: Int): Boolean = swapsUsed < swapLimit(size)

    /** Tukar ubin pada indeks [a] dan [b]. Papan baru dikembalikan. */
    fun swap(board: List<Int>, a: Int, b: Int): List<Int> {
        if (a !in board.indices || b !in board.indices || a == b) return board
        val copy = board.toMutableList()
        val t = copy[a]
        copy[a] = copy[b]
        copy[b] = t
        return copy
    }

    /** Biaya skor satu tukar. */
    fun swapCost(swapsUsed: Int): Int = 50 + swapsUsed.coerceAtLeast(0) * 25
}
