package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MoveSoundVolume
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MoveSoundVolumeTest {
    @Test
    fun `defaults and clamp`() {
        val v = MoveSoundVolume()
        assertEquals(0.8f, v.volume(MoveSoundVolume.Event.MOVE), 0.001f)
        assertEquals(1.0f, v.withVolume(MoveSoundVolume.Event.MOVE, 2f)
            .volume(MoveSoundVolume.Event.MOVE), 0.001f)
        assertEquals(0f, v.withVolume(MoveSoundVolume.Event.WIN, -1f)
            .volume(MoveSoundVolume.Event.WIN), 0.001f)
    }

    @Test
    fun `mute detection`() {
        assertFalse(MoveSoundVolume().isMuted())
        assertTrue(MoveSoundVolume(0f, 0f, 0f, 0f).isMuted())
    }
}
