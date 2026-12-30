package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TutorialSkipPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class TutorialSkipPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TutorialSkipPlan.percent(5, 10) == 50)
        assertTrue(TutorialSkipPlan.canSkip(5, 10, 0))
        assertTrue(!TutorialSkipPlan.canSkip(2, 10, 0))
        assertTrue(TutorialSkipPlan.canSkip(0, 10, 3))
    }
}
