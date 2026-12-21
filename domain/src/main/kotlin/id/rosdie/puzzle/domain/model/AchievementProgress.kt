package id.rosdie.puzzle.domain.model

/** Kemajuan pencapaian: fraksi menuju target tiap pencapaian. */
object AchievementProgress {

    data class Goal(val id: String, val target: Int)

    /** Fraksi kemajuan 0..1 untuk nilai sekarang. */
    fun fraction(current: Int, target: Int): Float {
        if (target <= 0) return 1f
        return (current.toFloat() / target).coerceIn(0f, 1f)
    }

    /** Benar bila pencapaian terbuka. */
    fun unlocked(current: Int, target: Int): Boolean = target > 0 && current >= target

    /** Pencapaian terdekat yang belum terbuka dari daftar (id ke nilai sekarang). */
    fun nearest(goals: List<Goal>, values: Map<String, Int>): Goal? =
        goals.filter { !unlocked(values[it.id] ?: 0, it.target) }
            .maxByOrNull { fraction(values[it.id] ?: 0, it.target) }

    /** Sisa yang dibutuhkan untuk membuka pencapaian. */
    fun remaining(current: Int, target: Int): Int = maxOf(0, target - current)
}
