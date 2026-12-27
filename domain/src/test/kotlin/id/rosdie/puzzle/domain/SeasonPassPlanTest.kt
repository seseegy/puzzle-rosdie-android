package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SeasonPassPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class SeasonPassPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SeasonPassPlan.tier(1200) == "GOLD")
        assertTrue(SeasonPassPlan.tier(650) == "SILVER")
        assertTrue(SeasonPassPlan.tier(100) == "STARTER")
        assertTrue(SeasonPassPlan.pointsToNext(250) == 50)
        assertTrue(SeasonPassPlan.isGold(1000))
    }
}
