package id.rosdie.puzzle.domain.model

/** Rencana pengingat: satu pengingat per hari, hormati jam tenang. */
object DailyReminderPlan {

    /** Jam tenang mulai 22:00 sampai 06:59. */
    fun isQuietHour(hour: Int): Boolean = hour >= 22 || hour < 7

    /** Jam pengingat aman: geser jam tenang ke 07:00. */
    fun safeHour(preferredHour: Int): Int {
        val h = preferredHour.coerceIn(0, 23)
        return if (isQuietHour(h)) 7 else h
    }

    /** Perlu pengingat bila puzzle hari ini belum selesai dan jam sudah lewat. */
    fun shouldRemind(hour: Int, preferredHour: Int, solvedToday: Boolean, remindedToday: Boolean): Boolean {
        if (solvedToday || remindedToday) return false
        if (isQuietHour(hour.coerceIn(0, 23))) return false
        return hour >= safeHour(preferredHour)
    }

    /** Menit sampai pengingat berikutnya dari jam dan menit saat ini. */
    fun minutesUntil(hour: Int, minute: Int, preferredHour: Int): Int {
        val now = hour.coerceIn(0, 23) * 60 + minute.coerceIn(0, 59)
        val target = safeHour(preferredHour) * 60
        val diff = target - now
        return if (diff > 0) diff else diff + 24 * 60
    }
}
