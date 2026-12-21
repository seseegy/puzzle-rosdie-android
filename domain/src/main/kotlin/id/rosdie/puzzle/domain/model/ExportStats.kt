package id.rosdie.puzzle.domain.model

/** Ekspor statistik: bangun teks CSV dari riwayat permainan. */
object ExportStats {

    data class Row(
        val date: String,
        val size: Int,
        val moves: Int,
        val elapsedMs: Long,
        val stars: Int,
        val solved: Boolean,
    )

    const val HEADER = "date,size,moves,elapsed_ms,stars,solved"

    /** Satu baris CSV; koma pada tanggal diganti titik koma. */
    fun csvLine(row: Row): String {
        val date = row.date.replace(",", ";")
        return "$date,${row.size},${row.moves},${row.elapsedMs},${row.stars},${row.solved}"
    }

    /** Seluruh CSV dengan kepala dan baris data. */
    fun csv(rows: List<Row>): String =
        (listOf(HEADER) + rows.map { csvLine(it) }).joinToString("\n")

    /** Nama berkas ekspor dari tanggal. */
    fun fileName(date: String): String = "rosdie-stats-$date.csv"
}
