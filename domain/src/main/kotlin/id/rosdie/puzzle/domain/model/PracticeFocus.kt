package id.rosdie.puzzle.domain.model

/** Fokus latihan: pilih latihan dari angka permainan terakhir. */
object PracticeFocus {

    /** Nama latihan yang disarankan. */
    fun suggest(undos: Int, hints: Int, seconds: Int, moves: Int): String = when {
        hints >= 3 -> "SOLVER_STUDY"
        undos >= 5 -> "PLANNING"
        seconds > 600 -> "SPEED"
        moves > 200 -> "EFFICIENCY"
        else -> "FREE_PLAY"
    }

    /** Menit latihan yang disarankan untuk fokus ini. */
    fun minutes(focus: String): Int = when (focus) {
        "SOLVER_STUDY" -> 10
        "PLANNING" -> 8
        "SPEED" -> 5
        "EFFICIENCY" -> 8
        else -> 15
    }
}
