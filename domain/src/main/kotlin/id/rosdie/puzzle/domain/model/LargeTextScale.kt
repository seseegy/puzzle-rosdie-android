package id.rosdie.puzzle.domain.model

/** Skala teks besar: tingkat ukuran teks untuk angka tile dan label. */
object LargeTextScale {

    enum class Level(val factor: Float) {
        NORMAL(1.0f), LARGE(1.25f), XLARGE(1.5f), HUGE(1.85f)
    }

    /** Ukuran teks (sp) untuk ukuran dasar pada tingkat. */
    fun sizeSp(baseSp: Float, level: Level): Float = baseSp * level.factor

    /** Benar bila ukuran hasil masih muat di tile selebar [tileWidthDp] untuk [digits] digit. */
    fun fits(baseSp: Float, level: Level, tileWidthDp: Float, digits: Int): Boolean {
        if (digits <= 0) return true
        val textWidth = sizeSp(baseSp, level) * 0.62f * digits
        return textWidth <= tileWidthDp * 0.9f
    }

    /** Tingkat terbesar yang masih muat. */
    fun largestFitting(baseSp: Float, tileWidthDp: Float, digits: Int): Level =
        Level.entries.lastOrNull { fits(baseSp, it, tileWidthDp, digits) } ?: Level.NORMAL
}
