package id.rosdie.puzzle.domain.model

/** Variasi gerakan: ubin berbeda yang pernah digerakkan. */
object MoveVariety {

    /** Jumlah ubin berbeda pada daftar gerakan. */
    fun distinctTiles(moves: List<Int>): Int =
        moves.filter { it > 0 }.distinct().size

    /** Persen variasi dari total ubin. */
    fun varietyPercent(moves: List<Int>, totalTiles: Int): Int {
        if (totalTiles <= 0) return 0
        return distinctTiles(moves) * 100 / totalTiles
    }

    /** Benar bila variasi tinggi, minimal 75 persen. */
    fun isVaried(moves: List<Int>, totalTiles: Int): Boolean =
        varietyPercent(moves, totalTiles) >= 75

    /** Ubin yang paling sering digerakkan, atau -1. */
    fun mostMoved(moves: List<Int>): Int =
        moves.filter { it > 0 }.groupingBy { it }.eachCount()
            .maxByOrNull { it.value }?.key ?: -1
}
