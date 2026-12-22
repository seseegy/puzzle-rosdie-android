package id.rosdie.puzzle.domain.model

/** Daftar latihan: antrean latihan pendek dengan kemajuan. */
data class PracticePlaylist(val drills: List<String>, val index: Int = 0) {

    val current: String? get() = drills.getOrNull(index)
    val finished: Boolean get() = index >= drills.size

    /** Maju ke latihan berikutnya. */
    fun advance(): PracticePlaylist =
        if (finished) this else copy(index = index + 1)

    /** Persen selesai 0..100. */
    fun percent(): Int =
        if (drills.isEmpty()) 100 else index.coerceIn(0, drills.size) * 100 / drills.size

    companion object {
        /** Daftar pemanasan bawaan menurut ukuran papan. */
        fun warmUp(size: Int): PracticePlaylist {
            val drills = mutableListOf("row-1", "row-2", "corners")
            if (size >= 4) drills.add("last-two-rows")
            if (size >= 5) drills.add("full-board")
            return PracticePlaylist(drills)
        }
    }
}
