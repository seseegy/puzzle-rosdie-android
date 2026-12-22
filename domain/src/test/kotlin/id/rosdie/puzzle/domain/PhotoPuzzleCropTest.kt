package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.PhotoPuzzleCrop
import org.junit.Assert.assertTrue
import org.junit.Test

class PhotoPuzzleCropTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(PhotoPuzzleCrop.squareSide(1200, 900) == 900)
        assertTrue(PhotoPuzzleCrop.cropOrigin(1200, 900) == (150 to 0))
        assertTrue(PhotoPuzzleCrop.tileSide(1200, 900, 3) == 300)
        assertTrue(PhotoPuzzleCrop.isSharpEnough(1200, 900, 4))
        assertTrue(!PhotoPuzzleCrop.isSharpEnough(400, 400, 6))
        assertTrue(PhotoPuzzleCrop.maxSharpSize(1200, 900) == 6)
        assertTrue(PhotoPuzzleCrop.maxSharpSize(360, 360) == 3)
    }
}
