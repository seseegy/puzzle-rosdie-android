package id.rosdie.puzzle.domain.model

/** Pilih huruf: nama huruf dan skala teks ubin. */
object FontChoicePlan {
    fun fontName(index: Int): String = when (index.coerceIn(0, 3)) {
        0 -> "ROUND"; 1 -> "BOLD"; 2 -> "SERIF"; else -> "MONO"
    }
    fun textScalePercent(index: Int): Int = if (index == 2) 95 else 100
    fun count(): Int = 4
}
