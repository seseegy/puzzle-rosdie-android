package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.VoiceAnnouncer
import org.junit.Assert.assertTrue
import org.junit.Test

class VoiceAnnouncerTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(VoiceAnnouncer.positionName(4, 3, true) == "row 2 column 2")
        assertTrue(VoiceAnnouncer.positionName(4, 3, false) == "baris 2 kolom 2")
        assertTrue(VoiceAnnouncer.moveAnnouncement(5, 3, 4, 3, true).contains("Tile 5"))
        assertTrue(VoiceAnnouncer.progressAnnouncement(6, 8, true) == "6 of 8 tiles are home")
        assertTrue(VoiceAnnouncer.winAnnouncement(40, 90, false).contains("40"))
        assertTrue(VoiceAnnouncer.positionName(99, 3, true) == "")
    }
}
