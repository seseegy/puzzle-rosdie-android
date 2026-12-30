package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileBlockPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class TileBlockPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileBlockPlan.indices(3, 0) == listOf(0,1,3,4))
        assertTrue(TileBlockPlan.homeCount(listOf(1,2,3,4,5,6,7,8,0), 3, 0) == 4)
        assertTrue(TileBlockPlan.isComplete(listOf(1,2,3,4,5,6,7,8,0), 3, 4))
        assertTrue(TileBlockPlan.indices(3, 8).isEmpty())
    }
}
