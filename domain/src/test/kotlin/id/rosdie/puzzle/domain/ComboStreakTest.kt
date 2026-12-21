package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ComboStreak
import org.junit.Assert.assertEquals
import org.junit.Test

class ComboStreakTest {

    @Test
    fun `multiplier tiers`() {
        assertEquals(1, ComboStreak.multiplier(0))
        assertEquals(1, ComboStreak.multiplier(2))
        assertEquals(2, ComboStreak.multiplier(3))
        assertEquals(3, ComboStreak.multiplier(5))
        assertEquals(5, ComboStreak.multiplier(12))
    }

    @Test
    fun `streak grows and resets`() {
        assertEquals(1, ComboStreak.nextStreak(0, true))
        assertEquals(4, ComboStreak.nextStreak(3, true))
        assertEquals(0, ComboStreak.nextStreak(4, false))
        assertEquals(30, ComboStreak.moveScore(10, 5))
    }

    @Test
    fun `longest streak scans results`() {
        assertEquals(3, ComboStreak.longestStreak(listOf(true, true, false, true, true, true, false)))
        assertEquals(0, ComboStreak.longestStreak(listOf(false, false)))
        assertEquals(0, ComboStreak.longestStreak(emptyList()))
    }
}
