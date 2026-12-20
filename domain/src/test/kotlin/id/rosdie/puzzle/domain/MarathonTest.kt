package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.Marathon
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class MarathonTest {

    @Test
    fun `board seeds are deterministic and distinct`() {
        assertEquals(42L, Marathon.seedForBoard(42L, 0))
        assertEquals(Marathon.seedForBoard(42L, 3), Marathon.seedForBoard(42L, 3))
        val seeds = (0..20).map { Marathon.seedForBoard(42L, it) }.toSet()
        assertEquals(21, seeds.size)
        assertTrue(Marathon.seedForBoard(1L, 1) != Marathon.seedForBoard(2L, 1))
    }

    @Test
    fun `totals accumulate boards moves and time`() {
        var totals = Marathon.EMPTY
        assertEquals(0.0, totals.averageMoves, 0.001)
        totals = Marathon.addBoard(totals, moves = 80, timeMs = 60_000)
        totals = Marathon.addBoard(totals, moves = 100, timeMs = 90_000)
        assertEquals(Marathon.Totals(2, 180, 150_000), totals)
        assertEquals(90.0, totals.averageMoves, 0.001)
        assertEquals(75_000.0, totals.averageTimeMs, 0.001)
    }
}
