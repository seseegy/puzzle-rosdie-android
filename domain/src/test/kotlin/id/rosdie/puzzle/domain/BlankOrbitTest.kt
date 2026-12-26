package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlankOrbit
import org.junit.Assert.assertTrue
import org.junit.Test

class BlankOrbitTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BlankOrbit.distanceFromCenter(listOf(1,2,3,4,0,6,7,8,5),3) == 0)
        assertTrue(BlankOrbit.zone(listOf(1,2,3,4,5,6,7,8,0),3) == "FAR")
        assertTrue(BlankOrbit.isCenter(listOf(1,2,3,4,0,6,7,8,5),3))
        assertTrue(BlankOrbit.zone(listOf(1,2,3),3) == "NONE")
    }
}
