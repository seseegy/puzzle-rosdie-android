package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MoveStreakBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class MoveStreakBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MoveStreakBonus.multiplier(0) == 1)
        assertTrue(MoveStreakBonus.multiplier(6) == 3)
        assertTrue(MoveStreakBonus.points(10) == 50)
        assertTrue(MoveStreakBonus.nextStreak(4, false) == 0)
        assertTrue(MoveStreakBonus.nextStreak(4, true) == 5)
        assertTrue(MoveStreakBonus.toNextTier(4) == 2)
        assertTrue(MoveStreakBonus.toNextTier(12) == 0)
    }
}
