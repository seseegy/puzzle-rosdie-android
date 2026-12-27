package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BadgeCollectorPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BadgeCollectorPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BadgeCollectorPlan.percent(25,50) == 50)
        assertTrue(BadgeCollectorPlan.label(30) == "COLLECTOR")
        assertTrue(BadgeCollectorPlan.remaining(25,50) == 25)
        assertTrue(BadgeCollectorPlan.isComplete(50,50))
        assertTrue(!BadgeCollectorPlan.isComplete(49,50))
    }
}
