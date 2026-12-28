package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.NoUndoBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class NoUndoBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(NoUndoBonus.bonus(0, 30) == 150)
        assertTrue(NoUndoBonus.bonus(1, 30) == 0)
        assertTrue(NoUndoBonus.bonus(0, 90) == 50)
        assertTrue(NoUndoBonus.label(0) == "CLEAN")
    }
}
