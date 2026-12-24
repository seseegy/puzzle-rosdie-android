package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HintCost
import org.junit.Assert.assertTrue
import org.junit.Test

class HintCostTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(HintCost.cost(0) == 0)
        assertTrue(HintCost.cost(1) == 10)
        assertTrue(HintCost.cost(3) == 50)
        assertTrue(HintCost.totalCost(3) == 35)
        assertTrue(HintCost.totalCost(0) == 0)
        assertTrue(HintCost.canAfford(10, 1) && !HintCost.canAfford(9, 1))
    }
}
