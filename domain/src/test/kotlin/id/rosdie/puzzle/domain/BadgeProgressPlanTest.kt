package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BadgeProgressPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BadgeProgressPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BadgeProgressPlan.badges(35) == 3)
        assertTrue(BadgeProgressPlan.solvesToNext(35) == 5)
        assertTrue(BadgeProgressPlan.percentToNext(35) == 50)
        assertTrue(BadgeProgressPlan.badges(500) == 20)
    }
}
