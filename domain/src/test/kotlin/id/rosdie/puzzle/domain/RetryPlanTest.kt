package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.RetryPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class RetryPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(RetryPlan.delaySeconds(1) == 5)
        assertTrue(RetryPlan.delaySeconds(4) == 60)
        assertTrue(RetryPlan.canRetry(2))
        assertTrue(RetryPlan.label(5) == "REST")
    }
}
