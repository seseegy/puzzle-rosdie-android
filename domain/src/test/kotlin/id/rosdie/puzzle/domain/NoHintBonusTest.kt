package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.NoHintBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class NoHintBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(NoHintBonus.bonus(0, 3) == 120)
        assertTrue(NoHintBonus.bonus(2, 3) == 0)
        assertTrue(NoHintBonus.label(0) == "SOLO")
        assertTrue(NoHintBonus.isSolo(1) == false)
    }
}
