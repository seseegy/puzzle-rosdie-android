package id.rosdie.puzzle.domain.model

/** Hadiah harian: rentetan panjang memberi hadiah besar di hari kelipatan. */
object DailyGift {

    /** Poin hadiah untuk rentetan [streak] hari. */
    fun giftForStreak(streak: Int): Int = when {
        streak <= 0 -> 0
        streak % 30 == 0 -> 500
        streak % 7 == 0 -> 100
        else -> 10 + (streak % 7) * 5
    }

    /** Hari lagi sampai hadiah mingguan berikutnya. */
    fun daysToWeeklyGift(streak: Int): Int {
        if (streak <= 0) return 7
        val rest = streak % 7
        return if (rest == 0) 7 else 7 - rest
    }

    /** Label besar hadiah. */
    fun label(streak: Int): String = when {
        giftForStreak(streak) >= 500 -> "grand"
        giftForStreak(streak) >= 100 -> "weekly"
        giftForStreak(streak) > 0 -> "daily"
        else -> "none"
    }
}
