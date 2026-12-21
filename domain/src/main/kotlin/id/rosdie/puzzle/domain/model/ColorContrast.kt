package id.rosdie.puzzle.domain.model

/** Kontras warna: rasio kontras WCAG antara warna tile dan teksnya. */
object ColorContrast {

    /** Luminansi relatif warna ARGB. */
    fun luminance(argb: Int): Double {
        fun channel(c: Int): Double {
            val s = c / 255.0
            return if (s <= 0.03928) s / 12.92 else Math.pow((s + 0.055) / 1.055, 2.4)
        }
        val r = channel((argb shr 16) and 0xFF)
        val g = channel((argb shr 8) and 0xFF)
        val b = channel(argb and 0xFF)
        return 0.2126 * r + 0.7152 * g + 0.0722 * b
    }

    /** Rasio kontras 1..21 antara dua warna. */
    fun ratio(a: Int, b: Int): Double {
        val la = luminance(a)
        val lb = luminance(b)
        val light = maxOf(la, lb)
        val dark = minOf(la, lb)
        return (light + 0.05) / (dark + 0.05)
    }

    /** Benar bila kontras memenuhi WCAG AA untuk teks biasa (4.5). */
    fun passesAA(a: Int, b: Int): Boolean = ratio(a, b) >= 4.5

    /** Warna teks yang lebih terbaca di atas [background]: hitam atau putih. */
    fun bestTextOn(background: Int): Int =
        if (ratio(background, 0xFF000000.toInt()) >= ratio(background, 0xFFFFFFFF.toInt())) 0xFF000000.toInt() else 0xFFFFFFFF.toInt()
}
