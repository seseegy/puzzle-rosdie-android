package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.AchievementExtras
import id.rosdie.puzzle.domain.model.WinFacts
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class AchievementExtrasTest {

    private fun win(
        grid: Int = 4,
        moves: Int = 120,
        time: Long = 90,
        stars: Int = 3,
        ai: Boolean = false,
        hint: Boolean = false,
        at: Long = 1_789_000_000_000L,
        hour: Int = 12,
    ) = WinFacts(grid, moves, time, stars, ai, hint, at, hour)

    @Test
    fun `speed demon needs a very fast win`() {
        assertTrue(AchievementExtras.speedDemon(listOf(win(grid = 4, time = 45))))
        assertTrue(AchievementExtras.speedDemon(listOf(win(grid = 5, time = 30))))
        assertTrue(AchievementExtras.speedDemon(listOf(win(grid = 3, time = 12))))
        assertFalse(AchievementExtras.speedDemon(listOf(win(grid = 4, time = 46))))
        assertFalse(AchievementExtras.speedDemon(listOf(win(grid = 3, time = 13))))
        assertFalse(AchievementExtras.speedDemon(emptyList()))
    }

    @Test
    fun `perfectionist needs a pure three star expert win`() {
        assertTrue(AchievementExtras.perfectionist(listOf(win(grid = 6, stars = 3))))
        assertFalse(AchievementExtras.perfectionist(listOf(win(grid = 6, stars = 2))))
        assertFalse(AchievementExtras.perfectionist(listOf(win(grid = 6, stars = 3, hint = true))))
        assertFalse(AchievementExtras.perfectionist(listOf(win(grid = 6, stars = 3, ai = true))))
        assertFalse(AchievementExtras.perfectionist(listOf(win(grid = 5, stars = 3))))
    }

    @Test
    fun `marathon needs fifty wins`() {
        assertTrue(AchievementExtras.marathon(List(50) { win() }))
        assertFalse(AchievementExtras.marathon(List(49) { win() }))
    }

    @Test
    fun `night owl needs a win after 1am and before 5am`() {
        assertTrue(AchievementExtras.nightOwl(listOf(win(hour = 1))))
        assertTrue(AchievementExtras.nightOwl(listOf(win(hour = 4))))
        assertFalse(AchievementExtras.nightOwl(listOf(win(hour = 0))))
        assertFalse(AchievementExtras.nightOwl(listOf(win(hour = 5))))
        assertFalse(AchievementExtras.nightOwl(listOf(win(hour = 12))))
        assertFalse(AchievementExtras.nightOwl(listOf(win(hour = 2, at = 0))))
    }
}
