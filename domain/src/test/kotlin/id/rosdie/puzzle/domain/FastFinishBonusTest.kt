package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FastFinishBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class FastFinishBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(FastFinishBonus.bonus(90, 180) == 100)
        assertTrue(FastFinishBonus.bonus(180, 180) == 0)
        assertTrue(FastFinishBonus.label(60, 180) == "FAST")
        assertTrue(FastFinishBonus.label(200, 180) == "LATE")
    }
}
