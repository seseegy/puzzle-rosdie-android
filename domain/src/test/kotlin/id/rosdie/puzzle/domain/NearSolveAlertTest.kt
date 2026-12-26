package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.NearSolveAlert
import org.junit.Assert.assertTrue
import org.junit.Test

class NearSolveAlertTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(NearSolveAlert.wrongTiles(listOf(1,2,3,4,5,6,7,8,0)) == 0)
        assertTrue(NearSolveAlert.isNear(listOf(1,2,3,4,5,6,8,7,0)))
        assertTrue(NearSolveAlert.label(listOf(1,2,3,0)) == "SOLVED")
        assertTrue(NearSolveAlert.label(listOf(3,2,1,5,4,6,8,7,0)) == "PLAYING")
    }
}
