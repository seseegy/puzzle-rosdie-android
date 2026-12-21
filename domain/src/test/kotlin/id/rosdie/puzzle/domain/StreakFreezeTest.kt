package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.StreakFreeze
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StreakFreezeTest {

    @Test
    fun `weekly streak earns a token`() {
        assertEquals(1, StreakFreeze.tokensAfterStreakDay(0, 7))
        assertEquals(0, StreakFreeze.tokensAfterStreakDay(0, 6))
        assertEquals(3, StreakFreeze.tokensAfterStreakDay(3, 14))
    }

    @Test
    fun `missed day spends a token`() {
        assertEquals(Pair(1, 12), StreakFreeze.applyMissedDay(2, 12))
        assertEquals(Pair(0, 0), StreakFreeze.applyMissedDay(0, 12))
    }

    @Test
    fun `survival needs enough tokens`() {
        assertTrue(StreakFreeze.survives(2, 2))
        assertFalse(StreakFreeze.survives(1, 2))
    }
}
