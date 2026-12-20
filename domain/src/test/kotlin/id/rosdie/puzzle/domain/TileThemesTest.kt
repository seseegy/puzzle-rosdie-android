package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileTheme
import id.rosdie.puzzle.domain.model.TileThemes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TileThemesTest {

    @Test
    fun `classic theme keeps the brand blue`() {
        assertEquals(0xFF2563EB, TileThemes.tileArgb(TileTheme.CLASSIC, dark = false))
        assertEquals(0xFF1D4ED8, TileThemes.tileArgb(TileTheme.CLASSIC, dark = true))
        assertEquals(0xFFFFFFFF, TileThemes.textArgb(TileTheme.CLASSIC, dark = false))
    }

    @Test
    fun `every theme passes text contrast in both modes`() {
        for (theme in TileTheme.entries) {
            for (dark in listOf(false, true)) {
                val ratio = TileThemes.textContrast(theme, dark)
                assertTrue("$theme dark=$dark contrast $ratio below 4.5", ratio >= 4.5)
            }
        }
    }

    @Test
    fun `themes use distinct tile colors`() {
        val light = TileTheme.entries.map { TileThemes.tileArgb(it, dark = false) }
        assertEquals(light.size, light.toSet().size)
        val darkColors = TileTheme.entries.map { TileThemes.tileArgb(it, dark = true) }
        assertEquals(darkColors.size, darkColors.toSet().size)
    }

    @Test
    fun `colorblind theme alternates two safe hues with passing contrast`() {
        assertEquals(0xFF0072B2, TileThemes.tileArgbForTile(TileTheme.COLORBLIND, dark = false, tileValue = 2))
        assertEquals(0xFFE69F00, TileThemes.tileArgbForTile(TileTheme.COLORBLIND, dark = false, tileValue = 3))
        assertEquals(0xFFFFFFFF, TileThemes.textArgbForTile(TileTheme.COLORBLIND, dark = false, tileValue = 2))
        assertEquals(0xFF000000, TileThemes.textArgbForTile(TileTheme.COLORBLIND, dark = false, tileValue = 3))
        for (dark in listOf(false, true)) {
            for (tile in 1..36) {
                val ratio = TileThemes.textContrastForTile(TileTheme.COLORBLIND, dark, tile)
                assertTrue("tile $tile dark=$dark contrast $ratio below 4.5", ratio >= 4.5)
            }
        }
        // Tema lain tidak berganti warna per tile.
        assertEquals(
            TileThemes.tileArgb(TileTheme.CLASSIC, dark = false),
            TileThemes.tileArgbForTile(TileTheme.CLASSIC, dark = false, tileValue = 3),
        )
    }

    @Test
    fun `contrast ratio math matches wcag extremes`() {
        assertEquals(21.0, TileThemes.contrastRatio(0xFF000000, 0xFFFFFFFF), 0.01)
        assertEquals(1.0, TileThemes.contrastRatio(0xFF2563EB, 0xFF2563EB), 0.01)
        assertEquals(0.0, TileThemes.luminance(0xFF000000), 0.001)
        assertEquals(1.0, TileThemes.luminance(0xFFFFFFFF), 0.001)
    }
}
