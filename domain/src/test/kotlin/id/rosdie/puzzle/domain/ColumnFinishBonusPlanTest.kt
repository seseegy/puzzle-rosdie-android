package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ColumnFinishBonusPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class ColumnFinishBonusPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ColumnFinishBonusPlan.bonus(1, 4) == 25)
        assertTrue(ColumnFinishBonusPlan.bonus(9, 4) == 100)
        assertTrue(ColumnFinishBonusPlan.label(4, 4) == "FULL")
        assertTrue(ColumnFinishBonusPlan.label(0, 4) == "NONE")
    }
}
