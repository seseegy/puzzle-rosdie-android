package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.IconSizePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class IconSizePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(IconSizePlan.baseSize(360) == 24)
        assertTrue(IconSizePlan.baseSize(420) == 28)
        assertTrue(IconSizePlan.baseSize(800) == 32)
        assertTrue(IconSizePlan.size(360, true) == 32)
        assertTrue(IconSizePlan.size(360, false) == 24)
        assertTrue(IconSizePlan.touchTargetOk(24, 12) && !IconSizePlan.touchTargetOk(24, 4))
    }
}
