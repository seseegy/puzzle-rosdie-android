package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.TileTapFeedbackPlan
import org.junit.Assert.assertTrue
import org.junit.Test

class TileTapFeedbackPlanTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(TileTapFeedbackPlan.vibrationMs(true, true) == 60)
        assertTrue(TileTapFeedbackPlan.vibrationMs(true, false) == 25)
        assertTrue(TileTapFeedbackPlan.vibrationMs(false, false) == 10)
        assertTrue(TileTapFeedbackPlan.pitchStep(true, true) == 4)
    }
}
