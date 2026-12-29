package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ThemePricePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class ThemePricePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ThemePricePlan.price(1) == 100)
        assertTrue(ThemePricePlan.price(3) == 500)
        assertTrue(ThemePricePlan.canAfford(300, 2))
        assertTrue(ThemePricePlan.shortfall(80, 1) == 20)
    }
}
