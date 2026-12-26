package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PerfectRowBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class PerfectRowBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PerfectRowBonus.points(3) == 225)
        assertTrue(PerfectRowBonus.label(3,3) == "FLAWLESS")
        assertTrue(PerfectRowBonus.label(1,4) == "GOOD")
        assertTrue(PerfectRowBonus.isFlawless(4,4))
    }
}
