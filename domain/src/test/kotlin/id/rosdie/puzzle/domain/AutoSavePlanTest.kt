package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.AutoSavePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class AutoSavePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(AutoSavePlan.shouldSave(10, 0))
        assertTrue(AutoSavePlan.shouldSave(1, 2))
        assertTrue(!AutoSavePlan.shouldSave(3, 1))
        assertTrue(AutoSavePlan.movesToSave(3) == 7)
    }
}
