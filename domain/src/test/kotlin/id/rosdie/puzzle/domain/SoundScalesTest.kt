package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SoundScales
import id.rosdie.puzzle.domain.model.SoundScales.Scale
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SoundScalesTest {

    @Test
    fun `pentatonic steps wrap by octave`() {
        assertEquals(0, SoundScales.semitoneAt(Scale.PENTATONIC, 0))
        assertEquals(9, SoundScales.semitoneAt(Scale.PENTATONIC, 4))
        assertEquals(12, SoundScales.semitoneAt(Scale.PENTATONIC, 5))
        assertEquals(16, SoundScales.semitoneAt(Scale.PENTATONIC, 7))
    }

    @Test
    fun `frequency follows semitone`() {
        assertEquals(440.0, SoundScales.frequencyHz(0), 0.01)
        assertEquals(880.0, SoundScales.frequencyHz(12), 0.01)
        assertTrue(SoundScales.frequencyHz(7) > SoundScales.frequencyHz(0))
    }

    @Test
    fun `step from correct tiles`() {
        assertEquals(6, SoundScales.stepFor(6))
        assertEquals(0, SoundScales.stepFor(-2))
    }
}
