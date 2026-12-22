package id.rosdie.puzzle.domain.model

/** Pengumum suara: kalimat singkat untuk pembaca layar. */
object VoiceAnnouncer {

    /** Nama posisi indeks pada papan, contoh baris 2 kolom 3. */
    fun positionName(index: Int, size: Int, english: Boolean): String {
        if (size <= 0 || index !in 0 until size * size) return ""
        val row = index / size + 1
        val col = index % size + 1
        return if (english) "row $row column $col" else "baris $row kolom $col"
    }

    /** Pengumuman satu gerak ubin. */
    fun moveAnnouncement(tile: Int, from: Int, to: Int, size: Int, english: Boolean): String {
        val fromName = positionName(from, size, english)
        val toName = positionName(to, size, english)
        if (fromName.isEmpty() || toName.isEmpty() || tile <= 0) return ""
        return if (english) {
            "Tile $tile moved from $fromName to $toName"
        } else {
            "Ubin $tile bergerak dari $fromName ke $toName"
        }
    }

    /** Pengumuman kemajuan papan. */
    fun progressAnnouncement(homeCount: Int, totalTiles: Int, english: Boolean): String {
        if (totalTiles <= 0) return ""
        val done = homeCount.coerceIn(0, totalTiles)
        return if (english) {
            "$done of $totalTiles tiles are home"
        } else {
            "$done dari $totalTiles ubin sudah di rumah"
        }
    }

    /** Pengumuman menang. */
    fun winAnnouncement(moves: Int, seconds: Int, english: Boolean): String =
        if (english) {
            "Solved in $moves moves and $seconds seconds"
        } else {
            "Selesai dalam $moves langkah dan $seconds detik"
        }
}
