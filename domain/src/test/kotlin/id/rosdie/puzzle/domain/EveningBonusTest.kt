package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.EveningBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class EveningBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(EveningBonus.bonus(20) == 80)
        assertTrue(EveningBonus.bonus(23) == 40)
        assertTrue(EveningBonus.bonus(12) == 0)
        assertTrue(EveningBonus.isEvening(18))
        assertTrue(EveningBonus.label(20) == "PRIME")
    }
}
