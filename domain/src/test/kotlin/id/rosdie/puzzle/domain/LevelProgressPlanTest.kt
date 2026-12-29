package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.LevelProgressPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class LevelProgressPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(LevelProgressPlan.xpForLevel(3) == 300)
        assertTrue(LevelProgressPlan.levelForXp(250) == 3)
        assertTrue(LevelProgressPlan.percentInLevel(250) == 50)
        assertTrue(LevelProgressPlan.xpToNext(250) == 50)
    }
}
