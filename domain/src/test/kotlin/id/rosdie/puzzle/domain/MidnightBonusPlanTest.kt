package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MidnightBonusPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class MidnightBonusPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MidnightBonusPlan.bonus(0) == 100)
        assertTrue(MidnightBonusPlan.bonus(23) == 50)
        assertTrue(MidnightBonusPlan.bonus(12) == 0)
        assertTrue(MidnightBonusPlan.label(0) == "MIDNIGHT")
    }
}
