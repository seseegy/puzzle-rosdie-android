package id.rosdie.puzzle.domain.model

/** Benih hari ini: satu benih tetap untuk tiap hari dan ukuran papan. */
object SeedOfDay {

    /** Benih untuk hari ke-[epochDay] dan papan [size]. */
    fun seed(epochDay: Long, size: Int): Long =
        epochDay * 1000L + size.coerceIn(2, 6) * 77L

    /** Kode benih tampil, contoh D20454-4. */
    fun code(epochDay: Long, size: Int): String =
        "D" + epochDay + "-" + size.coerceIn(2, 6)

    /** Benar bila dua hari memakai benih sama untuk ukuran sama. */
    fun sameSeed(firstDay: Long, secondDay: Long, size: Int): Boolean =
        seed(firstDay, size) == seed(secondDay, size)
}
