package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.OpeningGuide
import org.junit.Assert.assertTrue
import org.junit.Test

class OpeningGuideTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(OpeningGuide.firstRowTiles(4) == listOf(1, 2, 3, 4))
        assertTrue(OpeningGuide.nextTarget(listOf(1,3,2,4,5,6,7,8,0), 3) == 2)
        assertTrue(OpeningGuide.nextTarget(listOf(1,2,3,4,5,6,7,8,0), 3) == null)
        assertTrue(OpeningGuide.firstRowPercent(listOf(1,3,2,4,5,6,7,8,0), 3) == 33)
        assertTrue(OpeningGuide.needsRotationTrick(listOf(1,3,2,4,5,6,7,8,0), 3))
        assertTrue(!OpeningGuide.needsRotationTrick(listOf(1,2,3,4,5,6,7,8,0), 3))
    }
}
