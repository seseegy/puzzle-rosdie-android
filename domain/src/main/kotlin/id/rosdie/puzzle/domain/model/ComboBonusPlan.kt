package id.rosdie.puzzle.domain.model

/** Bonus kombo: langkah benar berurutan naikkan bonus. */
object ComboBonusPlan {
    fun bonus(combo: Int): Int = when {
        combo <= 0 -> 0; combo == 1 -> 10; combo == 2 -> 25; combo == 3 -> 45; else -> 45 + (combo - 3) * 25
    }
    fun label(combo: Int): String = when {
        combo >= 5 -> "HOT"; combo >= 3 -> "WARM"; combo >= 1 -> "START"; else -> "NONE"
    }
}
