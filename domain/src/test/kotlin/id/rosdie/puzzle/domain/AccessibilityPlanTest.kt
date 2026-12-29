package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.AccessibilityPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class AccessibilityPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(AccessibilityPlan.minTouchDp(false) == 48)
        assertTrue(AccessibilityPlan.minTouchDp(true) == 56)
        assertTrue(AccessibilityPlan.textScalePercent(2) == 130)
        assertTrue(AccessibilityPlan.label(1) == "LARGE")
    }
}
