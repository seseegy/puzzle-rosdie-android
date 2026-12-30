package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.CloudSyncPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class CloudSyncPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(CloudSyncPlan.shouldSync(true, 5))
        assertTrue(!CloudSyncPlan.shouldSync(false, 5))
        assertTrue(CloudSyncPlan.label(false, 5) == "OFFLINE")
        assertTrue(CloudSyncPlan.batchSize(90) == 50)
    }
}
