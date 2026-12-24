package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ThemeUnlocks
import org.junit.Assert.assertTrue
import org.junit.Test

class ThemeUnlocksTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ThemeUnlocks.unlocked(0) == listOf("CLASSIC"))
        assertTrue(ThemeUnlocks.unlocked(15) == listOf("CLASSIC", "NEON", "PASTEL"))
        assertTrue(ThemeUnlocks.nextTheme(15) == "MONO")
        assertTrue(ThemeUnlocks.gamesToNext(15) == 15)
        assertTrue(ThemeUnlocks.nextTheme(200) == "")
        assertTrue(ThemeUnlocks.gamesToNext(200) == 0)
    }
}
