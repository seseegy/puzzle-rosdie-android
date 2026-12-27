package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FriendChallengePlan
import org.junit.Assert.assertTrue
import org.junit.Test

class FriendChallengePlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(FriendChallengePlan.result(1200,1000) == "WIN")
        assertTrue(FriendChallengePlan.result(900,1000) == "LOSE")
        assertTrue(FriendChallengePlan.result(1000,1000) == "DRAW")
        assertTrue(FriendChallengePlan.margin(1200,1000) == 200)
        assertTrue(FriendChallengePlan.rematchSuggested(1050,1000))
    }
}
