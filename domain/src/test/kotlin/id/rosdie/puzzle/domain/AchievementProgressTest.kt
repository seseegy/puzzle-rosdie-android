package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.AchievementProgress
import id.rosdie.puzzle.domain.model.AchievementProgress.Goal
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class AchievementProgressTest {

    @Test
    fun `fraction and unlock`() {
        assertEquals(0.5f, AchievementProgress.fraction(5, 10), 0.001f)
        assertEquals(1f, AchievementProgress.fraction(99, 10), 0.001f)
        assertTrue(AchievementProgress.unlocked(10, 10))
        assertFalse(AchievementProgress.unlocked(9, 10))
        assertEquals(4, AchievementProgress.remaining(6, 10))
    }

    @Test
    fun `nearest locked goal`() {
        val goals = listOf(Goal("a", 10), Goal("b", 100), Goal("c", 5))
        val values = mapOf("a" to 9, "b" to 50, "c" to 5)
        assertEquals("a", AchievementProgress.nearest(goals, values)?.id)
        assertNull(AchievementProgress.nearest(goals, mapOf("a" to 10, "b" to 100, "c" to 5)))
    }
}
