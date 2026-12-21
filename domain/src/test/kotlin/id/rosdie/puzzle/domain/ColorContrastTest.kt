package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ColorContrast
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ColorContrastTest {
    private val black = 0xFF000000.toInt()
    private val white = 0xFFFFFFFF.toInt()

    @Test
    fun `black on white is max contrast`() {
        assertEquals(21.0, ColorContrast.ratio(black, white), 0.1)
        assertEquals(1.0, ColorContrast.ratio(white, white), 0.01)
        assertTrue(ColorContrast.passesAA(black, white))
        assertFalse(ColorContrast.passesAA(white, white))
    }

    @Test
    fun `best text picks readable side`() {
        assertEquals(white, ColorContrast.bestTextOn(black))
        assertEquals(black, ColorContrast.bestTextOn(white))
    }
}
