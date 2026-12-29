package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.GalleryUnlockPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class GalleryUnlockPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(GalleryUnlockPlan.unlocked(0, 12) == 1)
        assertTrue(GalleryUnlockPlan.unlocked(25, 12) == 3)
        assertTrue(GalleryUnlockPlan.starsToNext(25) == 5)
        assertTrue(GalleryUnlockPlan.isAllOpen(200, 12))
    }
}
