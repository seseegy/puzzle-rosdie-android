package id.rosdie.puzzle.domain.model

/** Tetangga ubin: indeks sel atas, bawah, kiri, kanan pada papan. */
object TileNeighbors {

    /** Indeks tetangga sel [index] pada papan [size], urut naik. */
    fun neighbors(index: Int, size: Int): List<Int> {
        if (size <= 0 || index < 0 || index >= size * size) return emptyList()
        val row = index / size
        val col = index % size
        val result = mutableListOf<Int>()
        if (row > 0) result.add(index - size)
        if (col > 0) result.add(index - 1)
        if (col < size - 1) result.add(index + 1)
        if (row < size - 1) result.add(index + size)
        return result.sorted()
    }

    /** Benar bila dua sel bersebelahan. */
    fun areNeighbors(first: Int, second: Int, size: Int): Boolean =
        second in neighbors(first, size)

    /** Benar bila sel di sudut papan. */
    fun isCorner(index: Int, size: Int): Boolean =
        neighbors(index, size).size == 2
}
