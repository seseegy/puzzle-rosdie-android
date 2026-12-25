package id.rosdie.puzzle.domain.model

/** Pengingat istirahat: saran rehat dari menit bermain tanpa jeda. */
object RestReminder {

    /** Benar bila istirahat disarankan, 45 menit atau lebih. */
    fun shouldRest(minutesWithoutBreak: Int): Boolean =
        minutesWithoutBreak >= 45

    /** Menit sampai istirahat disarankan. */
    fun minutesUntilRest(minutesWithoutBreak: Int): Int =
        (45 - minutesWithoutBreak).coerceAtLeast(0)

    /** Lama istirahat saran dalam menit. */
    fun restMinutes(minutesWithoutBreak: Int): Int = when {
        minutesWithoutBreak >= 90 -> 15
        minutesWithoutBreak >= 45 -> 5
        else -> 0
    }

    /** Label keadaan istirahat. */
    fun label(minutesWithoutBreak: Int): String = when {
        minutesWithoutBreak >= 90 -> "LONG_BREAK"
        minutesWithoutBreak >= 45 -> "SHORT_BREAK"
        else -> "PLAY"
    }
}
