package id.rosdie.puzzle.domain.model

/** Kalender rentetan: hitung rentetan dari hari yang dimainkan. */
object StreakCalendar {

    /** Rentetan saat ini berakhir pada hari ini atau kemarin. */
    fun currentStreak(playedDays: Set<Long>, today: Long): Int {
        var day = when {
            today in playedDays -> today
            today - 1 in playedDays -> today - 1
            else -> return 0
        }
        var streak = 0
        while (day in playedDays) {
            streak++
            day--
        }
        return streak
    }

    /** Rentetan terpanjang dalam riwayat. */
    fun longestStreak(playedDays: Set<Long>): Int {
        if (playedDays.isEmpty()) return 0
        var best = 1
        for (day in playedDays) {
            if (day - 1 in playedDays) continue
            var length = 1
            var next = day + 1
            while (next in playedDays) {
                length++
                next++
            }
            if (length > best) best = length
        }
        return best
    }

    /** Hari bolong dalam [window] hari terakhir termasuk hari ini. */
    fun missedDays(playedDays: Set<Long>, today: Long, window: Int): List<Long> {
        if (window <= 0) return emptyList()
        return (today - window + 1..today).filter { it !in playedDays }
    }

    /** Persen hari bermain dalam jendela, 0..100. */
    fun adherencePercent(playedDays: Set<Long>, today: Long, window: Int): Int {
        if (window <= 0) return 0
        val missed = missedDays(playedDays, today, window).size
        return (window - missed) * 100 / window
    }
}
