package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HapticPatterns
import id.rosdie.puzzle.domain.model.HapticStyle
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class HapticPatternsTest {

    @Test
    fun `standard style keeps the original patterns`() {
        assertEquals(12L, HapticPatterns.moveDurationMs(HapticStyle.STANDARD))
        assertEquals(0.55f, HapticPatterns.moveAmplitude(HapticStyle.STANDARD), 0.001f)
        assertEquals(28L, HapticPatterns.invalidDurationMs(HapticStyle.STANDARD))
        assertEquals(listOf(0L, 40L, 60L, 40L, 60L, 120L), HapticPatterns.winTimings(HapticStyle.STANDARD))
    }

    @Test
    fun `styles grow stronger from soft to punchy`() {
        assertTrue(HapticPatterns.moveDurationMs(HapticStyle.SOFT) < HapticPatterns.moveDurationMs(HapticStyle.STANDARD))
        assertTrue(HapticPatterns.moveDurationMs(HapticStyle.STANDARD) < HapticPatterns.moveDurationMs(HapticStyle.PUNCHY))
        assertTrue(HapticPatterns.moveAmplitude(HapticStyle.SOFT) < HapticPatterns.moveAmplitude(HapticStyle.PUNCHY))
        assertTrue(HapticPatterns.winDurationMs(HapticStyle.SOFT) < HapticPatterns.winDurationMs(HapticStyle.PUNCHY))
    }

    @Test
    fun `win waveform timings and amplitudes align`() {
        for (style in HapticStyle.entries) {
            val timings = HapticPatterns.winTimings(style)
            val amplitudes = HapticPatterns.winAmplitudes(style)
            assertEquals(timings.size, amplitudes.size)
            assertEquals(0L, timings.first())
            assertTrue(amplitudes.all { it in 0f..1f })
            assertTrue(timings.all { it >= 0 })
            assertEquals(timings.sum(), HapticPatterns.winDurationMs(style))
        }
    }
}
