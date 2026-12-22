package id.rosdie.puzzle.domain.model

/** Jejak pelangi: warna jejak memudar untuk ubin yang baru bergerak. */
object RainbowTrail {

    const val MAX_TRAIL = 7

    /** Warna ARGB pelangi untuk urutan jejak 0..6. */
    fun color(step: Int): Long {
        val palette = listOf(
            0xFFFF0000, 0xFFFF7F00, 0xFFFFFF00, 0xFF00C853,
            0xFF2962FF, 0xFF6200EA, 0xFFAA00FF
        )
        return palette[step.coerceIn(0, MAX_TRAIL - 1)]
    }

    /** Alpha 0..255: jejak terbaru paling terang. */
    fun alpha(age: Int): Int = when {
        age <= 0 -> 255
        age >= MAX_TRAIL -> 0
        else -> 255 - age * 36
    }

    /** Tambah sel ke jejak, yang tertua dibuang. */
    fun push(trail: List<Int>, cell: Int): List<Int> =
        (listOf(cell) + trail.filter { it != cell }).take(MAX_TRAIL)
}
