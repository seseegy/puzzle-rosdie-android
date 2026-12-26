package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SolveSpeedTier
import org.junit.Assert.assertTrue
import org.junit.Test

class SolveSpeedTierTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SolveSpeedTier.tier(40,3) == "BLAZING")
        assertTrue(SolveSpeedTier.tier(90,3) == "FAST")
        assertTrue(SolveSpeedTier.bonus(40,3) == 300)
        assertTrue(SolveSpeedTier.isFast(90,3))
        assertTrue(!SolveSpeedTier.isFast(500,3))
    }
}
