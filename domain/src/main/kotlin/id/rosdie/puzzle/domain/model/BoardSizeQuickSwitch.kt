package id.rosdie.puzzle.domain.model

/** Ganti ukuran cepat: siklus ukuran papan 2 sampai 6 dari layar permainan. */
object BoardSizeQuickSwitch {

    val sizes: List<Int> = listOf(2, 3, 4, 5, 6)

    fun next(current: Int): Int {
        val i = sizes.indexOf(current)
        return if (i < 0) 4 else sizes[(i + 1) % sizes.size]
    }

    fun previous(current: Int): Int {
        val i = sizes.indexOf(current)
        return if (i < 0) 4 else sizes[(i - 1 + sizes.size) % sizes.size]
    }

    /** Label singkat, contoh 4x4. */
    fun label(size: Int): String = if (size in sizes) "${size}x$size" else "4x4"

    /** Benar bila ganti ukuran perlu konfirmasi karena permainan berjalan. */
    fun needsConfirm(moves: Int, solved: Boolean): Boolean = moves > 0 && !solved
}
