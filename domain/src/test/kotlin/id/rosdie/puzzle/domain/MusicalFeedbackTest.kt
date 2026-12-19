package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MusicalFeedback
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MusicalFeedbackTest {

    @Test
    fun `pitch starts at base rate and ends one octave up`() {
        assertEquals(1.0f, MusicalFeedback.rateFor(0, 15), 0.001f)
        assertEquals(2.0f, MusicalFeedback.rateFor(15, 15), 0.001f)
        assertEquals(0, MusicalFeedback.semitonesFor(0, 15))
        assertEquals(12, MusicalFeedback.semitonesFor(15, 15))
    }

    @Test
    fun `pitch rises monotonically with progress`() {
        var previous = 0f
        for (correct in 0..15) {
            val rate = MusicalFeedback.rateFor(correct, 15)
            assertTrue("rate $rate at $correct below $previous", rate >= previous)
            previous = rate
        }
    }

    @Test
    fun `step index covers all pentatonic steps`() {
        val seen = (0..15).map { MusicalFeedback.stepIndex(it, 15) }.toSet()
        assertEquals(setOf(0, 1, 2, 3, 4, 5), seen)
        assertEquals(0, MusicalFeedback.stepIndex(0, 0))
        assertEquals(5, MusicalFeedback.stepIndex(99, 15))
    }

    @Test
    fun `frequency scales with the rate`() {
        assertEquals(1250.0, MusicalFeedback.frequencyFor(1250.0, 0, 15), 0.01)
        assertEquals(2500.0, MusicalFeedback.frequencyFor(1250.0, 15, 15), 0.01)
    }

    @Test
    fun `step rose only when the step increases`() {
        assertTrue(MusicalFeedback.stepRose(0, 15, 15))
        assertFalse(MusicalFeedback.stepRose(15, 0, 15))
        assertFalse(MusicalFeedback.stepRose(3, 3, 15))
    }
}
