package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RowBonus
import org.junit.Assert.assertTrue
import org.junit.Test

class RowBonusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(RowBonus.completedRows(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 3)
        assertTrue(RowBonus.bonus(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 150)
        assertTrue(RowBonus.completedRows(listOf(1, 2, 3, 4, 0, 6, 7, 8, 5), 3) == 1)
        assertTrue(RowBonus.bonusForNewRows(1, 2) == 50)
        assertTrue(RowBonus.bonusForNewRows(2, 1) == 0)
    }
}
