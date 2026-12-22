package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.GalleryFilterPreview
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class GalleryFilterPreviewTest {
    @Test
    fun `cycle and labels`() {
        assertEquals(GalleryFilterPreview.Filter.GRAYSCALE,
            GalleryFilterPreview.next(GalleryFilterPreview.Filter.NONE))
        assertEquals(GalleryFilterPreview.Filter.NONE,
            GalleryFilterPreview.next(GalleryFilterPreview.Filter.POSTER))
        assertEquals("filter_sepia", GalleryFilterPreview.labelKey(GalleryFilterPreview.Filter.SEPIA))
    }

    @Test
    fun `strength rules`() {
        assertFalse(GalleryFilterPreview.modifiesPixels(GalleryFilterPreview.Filter.NONE))
        assertTrue(GalleryFilterPreview.modifiesPixels(GalleryFilterPreview.Filter.EDGE))
        assertEquals(0, GalleryFilterPreview.defaultStrength(GalleryFilterPreview.Filter.NONE))
        assertEquals(100, GalleryFilterPreview.defaultStrength(GalleryFilterPreview.Filter.INVERT))
    }
}
