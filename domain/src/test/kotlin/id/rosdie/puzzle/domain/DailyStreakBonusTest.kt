package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyStreakBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyStreakBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DailyStreakBonus.bonus(5) == 50)
        assertTrue(DailyStreakBonus.bonus(30) == 200)
        assertTrue(DailyStreakBonus.label(7) == "STRONG")
        assertTrue(DailyStreakBonus.nextMilestone(4) == 7)
    }
}
