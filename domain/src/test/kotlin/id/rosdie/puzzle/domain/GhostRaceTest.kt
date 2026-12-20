package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.GhostRace
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class GhostRaceTest {

    @Test
    fun `ghost advances one step per interval`() {
        assertEquals(0, GhostRace.ghostIndexAt(0, 40, 500))
        assertEquals(0, GhostRace.ghostIndexAt(499, 40, 500))
        assertEquals(1, GhostRace.ghostIndexAt(500, 40, 500))
        assertEquals(10, GhostRace.ghostIndexAt(5_250, 40, 500))
        assertEquals(40, GhostRace.ghostIndexAt(999_000, 40, 500))
        assertEquals(0, GhostRace.ghostIndexAt(1_000, 0, 500))
    }

    @Test
    fun `finish and progress follow the index`() {
        assertFalse(GhostRace.ghostFinished(19_999, 40, 500))
        assertTrue(GhostRace.ghostFinished(20_000, 40, 500))
        assertFalse(GhostRace.ghostFinished(20_000, 0, 500))
        assertEquals(0.25f, GhostRace.progress(10, 40), 0.001f)
        assertEquals(1f, GhostRace.progress(40, 40), 0.001f)
        assertEquals(0f, GhostRace.progress(3, 0), 0.001f)
    }

    @Test
    fun `board lookup clamps and intervals shrink with size`() {
        val boards = listOf(listOf(1, 2), listOf(2, 1), listOf(1, 2))
        assertEquals(listOf(2, 1), GhostRace.boardAt(boards, 1))
        assertEquals(listOf(1, 2), GhostRace.boardAt(boards, 99))
        assertNull(GhostRace.boardAt(emptyList(), 0))
        assertTrue(GhostRace.intervalMs(3) > GhostRace.intervalMs(4))
        assertTrue(GhostRace.intervalMs(4) > GhostRace.intervalMs(6))
    }
}
