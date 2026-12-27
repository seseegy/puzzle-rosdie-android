package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.InnerRingPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class InnerRingPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(InnerRingPlan.innerIndices(4) == listOf(5,6,9,10))
        assertTrue(InnerRingPlan.innerIndices(3).isEmpty())
        assertTrue(InnerRingPlan.homeCount(listOf(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,0),4) == 4)
        assertTrue(InnerRingPlan.percent(listOf(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,0),4) == 100)
        assertTrue(InnerRingPlan.isComplete(listOf(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,0),4))
    }
}
