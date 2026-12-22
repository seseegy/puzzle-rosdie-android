package id.rosdie.puzzle.domain.model

/** Tempo suara: langkah per menit menjadi tempo dan jeda bunyi. */
object SoundTempo {

    /** Tempo bpm dari langkah per menit, dibatasi 60..180. */
    fun bpm(movesPerMinute: Int): Int =
        (60 + movesPerMinute.coerceAtLeast(0)).coerceIn(60, 180)

    /** Jeda antar bunyi dalam milidetik pada tempo ini. */
    fun intervalMs(movesPerMinute: Int): Int = 60000 / bpm(movesPerMinute)

    /** Nama zona tempo. */
    fun zone(movesPerMinute: Int): String = when {
        movesPerMinute < 15 -> "calm"
        movesPerMinute < 40 -> "steady"
        movesPerMinute < 70 -> "brisk"
        else -> "fever"
    }

    /** Benar bila tempo naik cukup untuk memberi aksen bunyi. */
    fun shouldAccent(previousMovesPerMinute: Int, movesPerMinute: Int): Boolean =
        movesPerMinute - previousMovesPerMinute >= 15
}
