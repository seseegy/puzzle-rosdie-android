package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PictureProgressPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class PictureProgressPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PictureProgressPlan.percent(4, 8) == 50)
        assertTrue(PictureProgressPlan.percent(8, 8) == 100)
        assertTrue(PictureProgressPlan.label(8, 8) == "WHOLE")
        assertTrue(PictureProgressPlan.percent(1, 0) == 0)
    }
}
