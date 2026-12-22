package id.rosdie.puzzle.domain.model

/** Ubin bom: satu ubin harus pulang sebelum hitung mundur habis. */
data class BombTile(val tile: Int, val movesLeft: Int) {

    enum class State { TICKING, DEFUSED, EXPLODED }

    /** Keadaan bom dari papan saat ini. */
    fun state(board: List<Int>): State = when {
        board.getOrNull(tile - 1) == tile -> State.DEFUSED
        movesLeft <= 0 -> State.EXPLODED
        else -> State.TICKING
    }

    /** Satu langkah berlalu. */
    fun tick(): BombTile = copy(movesLeft = (movesLeft - 1).coerceAtLeast(0))

    /** Bonus skor dari sisa langkah saat bom jinak. */
    fun defuseBonus(): Int = movesLeft.coerceAtLeast(0) * 20

    companion object {
        /** Bom awal: ubin tengah, waktu menurut ukuran papan. */
        fun forSize(size: Int): BombTile {
            val tile = if (size < 2) 1 else (size * size) / 2
            return BombTile(tile, size * 10)
        }
    }
}
