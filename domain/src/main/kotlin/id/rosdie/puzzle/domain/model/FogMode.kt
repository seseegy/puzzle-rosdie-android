package id.rosdie.puzzle.domain.model

/** Mode kabut: tile terlihat hanya dalam radius dari kotak kosong. */
object FogMode {

    /** Jarak Manhattan antara dua indeks. */
    fun manhattan(a: Int, b: Int, size: Int): Int {
        if (size <= 0) return Int.MAX_VALUE
        val ar = a / size; val ac = a % size
        val br = b / size; val bc = b % size
        return kotlin.math.abs(ar - br) + kotlin.math.abs(ac - bc)
    }

    /** Indeks yang terlihat dengan [radius] dari kotak kosong di [blankIndex]. */
    fun visibleIndices(blankIndex: Int, size: Int, radius: Int): Set<Int> {
        if (size <= 0) return emptySet()
        val out = mutableSetOf<Int>()
        for (i in 0 until size * size) {
            if (manhattan(i, blankIndex, size) <= radius) out.add(i)
        }
        return out
    }

    /** Benar bila tile di [index] terlihat. */
    fun isVisible(index: Int, blankIndex: Int, size: Int, radius: Int): Boolean =
        manhattan(index, blankIndex, size) <= radius
}
