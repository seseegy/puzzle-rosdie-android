package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DailyGift
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyGiftTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DailyGift.giftForStreak(0) == 0)
        assertTrue(DailyGift.giftForStreak(1) == 15)
        assertTrue(DailyGift.giftForStreak(6) == 40)
        assertTrue(DailyGift.giftForStreak(7) == 100)
        assertTrue(DailyGift.giftForStreak(30) == 500)
        assertTrue(DailyGift.daysToWeeklyGift(5) == 2)
        assertTrue(DailyGift.label(30) == "grand")
    }
}
