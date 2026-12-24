package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PlayTimeGoal
import org.junit.Assert.assertTrue
import org.junit.Test

class PlayTimeGoalTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PlayTimeGoal.percent(15) == 100)
        assertTrue(PlayTimeGoal.percent(3, 15) == 20)
        assertTrue(PlayTimeGoal.percent(30, 15) == 100)
        assertTrue(PlayTimeGoal.remaining(9) == 6)
        assertTrue(PlayTimeGoal.isMet(15) && !PlayTimeGoal.isMet(14))
    }
}
