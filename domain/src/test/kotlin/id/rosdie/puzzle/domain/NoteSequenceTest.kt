package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.NoteSequence
import org.junit.Assert.assertTrue
import org.junit.Test

class NoteSequenceTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(NoteSequence.frequencyHz(0) == 262)
        assertTrue(NoteSequence.frequencyHz(7) == 659)
        assertTrue(NoteSequence.frequencyHz(8) == 262)
        assertTrue(NoteSequence.isTopNote(7) && !NoteSequence.isTopNote(3))
        assertTrue(NoteSequence.winNotes().size == 4)
        assertTrue(NoteSequence.winNotes().last() == 1047)
    }
}
