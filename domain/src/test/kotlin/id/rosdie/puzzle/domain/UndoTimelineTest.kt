package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.UndoTimeline
import org.junit.Assert.assertEquals
import org.junit.Test

class UndoTimelineTest {

    @Test
    fun `slider ends map to now and full undo`() {
        assertEquals(0, UndoTimeline.stepsBack(1f, 10))
        assertEquals(10, UndoTimeline.stepsBack(0f, 10))
        assertEquals(5, UndoTimeline.stepsBack(0.5f, 10))
        assertEquals(3, UndoTimeline.stepsBack(0.7f, 10))
    }

    @Test
    fun `slider values clamp and empty depth is safe`() {
        assertEquals(0, UndoTimeline.stepsBack(2f, 10))
        assertEquals(10, UndoTimeline.stepsBack(-1f, 10))
        assertEquals(0, UndoTimeline.stepsBack(0f, 0))
        assertEquals(1f, UndoTimeline.sliderFor(3, 0), 0.001f)
    }

    @Test
    fun `sliderFor inverts stepsBack`() {
        for (depth in 1..12) {
            for (back in 0..depth) {
                assertEquals(back, UndoTimeline.stepsBack(UndoTimeline.sliderFor(back, depth), depth))
            }
        }
    }

    @Test
    fun `board delta counts moved tiles`() {
        assertEquals(0, UndoTimeline.boardDelta(listOf(1, 2, 3, 0), listOf(1, 2, 3, 0)))
        assertEquals(2, UndoTimeline.boardDelta(listOf(1, 2, 3, 0), listOf(1, 3, 2, 0)))
        assertEquals(4, UndoTimeline.boardDelta(listOf(4, 3, 2, 1), listOf(1, 2, 3, 4)))
    }
}
