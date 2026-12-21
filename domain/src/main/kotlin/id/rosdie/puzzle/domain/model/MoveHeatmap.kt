package id.rosdie.puzzle.domain.model

/** Peta panas gerakan: hitung frekuensi gerakan tiap tile. */
object MoveHeatmap {

    /** Frekuensi gerakan per nilai tile dari daftar tile yang digerakkan. */
    fun frequencies(movedTiles: List<Int>): Map<Int, Int> {
        val out = mutableMapOf<Int, Int>()
        for (t in movedTiles) out[t] = (out[t] ?: 0) + 1
        return out
    }

    /** Tile yang paling sering digerakkan, atau null bila kosong. */
    fun hottest(movedTiles: List<Int>): Int? {
        val f = frequencies(movedTiles)
        return f.maxByOrNull { it.value }?.key
    }

    /** Intensitas 0..1 untuk tile terhadap tile terpanas. */
    fun intensity(tile: Int, movedTiles: List<Int>): Float {
        val f = frequencies(movedTiles)
        val max = f.values.maxOrNull() ?: return 0f
        if (max == 0) return 0f
        return (f[tile] ?: 0).toFloat() / max
    }
}
