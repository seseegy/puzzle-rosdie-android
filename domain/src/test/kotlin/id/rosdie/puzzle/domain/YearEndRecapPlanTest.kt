package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.YearEndRecapPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class YearEndRecapPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(YearEndRecapPlan.score(10, 20) == 200)
        assertTrue(YearEndRecapPlan.label(80, 40) == "LEGEND")
        assertTrue(YearEndRecapPlan.label(5, 5) == "START")
        assertTrue(YearEndRecapPlan.solvesPerMonth(120) == 10)
    }
}
