package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyArchive
import id.rosdie.puzzle.domain.model.WeeklyChallenge
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class WeeklyChallengeTest {

    @Test
    fun `week key is the monday of the week`() {
        // 2026-12-20 adalah Minggu; Seninnya 2026-12-14.
        val monday = DailyArchive.daysFromCivil(2026, 12, 14)
        assertEquals(monday, WeeklyChallenge.weekKey(20261220))
        assertEquals(monday, WeeklyChallenge.weekKey(20261214))
        assertEquals(monday, WeeklyChallenge.weekKey(20261219))
        assertEquals(monday + 7, WeeklyChallenge.weekKey(20261221))
        assertEquals(monday - 7, WeeklyChallenge.weekKey(20261213))
    }

    @Test
    fun `seeds and sizes vary by week`() {
        val w1 = WeeklyChallenge.weekKey(20261220)
        val w2 = WeeklyChallenge.weekKey(20261227)
        assertTrue(WeeklyChallenge.seedForWeek(w1) != WeeklyChallenge.seedForWeek(w2))
        assertEquals(WeeklyChallenge.seedForWeek(w1), WeeklyChallenge.seedForWeek(w1))
        val sizes = (0..5).map { WeeklyChallenge.sizeForWeek(w1 + it * 7) }.toSet()
        assertEquals(setOf(3, 4, 5), sizes)
    }

    @Test
    fun `best tracking keeps the lower move count`() {
        assertEquals(90, WeeklyChallenge.improvedBest(0, 90))
        assertEquals(80, WeeklyChallenge.improvedBest(90, 80))
        assertEquals(90, WeeklyChallenge.improvedBest(90, 120))
        assertTrue(WeeklyChallenge.isCurrentWeek(WeeklyChallenge.weekKey(20261220), 20261220))
        assertFalse(WeeklyChallenge.isCurrentWeek(WeeklyChallenge.weekKey(20261220), 20261227))
    }
}
