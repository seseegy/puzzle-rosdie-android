package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ColorHarmony
import org.junit.Assert.assertTrue
import org.junit.Test

class ColorHarmonyTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ColorHarmony.hues(0, ColorHarmony.Scheme.TRIADIC, 3) == listOf(0, 120, 240))
        assertTrue(ColorHarmony.hues(350, ColorHarmony.Scheme.ANALOGOUS, 2) == listOf(350, 20))
        assertTrue(ColorHarmony.hues(10, ColorHarmony.Scheme.MONOCHROME, 3) == listOf(10, 10, 10))
        assertTrue(ColorHarmony.hues(0, ColorHarmony.Scheme.ANALOGOUS, 0).isEmpty())
        assertTrue(ColorHarmony.isComplementary(0, 180))
        assertTrue(!ColorHarmony.isComplementary(0, 90))
        assertTrue(ColorHarmony.lightness(0, 5, ColorHarmony.Scheme.MONOCHROME) < ColorHarmony.lightness(4, 5, ColorHarmony.Scheme.MONOCHROME))
    }
}
