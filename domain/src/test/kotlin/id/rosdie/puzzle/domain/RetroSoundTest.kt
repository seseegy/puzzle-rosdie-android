package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RetroSound
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test
import kotlin.math.abs

class RetroSoundTest {

    @Test
    fun `square wave alternates each half phase`() {
        assertEquals(1.0, RetroSound.square(0.0), 0.0)
        assertEquals(1.0, RetroSound.square(0.25), 0.0)
        assertEquals(-1.0, RetroSound.square(0.5), 0.0)
        assertEquals(-1.0, RetroSound.square(0.75), 0.0)
        assertEquals(1.0, RetroSound.square(1.25), 0.0)
        assertEquals(-1.0, RetroSound.square(-0.25), 0.0)
    }

    @Test
    fun `arpeggio steps through three notes`() {
        assertEquals(440.0, RetroSound.frequencyAt(0.0), 0.0)
        assertEquals(440.0, RetroSound.frequencyAt(0.019), 0.0)
        assertEquals(660.0, RetroSound.frequencyAt(0.02), 0.0)
        assertEquals(880.0, RetroSound.frequencyAt(0.05), 0.0)
    }

    @Test
    fun `samples stay in range and decay`() {
        var maxEarly = 0.0
        var maxLate = 0.0
        var t = 0.0
        while (t < RetroSound.DURATION_SECONDS) {
            val s = RetroSound.sampleAt(t)
            assertTrue("sample $s out of range at $t", abs(s) <= 1.0)
            if (t < 0.01) maxEarly = maxOf(maxEarly, abs(s)) else if (t > 0.06) maxLate = maxOf(maxLate, abs(s))
            t += 0.0001
        }
        assertTrue(maxEarly > maxLate)
        assertEquals(0.0, RetroSound.sampleAt(-0.01), 0.0)
        assertEquals(0.0, RetroSound.sampleAt(RetroSound.DURATION_SECONDS), 0.0)
    }

    @Test
    fun `sample count matches duration`() {
        assertEquals(3087, RetroSound.sampleCount(44_100))
    }
}
