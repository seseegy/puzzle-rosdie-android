package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.EdgeMastery
import org.junit.Assert.assertTrue
import org.junit.Test

class EdgeMasteryTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(EdgeMastery.edgePercent(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 100)
        assertTrue(EdgeMastery.edgePercent(listOf(2, 1, 3, 4, 5, 6, 7, 8, 0), 3) == 75)
        assertTrue(EdgeMastery.cornerPercent(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 100)
        assertTrue(EdgeMastery.edgeRemaining(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 0)
        assertTrue(EdgeMastery.edgeRemaining(listOf(2, 1, 3, 4, 5, 6, 7, 8, 0), 3) == 2)
    }
}
