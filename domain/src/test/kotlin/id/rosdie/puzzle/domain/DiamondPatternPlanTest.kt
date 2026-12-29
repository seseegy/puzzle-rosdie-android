package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DiamondPatternPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class DiamondPatternPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DiamondPatternPlan.indices(3) == listOf(1,3,4,5,7))
        assertTrue(DiamondPatternPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 5)
        assertTrue(DiamondPatternPlan.points(listOf(1,2,3,4,5,6,7,8,0),3) == 125)
        assertTrue(DiamondPatternPlan.indices(2).isEmpty())
    }
}
