package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.WavePatternPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class WavePatternPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(WavePatternPlan.indices(3) == listOf(3,1,5))
        assertTrue(WavePatternPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0),3) == 3)
        assertTrue(WavePatternPlan.indices(4) == listOf(8,5,10,7))
        assertTrue(WavePatternPlan.indices(0).isEmpty())
    }
}
