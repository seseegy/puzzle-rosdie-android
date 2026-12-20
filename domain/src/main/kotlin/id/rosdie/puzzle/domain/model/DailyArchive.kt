package id.rosdie.puzzle.domain.model

/**
 * Arsip Puzzle Harian: kunci tanggal yyyymmdd yang bisa dimainkan ulang.
 * Tanggal masa depan dan tanggal tidak valid tidak bisa dimainkan.
 */
object DailyArchive {

    /** Benar bila [key] adalah tanggal kalender yang valid. */
    fun isValidKey(key: Int): Boolean {
        val year = key / 10_000
        val month = key / 100 % 100
        val day = key % 100
        if (year !in 2000..2100 || month !in 1..12) return false
        return day in 1..daysInMonth(year, month)
    }

    /** Benar bila [key] valid dan tidak berada di masa depan dari [todayKey]. */
    fun isPlayable(key: Int, todayKey: Int): Boolean = isValidKey(key) && key <= todayKey

    /** Selisih hari dari [key] ke [todayKey] (0 untuk hari ini). */
    fun daysAgo(key: Int, todayKey: Int): Int =
        daysFromCivil(todayKey / 10_000, todayKey / 100 % 100, todayKey % 100) -
            daysFromCivil(key / 10_000, key / 100 % 100, key % 100)

    fun daysInMonth(year: Int, month: Int): Int = when (month) {
        1, 3, 5, 7, 8, 10, 12 -> 31
        4, 6, 9, 11 -> 30
        2 -> if (isLeap(year)) 29 else 28
        else -> 0
    }

    fun isLeap(year: Int): Boolean = year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)

    /** Hari sejak 1970-01-01 (algoritma days_from_civil Howard Hinnant). */
    fun daysFromCivil(y: Int, m: Int, d: Int): Int {
        val yy = if (m <= 2) y - 1 else y
        val era = (if (yy >= 0) yy else yy - 399) / 400
        val yoe = yy - era * 400
        val mp = (m + 9) % 12
        val doy = (153 * mp + 2) / 5 + d - 1
        val doe = yoe * 365 + yoe / 4 - yoe / 100 + doy
        return era * 146097 + doe - 719468
    }
}
