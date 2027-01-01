package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PerfectBoardBonusPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class PerfectBoardBonusPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PerfectBoardBonusPlan.isPerfect(8, 8))
        assertTrue(PerfectBoardBonusPlan.bonus(8, 8) == 300)
        assertTrue(PerfectBoardBonusPlan.bonus(7, 8) == 0)
        assertTrue(PerfectBoardBonusPlan.missing(6, 8) == 2)
    }
}
