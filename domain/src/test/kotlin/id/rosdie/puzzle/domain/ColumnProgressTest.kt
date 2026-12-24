package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ColumnProgress
import org.junit.Assert.assertTrue
import org.junit.Test

class ColumnProgressTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ColumnProgress.correctInColumn(listOf(1, 9, 3, 4, 9, 6, 7, 9, 0), 3, 0) == 3)
        assertTrue(ColumnProgress.allColumns(listOf(1, 2, 3, 4, 5, 6, 7, 8, 0), 3) == listOf(3, 3, 2))
        assertTrue(ColumnProgress.bestColumn(listOf(1, 9, 9, 4, 9, 9, 7, 9, 0), 3) == 0)
        assertTrue(ColumnProgress.correctInColumn(listOf(1, 2), 3, 5) == 0)
    }
}
