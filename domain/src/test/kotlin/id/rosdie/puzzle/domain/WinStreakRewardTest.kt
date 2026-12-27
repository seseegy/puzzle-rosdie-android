package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.WinStreakReward
import org.junit.Assert.assertTrue
import org.junit.Test

class WinStreakRewardTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(WinStreakReward.reward(4) == 100)
        assertTrue(WinStreakReward.reward(20) == 250)
        assertTrue(WinStreakReward.label(12) == "ON_FIRE")
        assertTrue(WinStreakReward.label(3) == "WARM")
        assertTrue(WinStreakReward.nextMilestone(6) == 10)
    }
}
