package id.rosdie.puzzle.domain.model

import kotlin.math.pow

/** Tema warna tile angka. */
enum class TileTheme { CLASSIC, NEON, PASTEL, MONO }

/**
 * Palet tile per tema. Warna dinyatakan sebagai ARGB agar bisa diuji kontrasnya
 * di domain tanpa tipe Android. Semua pasangan warna tile dan teks memenuhi
 * rasio kontras WCAG minimal 4,5:1 di tema terang dan gelap.
 */
object TileThemes {

    fun tileArgb(theme: TileTheme, dark: Boolean): Long = when (theme) {
        TileTheme.CLASSIC -> if (dark) 0xFF1D4ED8 else 0xFF2563EB
        TileTheme.NEON -> if (dark) 0xFF00B8D4 else 0xFF00E5FF
        TileTheme.PASTEL -> if (dark) 0xFF93C5FD else 0xFFBFE3FF
        TileTheme.MONO -> if (dark) 0xFFE2E8F0 else 0xFF334155
    }

    fun textArgb(theme: TileTheme, dark: Boolean): Long = when (theme) {
        TileTheme.CLASSIC -> 0xFFFFFFFF
        TileTheme.NEON -> 0xFF06202B
        TileTheme.PASTEL -> 0xFF1E3A8A
        TileTheme.MONO -> if (dark) 0xFF0F172A else 0xFFFFFFFF
    }

    /** Luminansi relatif sRGB (0..1) dari warna ARGB. */
    fun luminance(argb: Long): Double {
        fun channel(shift: Int): Double {
            val c = ((argb shr shift) and 0xFF).toDouble() / 255.0
            return if (c <= 0.03928) c / 12.92 else ((c + 0.055) / 1.055).pow(2.4)
        }
        return 0.2126 * channel(16) + 0.7152 * channel(8) + 0.0722 * channel(0)
    }

    /** Rasio kontras WCAG antara dua warna ARGB (1..21). */
    fun contrastRatio(a: Long, b: Long): Double {
        val la = luminance(a)
        val lb = luminance(b)
        val lighter = maxOf(la, lb)
        val darker = minOf(la, lb)
        return (lighter + 0.05) / (darker + 0.05)
    }

    /** Rasio kontras teks di atas tile untuk tema dan mode ini. */
    fun textContrast(theme: TileTheme, dark: Boolean): Double =
        contrastRatio(textArgb(theme, dark), tileArgb(theme, dark))
}
