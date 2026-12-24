package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.DifficultyCurve
import org.junit.Assert.assertTrue
import org.junit.Test

class DifficultyCurveTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(DifficultyCurve.suggestedSize(0) == 2)
        assertTrue(DifficultyCurve.suggestedSize(3) == 3)
        assertTrue(DifficultyCurve.suggestedSize(50) == 5)
        assertTrue(DifficultyCurve.winsToNextSize(10) == 5)
        assertTrue(DifficultyCurve.winsToNextSize(120) == 0)
        assertTrue(DifficultyCurve.isReady(15, 4) && !DifficultyCurve.isReady(15, 5))
    }
}
