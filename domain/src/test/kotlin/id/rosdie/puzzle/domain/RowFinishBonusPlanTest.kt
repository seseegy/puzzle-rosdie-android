package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RowFinishBonusPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class RowFinishBonusPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(RowFinishBonusPlan.bonus(2, 3) == 50)
        assertTrue(RowFinishBonusPlan.bonus(9, 3) == 75)
        assertTrue(RowFinishBonusPlan.allRows(3, 3))
        assertTrue(!RowFinishBonusPlan.allRows(2, 3))
    }
}
