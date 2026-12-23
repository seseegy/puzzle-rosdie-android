package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TimeBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class TimeBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TimeBonus.bonus(60, 120) == 500)
        assertTrue(TimeBonus.bonus(120, 120) == 500)
        assertTrue(TimeBonus.bonus(180, 120) == 250)
        assertTrue(TimeBonus.bonus(240, 120) == 0)
        assertTrue(TimeBonus.bonus(300, 120) == 0)
        assertTrue(TimeBonus.bonus(60, 0) == 0)
        assertTrue(TimeBonus.label(50, 120) == "blazing")
        assertTrue(TimeBonus.secondsToDecay(90, 120) == 30)
    }
}
