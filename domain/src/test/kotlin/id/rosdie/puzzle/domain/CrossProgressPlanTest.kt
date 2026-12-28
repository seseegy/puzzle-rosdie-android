package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CrossProgressPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class CrossProgressPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CrossProgressPlan.crossIndices(3) == listOf(1,3,4,5,7))
        assertTrue(CrossProgressPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 5)
        assertTrue(CrossProgressPlan.percent(listOf(1,2,3,4,5,6,7,8,0),3) == 100)
        assertTrue(CrossProgressPlan.crossIndices(0).isEmpty())
    }
}
