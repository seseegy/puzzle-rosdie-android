package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.XPatternPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class XPatternPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(XPatternPlan.xIndices(3) == listOf(0,2,4,6,8))
        assertTrue(XPatternPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 5)
        assertTrue(XPatternPlan.isComplete(listOf(1,2,3,0),2))
        assertTrue(!XPatternPlan.isComplete(listOf(2,1,3,0),2))
    }
}
