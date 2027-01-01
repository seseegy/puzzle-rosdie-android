package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HintChainPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class HintChainPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(HintChainPlan.cost(0) == 5)
        assertTrue(HintChainPlan.cost(2) == 15)
        assertTrue(HintChainPlan.totalCost(3) == 30)
        assertTrue(HintChainPlan.totalCost(0) == 0)
    }
}
