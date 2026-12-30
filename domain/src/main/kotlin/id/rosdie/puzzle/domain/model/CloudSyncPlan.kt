package id.rosdie.puzzle.domain.model

/** Sinkron awan: kirim hanya saat daring dan ada data. */
object CloudSyncPlan {
    fun shouldSync(online: Boolean, pendingItems: Int): Boolean = online && pendingItems > 0
    fun label(online: Boolean, pendingItems: Int): String = when {
        pendingItems <= 0 -> "SYNCED"; !online -> "OFFLINE"; else -> "PENDING"
    }
    fun batchSize(pendingItems: Int): Int = pendingItems.coerceIn(0, 50)
}
