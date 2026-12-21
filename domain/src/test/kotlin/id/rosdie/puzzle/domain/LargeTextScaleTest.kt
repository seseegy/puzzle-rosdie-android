package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.LargeTextScale
import id.rosdie.puzzle.domain.model.LargeTextScale.Level
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class LargeTextScaleTest {

    @Test
    fun `sizes scale by level`() {
        assertEquals(20f, LargeTextScale.sizeSp(20f, Level.NORMAL), 0.01f)
        assertEquals(30f, LargeTextScale.sizeSp(20f, Level.XLARGE), 0.01f)
    }

    @Test
    fun `fit check uses tile width`() {
        assertTrue(LargeTextScale.fits(20f, Level.NORMAL, 60f, 2))
        assertFalse(LargeTextScale.fits(20f, Level.HUGE, 30f, 2))
        assertTrue(LargeTextScale.fits(20f, Level.HUGE, 60f, 1))
    }

    @Test
    fun `largest fitting level`() {
        assertEquals(Level.HUGE, LargeTextScale.largestFitting(16f, 90f, 2))
        assertEquals(Level.NORMAL, LargeTextScale.largestFitting(40f, 30f, 2))
    }
}
