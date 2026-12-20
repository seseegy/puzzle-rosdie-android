package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.ImageFilter
import id.rosdie.puzzle.domain.model.ImageFilters
import org.junit.Assert.assertEquals
import org.junit.Test

class ImageFiltersTest {

    @Test
    fun `every matrix has twenty values`() {
        for (filter in ImageFilter.entries) {
            assertEquals(20, ImageFilters.matrix(filter).size)
        }
    }

    @Test
    fun `none leaves pixels unchanged`() {
        assertEquals(Triple(10, 128, 250), ImageFilters.applyToPixel(ImageFilter.NONE, 10, 128, 250))
    }

    @Test
    fun `grayscale uses luminance weights`() {
        assertEquals(Triple(76, 76, 76), ImageFilters.applyToPixel(ImageFilter.GRAYSCALE, 255, 0, 0))
        assertEquals(Triple(149, 149, 149), ImageFilters.applyToPixel(ImageFilter.GRAYSCALE, 0, 255, 0))
        assertEquals(Triple(255, 255, 255), ImageFilters.applyToPixel(ImageFilter.GRAYSCALE, 255, 255, 255))
    }

    @Test
    fun `invert flips every channel`() {
        assertEquals(Triple(245, 127, 5), ImageFilters.applyToPixel(ImageFilter.INVERT, 10, 128, 250))
        assertEquals(Triple(255, 255, 255), ImageFilters.applyToPixel(ImageFilter.INVERT, 0, 0, 0))
    }

    @Test
    fun `edge pushes dark to black and light to white`() {
        assertEquals(Triple(0, 0, 0), ImageFilters.applyToPixel(ImageFilter.EDGE, 0, 0, 0))
        assertEquals(Triple(255, 255, 255), ImageFilters.applyToPixel(ImageFilter.EDGE, 255, 255, 255))
        assertEquals(Triple(129, 129, 129), ImageFilters.applyToPixel(ImageFilter.EDGE, 128, 128, 128))
        assertEquals(Triple(0, 0, 0), ImageFilters.applyToPixel(ImageFilter.EDGE, 40, 40, 40))
    }
}
