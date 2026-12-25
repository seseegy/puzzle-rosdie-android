package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.EdgeTileFocus
import org.junit.Assert.assertTrue
import org.junit.Test

class EdgeTileFocusTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(EdgeTileFocus.isEdge(0, 3) && EdgeTileFocus.isEdge(5, 3))
        assertTrue(!EdgeTileFocus.isEdge(4, 3))
        assertTrue(EdgeTileFocus.edgeTotal(3) == 8)
        assertTrue(EdgeTileFocus.edgeTotal(4) == 12)
        assertTrue(EdgeTileFocus.edgeCorrect(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 7)
        assertTrue(EdgeTileFocus.edgePercent(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == 87)
    }
}
