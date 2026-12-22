package id.rosdie.puzzle.domain.model

/** Ubin portal: dua sel portal terhubung. Ubin yang masuk keluar di pasangan. */
object PortalTiles {

    /** Pasangan portal untuk papan [size]: sudut kiri atas dan kanan bawah. */
    fun pair(size: Int): Pair<Int, Int> {
        if (size < 2) return 0 to 0
        return 0 to (size * size - 1)
    }

    /** Sel keluar untuk sel masuk, atau sel itu sendiri bila bukan portal. */
    fun exitOf(cell: Int, size: Int): Int {
        val (a, b) = pair(size)
        return when (cell) {
            a -> b
            b -> a
            else -> cell
        }
    }

    fun isPortal(cell: Int, size: Int): Boolean {
        val (a, b) = pair(size)
        return size >= 2 && (cell == a || cell == b)
    }

    /** Jarak langkah dengan portal: jarak biasa atau lewat portal. */
    fun distance(from: Int, to: Int, size: Int): Int {
        if (size <= 0) return 0
        fun manhattan(p: Int, q: Int) =
            kotlin.math.abs(p / size - q / size) + kotlin.math.abs(p % size - q % size)
        val direct = manhattan(from, to)
        val (a, b) = pair(size)
        val viaA = manhattan(from, a) + 1 + manhattan(b, to)
        val viaB = manhattan(from, b) + 1 + manhattan(a, to)
        return minOf(direct, viaA, viaB)
    }
}
