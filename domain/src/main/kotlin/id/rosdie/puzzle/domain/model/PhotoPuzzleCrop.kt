package id.rosdie.puzzle.domain.model

/** Potong foto: persegi tengah dan petak ubin dari ukuran foto. */
object PhotoPuzzleCrop {

    /** Sisi persegi tengah terbesar dari foto. */
    fun squareSide(width: Int, height: Int): Int =
        minOf(width, height).coerceAtLeast(0)

    /** Titik awal potong tengah: pasangan x dan y. */
    fun cropOrigin(width: Int, height: Int): Pair<Int, Int> {
        val side = squareSide(width, height)
        return ((width - side).coerceAtLeast(0) / 2) to ((height - side).coerceAtLeast(0) / 2)
    }

    /** Sisi satu ubin dalam piksel untuk papan [size]. */
    fun tileSide(width: Int, height: Int, size: Int): Int {
        if (size <= 0) return 0
        return squareSide(width, height) / size
    }

    /** Benar bila foto cukup besar untuk papan ini tanpa buram. */
    fun isSharpEnough(width: Int, height: Int, size: Int, minTilePx: Int = 120): Boolean =
        tileSide(width, height, size) >= minTilePx

    /** Ukuran papan terbesar yang masih tajam untuk foto ini. */
    fun maxSharpSize(width: Int, height: Int, minTilePx: Int = 120): Int {
        if (minTilePx <= 0) return 0
        return (squareSide(width, height) / minTilePx).coerceIn(0, 6)
    }
}
