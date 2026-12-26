package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HintStreak
import org.junit.Assert.assertTrue
import org.junit.Test

class HintStreakTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(HintStreak.bonus(20) == 100)
        assertTrue(HintStreak.bonus(-3) == 0)
        assertTrue(HintStreak.label(30) == "STRONG")
        assertTrue(HintStreak.nextMilestone(12) == 25)
        assertTrue(HintStreak.nextMilestone(60) == 60)
    }
}
