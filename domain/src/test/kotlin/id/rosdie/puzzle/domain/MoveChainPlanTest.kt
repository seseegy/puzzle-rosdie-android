package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MoveChainPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class MoveChainPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MoveChainPlan.multiplier(0) == 1)
        assertTrue(MoveChainPlan.multiplier(3) == 2)
        assertTrue(MoveChainPlan.multiplier(10) == 4)
        assertTrue(MoveChainPlan.points(10, 6) == 30)
    }
}
