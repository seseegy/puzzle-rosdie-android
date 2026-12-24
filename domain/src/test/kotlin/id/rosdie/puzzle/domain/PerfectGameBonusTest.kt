package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PerfectGameBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class PerfectGameBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PerfectGameBonus.isPerfect(0, 0, 60, 40))
        assertTrue(!PerfectGameBonus.isPerfect(1, 0, 60, 40))
        assertTrue(PerfectGameBonus.bonus(0, 0, 60, 40, 4) == 160)
        assertTrue(PerfectGameBonus.bonus(0, 1, 60, 40, 4) == 0)
        assertTrue(PerfectGameBonus.reason(0, 0, 61, 40) == "TOO_MANY_MOVES")
        assertTrue(PerfectGameBonus.reason(0, 0, 40, 40) == "PERFECT")
    }
}
