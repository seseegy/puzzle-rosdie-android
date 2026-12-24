package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.BlankDistance
import org.junit.Assert.assertTrue
import org.junit.Test

class BlankDistanceTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(BlankDistance.manhattan(0, 8, 3) == 4)
        assertTrue(BlankDistance.manhattan(4, 4, 3) == 0)
        assertTrue(BlankDistance.blankTo(listOf(1, 2, 3, 0), 0, 2) == 2)
        assertTrue(BlankDistance.isNextTo(listOf(1, 0, 3, 2), 0, 2))
        assertTrue(BlankDistance.blankTo(listOf(1, 2, 3, 4), 0, 2) == -1)
    }
}
