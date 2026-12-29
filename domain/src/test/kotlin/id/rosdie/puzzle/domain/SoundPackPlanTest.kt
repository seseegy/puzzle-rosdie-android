package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SoundPackPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class SoundPackPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SoundPackPlan.unlockedPacks(0, 6) == 1)
        assertTrue(SoundPackPlan.unlockedPacks(12, 6) == 3)
        assertTrue(SoundPackPlan.levelForPack(2) == 10)
        assertTrue(SoundPackPlan.isOpen(12, 2))
    }
}
