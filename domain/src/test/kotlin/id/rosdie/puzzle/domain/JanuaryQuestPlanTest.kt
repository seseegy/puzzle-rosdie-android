package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.JanuaryQuestPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class JanuaryQuestPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(JanuaryQuestPlan.target() == 31)
        assertTrue(JanuaryQuestPlan.percent(31) == 100)
        assertTrue(JanuaryQuestPlan.percent(0) == 0)
        assertTrue(JanuaryQuestPlan.perDayLeft(21, 5) == 2)
    }
}
