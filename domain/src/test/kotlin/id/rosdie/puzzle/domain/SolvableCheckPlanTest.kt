package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SolvableCheckPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class SolvableCheckPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SolvableCheckPlan.inversions(listOf(1,2,3,0)) == 0)
        assertTrue(SolvableCheckPlan.inversions(listOf(2,1,3,0)) == 1)
        assertTrue(SolvableCheckPlan.isSolvableOddSize(listOf(1,2,3,0)))
        assertTrue(!SolvableCheckPlan.isSolvableOddSize(listOf(2,1,3,0)))
    }
}
