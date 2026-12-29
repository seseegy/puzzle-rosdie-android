package id.rosdie.puzzle.domain.model

/** Paket suara: level membuka paket bunyi baru. */
object SoundPackPlan {
    fun unlockedPacks(level: Int, totalPacks: Int): Int {
        if (totalPacks <= 0) return 0
        return (1 + level.coerceAtLeast(0) / 5).coerceAtMost(totalPacks)
    }
    fun levelForPack(packIndex: Int): Int = packIndex.coerceAtLeast(0) * 5
    fun isOpen(level: Int, packIndex: Int): Boolean = level >= levelForPack(packIndex)
}
