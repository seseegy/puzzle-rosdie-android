package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MorningBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class MorningBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MorningBonus.bonus(6) == 100)
        assertTrue(MorningBonus.bonus(10) == 50)
        assertTrue(MorningBonus.bonus(20) == 0)
        assertTrue(MorningBonus.isMorning(11))
        assertTrue(MorningBonus.label(7) == "EARLY")
    }
}
