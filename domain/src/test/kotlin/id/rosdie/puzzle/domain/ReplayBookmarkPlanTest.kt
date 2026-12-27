package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ReplayBookmarkPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class ReplayBookmarkPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ReplayBookmarkPlan.nearest(listOf(10,25,40),30) == 25)
        assertTrue(ReplayBookmarkPlan.nearest(listOf(10,25,40),5) == -1)
        assertTrue(ReplayBookmarkPlan.progressPercent(25,50) == 50)
        assertTrue(ReplayBookmarkPlan.hasBookmarkAt(listOf(10,25),25))
        assertTrue(ReplayBookmarkPlan.count(listOf(10,10,25)) == 2)
    }
}
