package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.WinConfettiThemes
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class WinConfettiThemesTest {
    @Test
    fun `every theme has colors`() {
        for (t in WinConfettiThemes.Theme.entries) {
            assertEquals(4, WinConfettiThemes.colors(t).size)
        }
    }

    @Test
    fun `pieces grow with stars`() {
        assertTrue(WinConfettiThemes.pieceCount(WinConfettiThemes.Theme.CLASSIC, 3) >
            WinConfettiThemes.pieceCount(WinConfettiThemes.Theme.CLASSIC, 0))
        assertEquals(120, WinConfettiThemes.pieceCount(WinConfettiThemes.Theme.CLASSIC, -5))
    }

    @Test
    fun `name parsing is safe`() {
        assertEquals(WinConfettiThemes.Theme.NEON, WinConfettiThemes.fromName("NEON"))
        assertEquals(WinConfettiThemes.Theme.CLASSIC, WinConfettiThemes.fromName("old"))
        assertEquals(WinConfettiThemes.Theme.CLASSIC, WinConfettiThemes.fromName(null))
    }
}
