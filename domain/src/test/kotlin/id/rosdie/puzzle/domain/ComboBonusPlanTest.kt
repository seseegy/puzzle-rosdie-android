package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ComboBonusPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class ComboBonusPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ComboBonusPlan.bonus(0) == 0)
        assertTrue(ComboBonusPlan.bonus(3) == 45)
        assertTrue(ComboBonusPlan.bonus(5) == 95)
        assertTrue(ComboBonusPlan.label(5) == "HOT")
    }
}
