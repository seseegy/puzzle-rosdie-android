package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.OfflineModePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class OfflineModePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(OfflineModePlan.canUse(false, false))
        assertTrue(!OfflineModePlan.canUse(true, false))
        assertTrue(OfflineModePlan.availableCount(false, 20, 5) == 15)
        assertTrue(OfflineModePlan.label(false) == "OFFLINE")
    }
}
