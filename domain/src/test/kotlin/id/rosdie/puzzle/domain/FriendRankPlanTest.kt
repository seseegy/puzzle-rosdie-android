package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FriendRankPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class FriendRankPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(FriendRankPlan.rank(80, listOf(90, 70, 60)) == 2)
        assertTrue(FriendRankPlan.isTop(95, listOf(90, 70)))
        assertTrue(FriendRankPlan.gapToTop(80, listOf(90, 70)) == 10)
        assertTrue(FriendRankPlan.rank(50, emptyList()) == 1)
    }
}
