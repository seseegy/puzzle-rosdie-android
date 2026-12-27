package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.EdgeRunPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class EdgeRunPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(EdgeRunPlan.topHome(listOf(1,2,3,4,5,6,7,8,0),3) == 3)
        assertTrue(EdgeRunPlan.points(listOf(1,2,3,4,5,6,7,8,0),3) == 90)
        assertTrue(EdgeRunPlan.isFullTop(listOf(1,2,3,0),2))
        assertTrue(EdgeRunPlan.remaining(listOf(1,9,3,4,5,6,7,8,0),3) == 1)
    }
}
