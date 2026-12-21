package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HapticRhythm
import id.rosdie.puzzle.domain.model.HapticRhythm.Event
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HapticRhythmTest {

    @Test
    fun `win pattern is longest`() {
        assertTrue(HapticRhythm.totalMs(Event.WIN) > HapticRhythm.totalMs(Event.ROW_DONE))
        assertTrue(HapticRhythm.totalMs(Event.ROW_DONE) > HapticRhythm.totalMs(Event.MOVE))
        assertEquals(15L, HapticRhythm.totalMs(Event.MOVE))
    }

    @Test
    fun `scaled keeps pauses and shrinks pulses`() {
        val half = HapticRhythm.scaled(Event.HOME_TILE, 0.5f)
        assertEquals(10L, half[1])
        assertEquals(40L, half[2])
        assertEquals(10L, half[3])
    }

    @Test
    fun `strength clamps`() {
        assertEquals(20L, HapticRhythm.scaled(Event.HOME_TILE, 9f)[1])
        assertEquals(1L, HapticRhythm.scaled(Event.HOME_TILE, 0f)[1])
    }
}
