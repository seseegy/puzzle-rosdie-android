package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.Replay
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ReplayTest {

    @Test
    fun `index clamps to the frame range`() {
        assertEquals(0, Replay.clampIndex(-5, 10))
        assertEquals(9, Replay.clampIndex(99, 10))
        assertEquals(4, Replay.clampIndex(4, 10))
        assertEquals(-1, Replay.clampIndex(0, 0))
    }

    @Test
    fun `steps move and clamp`() {
        assertEquals(5, Replay.step(4, 1, 10))
        assertEquals(3, Replay.step(4, -1, 10))
        assertEquals(9, Replay.step(9, 1, 10))
        assertEquals(0, Replay.step(0, -1, 10))
    }

    @Test
    fun `progress and index round trip`() {
        assertEquals(0f, Replay.progress(0, 11), 0.001f)
        assertEquals(0.5f, Replay.progress(5, 11), 0.001f)
        assertEquals(1f, Replay.progress(10, 11), 0.001f)
        assertEquals(1f, Replay.progress(0, 1), 0.001f)
        for (index in 0..20) {
            assertEquals(index, Replay.indexForProgress(Replay.progress(index, 21), 21))
        }
    }

    @Test
    fun `ends are detected`() {
        assertTrue(Replay.isAtStart(0))
        assertFalse(Replay.isAtStart(3))
        assertTrue(Replay.isAtEnd(9, 10))
        assertFalse(Replay.isAtEnd(8, 10))
        assertFalse(Replay.isAtEnd(0, 0))
    }
}
