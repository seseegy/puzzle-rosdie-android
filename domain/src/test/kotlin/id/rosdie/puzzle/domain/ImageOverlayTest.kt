package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ImageOverlay
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class ImageOverlayTest {

    @Test
    fun `number shows on large tiles when enabled`() {
        assertTrue(ImageOverlay.shouldShowNumber(enabled = true, tileSizeDp = 64f, hideNumbers = false))
        assertTrue(ImageOverlay.shouldShowNumber(enabled = true, tileSizeDp = 40f, hideNumbers = false))
    }

    @Test
    fun `number hides on small tiles`() {
        assertFalse(ImageOverlay.shouldShowNumber(enabled = true, tileSizeDp = 39f, hideNumbers = false))
        assertFalse(ImageOverlay.shouldShowNumber(enabled = true, tileSizeDp = 12f, hideNumbers = false))
    }

    @Test
    fun `disabled overlay and blind mode hide the number`() {
        assertFalse(ImageOverlay.shouldShowNumber(enabled = false, tileSizeDp = 64f, hideNumbers = false))
        assertFalse(ImageOverlay.shouldShowNumber(enabled = true, tileSizeDp = 64f, hideNumbers = true))
    }
}
