package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TrianglePatternPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class TrianglePatternPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TrianglePatternPlan.indices(3) == listOf(0,1,2,4))
        assertTrue(TrianglePatternPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 4)
        assertTrue(TrianglePatternPlan.indices(2) == listOf(0,1))
        assertTrue(TrianglePatternPlan.indices(0).isEmpty())
    }
}
