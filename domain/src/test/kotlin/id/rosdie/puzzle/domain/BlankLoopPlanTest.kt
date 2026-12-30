package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlankLoopPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BlankLoopPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BlankLoopPlan.revisitCount(listOf(0,1,2,1)) == 1)
        assertTrue(BlankLoopPlan.isLoop(listOf(0,1,0)))
        assertTrue(!BlankLoopPlan.isLoop(listOf(0,1,2)))
        assertTrue(BlankLoopPlan.label(listOf(0,1,2)) == "FRESH")
    }
}
