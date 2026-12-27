package id.rosdie.puzzle.domain.model

/** Tiket musim: tingkat dari poin musim. */
object SeasonPassPlan {
    fun tier(points: Int): String = when {
        points >= 1000 -> "GOLD"; points >= 600 -> "SILVER"; points >= 300 -> "BRONZE"; else -> "STARTER"
    }
    fun pointsToNext(points: Int): Int = when {
        points < 300 -> 300 - points; points < 600 -> 600 - points; points < 1000 -> 1000 - points; else -> 0
    }
    fun isGold(points: Int): Boolean = points >= 1000
}
