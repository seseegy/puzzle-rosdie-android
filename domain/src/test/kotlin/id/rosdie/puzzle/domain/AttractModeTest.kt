package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.AttractMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AttractModeTest {

    @Test
    fun `demo starts only after the idle threshold`() {
        assertFalse(AttractMode.shouldStart(AttractMode.IDLE_MS - 1))
        assertTrue(AttractMode.shouldStart(AttractMode.IDLE_MS))
        assertTrue(AttractMode.shouldStart(AttractMode.IDLE_MS + 5_000))
    }

    @Test
    fun `frames advance one step per interval`() {
        assertEquals(0, AttractMode.frameAt(0, 10))
        assertEquals(0, AttractMode.frameAt(449, 10))
        assertEquals(1, AttractMode.frameAt(450, 10))
        assertEquals(9, AttractMode.frameAt(4_499, 10))
    }

    @Test
    fun `solved frame holds then the loop restarts`() {
        val cycle = AttractMode.cycleMs(10)
        assertEquals(10 * AttractMode.STEP_MS + AttractMode.PAUSE_AT_SOLVED_MS, cycle)
        assertEquals(10, AttractMode.frameAt(4_500, 10))
        assertEquals(10, AttractMode.frameAt(cycle - 1, 10))
        assertEquals(0, AttractMode.frameAt(cycle, 10))
        assertEquals(1, AttractMode.frameAt(cycle + 450, 10))
        assertEquals(0, AttractMode.frameAt(1_000, 0))
    }
}
