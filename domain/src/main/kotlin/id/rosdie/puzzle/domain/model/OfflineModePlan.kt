package id.rosdie.puzzle.domain.model

/** Mode luring: fitur daring mati saat luring. */
object OfflineModePlan {
    fun canUse(onlineOnly: Boolean, online: Boolean): Boolean = !onlineOnly || online
    fun label(online: Boolean): String = if (online) "ONLINE" else "OFFLINE"
    fun availableCount(online: Boolean, totalFeatures: Int, onlineOnlyFeatures: Int): Int =
        if (online) totalFeatures.coerceAtLeast(0)
        else (totalFeatures - onlineOnlyFeatures).coerceAtLeast(0)
}
