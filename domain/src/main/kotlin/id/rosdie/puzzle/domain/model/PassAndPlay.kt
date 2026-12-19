package id.rosdie.puzzle.domain.model

/**
 * Mode dua pemain bergantian di satu papan. Pemain 1 bergerak pertama.
 * Giliran berganti setelah setiap aksi gerakan (ketuk barisan tetap satu giliran,
 * walau beberapa tile bergeser). Pemain yang membuat gerakan penyelesaian menang.
 */
object PassAndPlay {
    const val PLAYER_ONE = 1
    const val PLAYER_TWO = 2

    /** Pemain berikutnya setelah [current] (1 atau 2). */
    fun nextPlayer(current: Int): Int {
        require(current == PLAYER_ONE || current == PLAYER_TWO) { "Pemain tidak valid: $current" }
        return if (current == PLAYER_ONE) PLAYER_TWO else PLAYER_ONE
    }

    /** Pemain yang bergerak pada aksi ke-[actionIndex] (0-based, Pemain 1 pertama). */
    fun playerForActionIndex(actionIndex: Int): Int {
        require(actionIndex >= 0) { "Indeks aksi tidak valid: $actionIndex" }
        return if (actionIndex % 2 == 0) PLAYER_ONE else PLAYER_TWO
    }

    /** Pemenang bila papan selesai setelah [actionCount] aksi gerakan. */
    fun winnerForActionCount(actionCount: Int): Int {
        require(actionCount >= 1) { "Belum ada aksi gerakan" }
        return playerForActionIndex(actionCount - 1)
    }

    /** Persentase langkah satu pemain dari total langkah kedua pemain. */
    fun moveSharePercent(playerMoves: Int, totalMoves: Int): Int {
        if (totalMoves <= 0) return 0
        return (playerMoves.coerceIn(0, totalMoves) * 100 / totalMoves)
    }
}
