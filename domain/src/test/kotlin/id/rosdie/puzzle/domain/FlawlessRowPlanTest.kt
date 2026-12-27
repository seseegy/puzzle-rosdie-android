package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.FlawlessRowPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class FlawlessRowPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(FlawlessRowPlan.flawlessRows(listOf(1,2,3,4,5,6,7,8,0),3,setOf(1)) == 2)
        assertTrue(FlawlessRowPlan.points(listOf(1,2,3,4,5,6,7,8,0),3,setOf(1)) == 240)
        assertTrue(FlawlessRowPlan.isFlawless(listOf(1,2,3,4,5,6,7,8,0),3,emptySet()))
        assertTrue(!FlawlessRowPlan.isFlawless(listOf(1,2,3,4,5,6,7,8,0),3,setOf(0)))
    }
}
