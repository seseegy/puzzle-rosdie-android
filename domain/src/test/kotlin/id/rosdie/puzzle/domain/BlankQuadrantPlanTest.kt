package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlankQuadrantPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class BlankQuadrantPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BlankQuadrantPlan.quadrant(listOf(0,2,3,4,5,6,7,8,9,10,11,12,13,14,15,1),4) == "TL")
        assertTrue(BlankQuadrantPlan.quadrant(listOf(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,0),4) == "BR")
        assertTrue(BlankQuadrantPlan.isHomeQuadrant(listOf(1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,0),4))
        assertTrue(BlankQuadrantPlan.quadrant(listOf(1,2,3),3) == "NONE")
    }
}
