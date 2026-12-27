package id.rosdie.puzzle.domain.model

/** Jadwal mode malam: tema dari jam hari. */
object NightModeSchedule {
    fun isNight(hour: Int): Boolean {
        val h = ((hour % 24) + 24) % 24
        return h >= 19 || h < 6
    }
    fun themeName(hour: Int): String = if (isNight(hour)) "NIGHT" else "DAY"
    fun hoursUntilNight(hour: Int): Int {
        val h = ((hour % 24) + 24) % 24
        return if (isNight(h)) 0 else 19 - h
    }
}
