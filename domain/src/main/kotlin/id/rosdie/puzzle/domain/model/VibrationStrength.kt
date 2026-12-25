package id.rosdie.puzzle.domain.model

/** Kekuatan getar: lama getar milidetik per kejadian dan tingkat. */
object VibrationStrength {

    /** Lama getar dasar per kejadian. */
    fun baseMillis(event: String): Int = when (event) {
        "MOVE" -> 10
        "HOME" -> 30
        "WIN" -> 120
        "ERROR" -> 60
        else -> 0
    }

    /** Lama getar akhir. Tingkat 0 mati, 1 lembut, 2 normal, 3 kuat. */
    fun millis(event: String, level: Int): Int {
        val factor = when (level) {
            0 -> 0
            1 -> 1
            2 -> 2
            else -> 3
        }
        return baseMillis(event) * factor / 2
    }

    /** Benar bila getar aktif pada tingkat ini. */
    fun isEnabled(level: Int): Boolean = level > 0
}
