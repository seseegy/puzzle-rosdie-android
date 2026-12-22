package id.rosdie.puzzle.domain.model

/** Ubin es: ubin beku tidak bisa bergerak sampai es mencair. */
object IceTiles {

    /** Langkah sampai cair untuk tingkat es [level] 1..3. */
    fun thawMoves(level: Int): Int = level.coerceIn(1, 3) * 5

    /** Benar bila ubin masih beku setelah [movesMade] langkah. */
    fun isFrozen(level: Int, movesMade: Int): Boolean =
        level > 0 && movesMade < thawMoves(level)

    /** Sisa langkah sampai cair, 0 bila sudah cair. */
    fun movesLeft(level: Int, movesMade: Int): Int =
        if (level <= 0) 0 else (thawMoves(level) - movesMade).coerceAtLeast(0)

    /** Ubin es awal: tiap ubin kelima membeku tingkat 1. */
    fun initialIce(size: Int): Map<Int, Int> {
        if (size < 2) return emptyMap()
        return (1 until size * size).filter { it % 5 == 0 }.associateWith { 1 }
    }
}
