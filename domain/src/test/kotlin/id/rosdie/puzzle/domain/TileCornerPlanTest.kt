package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileCornerPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class TileCornerPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileCornerPlan.cornerDp(100, 2) == 20)
        assertTrue(TileCornerPlan.cornerDp(100, 0) == 0)
        assertTrue(TileCornerPlan.cornerDp(80, 1) == 8)
        assertTrue(TileCornerPlan.isRound(3))
    }
}
