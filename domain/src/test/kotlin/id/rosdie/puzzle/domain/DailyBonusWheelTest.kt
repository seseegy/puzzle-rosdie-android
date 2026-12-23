package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyBonusWheel
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyBonusWheelTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DailyBonusWheel.bonusForDay(0L) == 10)
        assertTrue(DailyBonusWheel.bonusForDay(6L) == 100)
        assertTrue(DailyBonusWheel.bonusForDay(7L) == 10)
        assertTrue(DailyBonusWheel.bonusForDay(-1L) == 100)
        assertTrue(DailyBonusWheel.streakMultiplier(7) == 2)
        assertTrue(DailyBonusWheel.total(6L, 7) == 200)
        assertTrue(DailyBonusWheel.isBigDay(13L))
    }
}
