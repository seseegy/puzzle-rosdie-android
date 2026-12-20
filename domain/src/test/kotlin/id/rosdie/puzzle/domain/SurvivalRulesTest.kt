package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SurvivalRules
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SurvivalRulesTest {

    @Test
    fun `budgets and bonuses grow with grid size`() {
        for (size in 2..5) {
            assertTrue(SurvivalRules.baseBudgetSeconds(size) < SurvivalRules.baseBudgetSeconds(size + 1))
            assertTrue(SurvivalRules.rowBonusSeconds(size) < SurvivalRules.rowBonusSeconds(size + 1))
        }
        assertEquals(120L, SurvivalRules.baseBudgetSeconds(4))
        assertEquals(20L, SurvivalRules.rowBonusSeconds(4))
    }

    @Test
    fun `bonus only counts rows beyond the best so far`() {
        assertEquals(0L, SurvivalRules.bonusSeconds(4, bestRows = 2, currentRows = 2))
        assertEquals(0L, SurvivalRules.bonusSeconds(4, bestRows = 2, currentRows = 1))
        assertEquals(20L, SurvivalRules.bonusSeconds(4, bestRows = 2, currentRows = 3))
        assertEquals(60L, SurvivalRules.bonusSeconds(4, bestRows = 0, currentRows = 3))
    }

    @Test
    fun `remaining time clamps at zero`() {
        assertEquals(120_000L, SurvivalRules.remainingMs(4, bonusMs = 0, elapsedMs = 0))
        assertEquals(20_000L, SurvivalRules.remainingMs(4, bonusMs = 20_000, elapsedMs = 120_000))
        assertEquals(0L, SurvivalRules.remainingMs(4, bonusMs = 0, elapsedMs = 999_000))
    }

    @Test(expected = IllegalArgumentException::class)
    fun `unsupported size is rejected`() {
        SurvivalRules.baseBudgetSeconds(7)
    }
}
