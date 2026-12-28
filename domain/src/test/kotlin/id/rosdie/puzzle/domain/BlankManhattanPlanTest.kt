package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlankManhattanPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BlankManhattanPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BlankManhattanPlan.distance(listOf(1,2,3,4,5,6,7,8,0),3) == 0)
        assertTrue(BlankManhattanPlan.distance(listOf(0,2,3,4,5,6,7,8,1),3) == 4)
        assertTrue(BlankManhattanPlan.isHome(listOf(1,2,3,0),2))
        assertTrue(BlankManhattanPlan.label(listOf(1,2,0,3),2) == "NEAR")
    }
}
