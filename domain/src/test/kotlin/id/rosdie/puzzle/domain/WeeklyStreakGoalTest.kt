package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.WeeklyStreakGoal
import org.junit.Assert.assertTrue
import org.junit.Test

class WeeklyStreakGoalTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(WeeklyStreakGoal.percent(5) == 100)
        assertTrue(WeeklyStreakGoal.percent(7) == 100)
        assertTrue(WeeklyStreakGoal.percent(2) == 40)
        assertTrue(WeeklyStreakGoal.remaining(3) == 2)
        assertTrue(WeeklyStreakGoal.isMet(5) && !WeeklyStreakGoal.isMet(4))
        assertTrue(WeeklyStreakGoal.label(0) == "start")
        assertTrue(WeeklyStreakGoal.label(4) == "almost")
    }
}
