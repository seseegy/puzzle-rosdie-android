package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ZigzagPatternPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class ZigzagPatternPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ZigzagPatternPlan.indices(3) == listOf(0,4,8))
        assertTrue(ZigzagPatternPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 3)
        assertTrue(ZigzagPatternPlan.points(listOf(1,2,3,4,5,6,7,8,0),3) == 60)
        assertTrue(ZigzagPatternPlan.indices(0).isEmpty())
    }
}
