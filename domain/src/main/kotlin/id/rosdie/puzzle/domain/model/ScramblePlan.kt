package id.rosdie.puzzle.domain.model

/** Rencana acakan: urutan arah geser tetap dari benih, tanpa langkah balik. */
object ScramblePlan {

    /** Benar bila arah [b] adalah lawan arah [a]. 0 atas, 1 bawah, 2 kiri, 3 kanan. */
    fun isReverse(a: Int, b: Int): Boolean =
        (a == 0 && b == 1) || (a == 1 && b == 0) ||
            (a == 2 && b == 3) || (a == 3 && b == 2)

    /** Daftar arah acakan sebanyak [count] dari benih [seed]. */
    fun moves(seed: Long, count: Int): List<Int> {
        if (count <= 0) return emptyList()
        var state = seed and 0x7fffffffL
        if (state == 0L) state = 1L
        val result = mutableListOf<Int>()
        var previous = -1
        repeat(count) {
            state = (state * 1103515245L + 12345L) and 0x7fffffffL
            var direction = ((state shr 16) % 4).toInt()
            if (isReverse(previous, direction)) {
                direction = (direction + 1) % 4
            }
            result.add(direction)
            previous = direction
        }
        return result
    }

    /** Jumlah langkah acakan yang disarankan untuk papan [size]. */
    fun suggestedCount(size: Int): Int = when {
        size <= 2 -> 12
        size == 3 -> 40
        size == 4 -> 80
        else -> 140
    }
}
