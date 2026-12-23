package id.rosdie.puzzle.domain.model

/** Bonus waktu: poin penuh di bawah target, turun lurus sampai nol di dua kali target. */
object TimeBonus {

    /** Bonus poin untuk waktu [elapsedSec] detik terhadap target [parSec]. */
    fun bonus(elapsedSec: Int, parSec: Int, maxBonus: Int = 500): Int {
        if (parSec <= 0 || maxBonus <= 0) return 0
        if (elapsedSec <= parSec) return maxBonus
        if (elapsedSec >= parSec * 2) return 0
        return maxBonus * (parSec * 2 - elapsedSec) / parSec
    }

    /** Label kecepatan hasil. */
    fun label(elapsedSec: Int, parSec: Int): String = when {
        parSec <= 0 -> "none"
        elapsedSec <= parSec / 2 -> "blazing"
        elapsedSec <= parSec -> "fast"
        elapsedSec < parSec * 2 -> "steady"
        else -> "slow"
    }

    /** Sisa detik sebelum bonus mulai turun. */
    fun secondsToDecay(elapsedSec: Int, parSec: Int): Int =
        (parSec - elapsedSec).coerceAtLeast(0)
}
