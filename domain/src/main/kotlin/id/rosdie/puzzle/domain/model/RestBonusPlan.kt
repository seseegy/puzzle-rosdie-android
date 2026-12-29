package id.rosdie.puzzle.domain.model

/** Bonus istirahat: kembali main sesudah jeda dapat bonus. */
object RestBonusPlan {
    fun bonus(hoursAway: Int): Int = when {
        hoursAway < 4 -> 0; hoursAway < 12 -> 20; hoursAway < 24 -> 40; else -> 60
    }
    fun label(hoursAway: Int): String = when {
        hoursAway >= 24 -> "BACK"; hoursAway >= 4 -> "RESTED"; else -> "NONE"
    }
}
