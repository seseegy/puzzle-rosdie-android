package id.rosdie.puzzle.domain.model

import kotlin.random.Random

/**
 * Latihan baris: papan yang baris di atas [targetRow] sudah selesai, dan hanya
 * subgrid dari [targetRow] ke bawah yang diacak. Pengacakan memakai langkah legal
 * dari papan selesai, jadi papan latihan selalu bisa diselesaikan.
 */
object RowDrills {

    /** Baris yang bisa dilatih untuk ukuran grid ini (baris terakhir tidak dilatih sendiri). */
    fun drillRows(size: Int): List<Int> = (0..size - 2).toList()

    /** Baris latihan berikutnya, atau null bila [row] adalah baris latihan terakhir. */
    fun nextRow(row: Int, size: Int): Int? = if (row + 1 <= size - 2) row + 1 else null

    /** Benar bila semua tile pada [row] berada di posisi tujuan. */
    fun isRowComplete(tiles: List<Int>, size: Int, row: Int): Boolean {
        if (row !in 0 until size) return false
        for (col in 0 until size) {
            if (tiles[row * size + col] != row * size + col + 1) return false
        }
        return true
    }

    /**
     * Papan latihan untuk [targetRow]. Baris di atas target tetap selesai,
     * baris target belum selesai, dan papan selalu solvable.
     */
    fun generate(size: Int, targetRow: Int, seed: Long): List<Int> {
        require(size in 2..6) { "Ukuran grid tidak didukung: $size" }
        require(targetRow in drillRows(size)) { "Baris latihan tidak valid: $targetRow" }
        var attempt = 0
        while (true) {
            val board = scramble(size, targetRow, seed + attempt)
            if (!isRowComplete(board, size, targetRow)) return board
            attempt++
        }
    }

    private fun scramble(size: Int, targetRow: Int, seed: Long): List<Int> {
        val random = Random(seed)
        val cells = IntArray(size * size) { if (it == size * size - 1) 0 else it + 1 }
        var blank = size * size - 1
        var previousBlank = -1
        val steps = size * size * 4
        repeat(steps) {
            val row = blank / size
            val col = blank % size
            val options = ArrayList<Int>(4)
            if (row > targetRow) options += blank - size
            if (row < size - 1) options += blank + size
            if (col > 0) options += blank - 1
            if (col < size - 1) options += blank + 1
            val choices = options.filter { it != previousBlank }.ifEmpty { options }
            val next = choices[random.nextInt(choices.size)]
            cells[blank] = cells[next]
            cells[next] = 0
            previousBlank = blank
            blank = next
        }
        return cells.toList()
    }
}
