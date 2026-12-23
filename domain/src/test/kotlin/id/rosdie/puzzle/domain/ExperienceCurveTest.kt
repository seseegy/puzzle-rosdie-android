package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ExperienceCurve
import org.junit.Assert.assertTrue
import org.junit.Test

class ExperienceCurveTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(ExperienceCurve.xpForLevel(1) == 0)
        assertTrue(ExperienceCurve.xpForLevel(2) == 100)
        assertTrue(ExperienceCurve.xpForLevel(4) == 600)
        assertTrue(ExperienceCurve.levelForXp(0) == 1)
        assertTrue(ExperienceCurve.levelForXp(299) == 2)
        assertTrue(ExperienceCurve.levelForXp(300) == 3)
        assertTrue(ExperienceCurve.xpToNext(150) == 150)
        assertTrue(ExperienceCurve.progressPercent(200) == 50)
    }
}
