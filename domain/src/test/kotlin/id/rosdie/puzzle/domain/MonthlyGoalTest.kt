package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MonthlyGoal
import org.junit.Assert.assertTrue
import org.junit.Test

class MonthlyGoalTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MonthlyGoal.percent(15, 30) == 50)
        assertTrue(MonthlyGoal.percent(40, 30) == 100)
        assertTrue(MonthlyGoal.remaining(40, 30) == 0)
        assertTrue(kotlin.math.abs(MonthlyGoal.perDayNeeded(10, 30, 10) - 2.0) < 0.001)
        assertTrue(MonthlyGoal.onTrack(15, 30, 15, 30))
        assertTrue(!MonthlyGoal.onTrack(5, 30, 15, 30))
        assertTrue(MonthlyGoal.suggestedNext(5) == 15)
        assertTrue(MonthlyGoal.suggestedNext(40) == 60)
    }
}
