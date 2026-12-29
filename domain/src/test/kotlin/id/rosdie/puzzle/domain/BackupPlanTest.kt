package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BackupPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BackupPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BackupPlan.isDue(7))
        assertTrue(!BackupPlan.isDue(3))
        assertTrue(BackupPlan.daysLeft(3) == 4)
        assertTrue(BackupPlan.label(14) == "URGENT")
    }
}
