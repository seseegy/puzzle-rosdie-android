package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ScrambleDepth
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ScrambleDepthTest {

    @Test
    fun `solved board scores zero`() {
        val solved = listOf(1, 2, 3, 4, 5, 6, 7, 8, 0)
        assertEquals(0, ScrambleDepth.manhattanSum(solved, 3))
        assertEquals(0, ScrambleDepth.inversions(solved))
        assertEquals(0, ScrambleDepth.difficultyScore(solved, 3))
    }

    @Test
    fun `scrambled board scores higher`() {
        val hard = listOf(8, 7, 6, 5, 4, 3, 2, 1, 0)
        assertTrue(ScrambleDepth.manhattanSum(hard, 3) > 0)
        assertEquals(28, ScrambleDepth.inversions(hard))
        assertTrue(ScrambleDepth.difficultyScore(hard, 3) > ScrambleDepth.difficultyScore(listOf(1, 2, 3, 4, 5, 6, 7, 0, 8), 3))
    }
}
