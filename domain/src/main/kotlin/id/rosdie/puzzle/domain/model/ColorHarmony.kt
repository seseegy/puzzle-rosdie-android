package id.rosdie.puzzle.domain.model

/** Harmoni warna: turunkan rona palet dari warna dasar. */
object ColorHarmony {

    enum class Scheme { ANALOGOUS, COMPLEMENTARY, TRIADIC, MONOCHROME }

    /** Rona 0..359 untuk [count] warna menurut skema. */
    fun hues(baseHue: Int, scheme: Scheme, count: Int): List<Int> {
        if (count <= 0) return emptyList()
        val base = ((baseHue % 360) + 360) % 360
        return (0 until count).map { i ->
            val offset = when (scheme) {
                Scheme.ANALOGOUS -> i * 30
                Scheme.COMPLEMENTARY -> if (i % 2 == 0) (i / 2) * 20 else 180 + (i / 2) * 20
                Scheme.TRIADIC -> (i % 3) * 120 + (i / 3) * 15
                Scheme.MONOCHROME -> 0
            }
            (base + offset) % 360
        }
    }

    /** Kecerahan 0..100 untuk ubin ke-[index] dari [count]. */
    fun lightness(index: Int, count: Int, scheme: Scheme): Int {
        if (count <= 1) return 55
        val step = when (scheme) {
            Scheme.MONOCHROME -> 45
            else -> 25
        }
        val start = 55 - step / 2
        return start + step * index.coerceIn(0, count - 1) / (count - 1)
    }

    /** Benar bila dua rona saling melengkapi. */
    fun isComplementary(a: Int, b: Int): Boolean {
        val diff = kotlin.math.abs(((a - b) % 360 + 360) % 360)
        return diff in 170..190
    }
}
