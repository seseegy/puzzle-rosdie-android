package id.rosdie.puzzle.domain.model

/** Kode cek papan: sidik jari pendek dari susunan ubin. */
object BoardChecksum {

    /** Nilai cek 0 sampai 99999 dari susunan papan. */
    fun checksum(board: List<Int>): Int {
        var hash = 0
        for (tile in board) {
            hash = (hash * 31 + tile) % 100000
        }
        return hash
    }

    /** Kode tampil, contoh PR-31806. */
    fun code(board: List<Int>): String =
        "PR-" + checksum(board).toString().padStart(5, '0')

    /** Benar bila kode cocok dengan papan. */
    fun matches(board: List<Int>, code: String): Boolean =
        code(board) == code.trim().uppercase()

    /** Benar bila dua papan punya susunan sama persis. */
    fun sameBoard(first: List<Int>, second: List<Int>): Boolean =
        first == second && checksum(first) == checksum(second)
}
