package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.LevelUnlocks
import org.junit.Assert.assertTrue
import org.junit.Test

class LevelUnlocksTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(LevelUnlocks.unlockedCount(0) == 1)
        assertTrue(LevelUnlocks.unlockedCount(9) == 3)
        assertTrue(LevelUnlocks.unlockedCount(200) == 10)
        assertTrue(LevelUnlocks.starsToNext(10) == 8)
        assertTrue(LevelUnlocks.starsToNext(200) == 0)
        assertTrue(LevelUnlocks.isUnlocked(3, 9) && !LevelUnlocks.isUnlocked(4, 9))
    }
}
