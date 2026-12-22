package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.SwipeSensitivity
import org.junit.Assert.assertTrue
import org.junit.Test

class SwipeSensitivityTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(SwipeSensitivity.minDistanceDp(SwipeSensitivity.Preset.FAST) == 18)
        assertTrue(SwipeSensitivity.accepts(SwipeSensitivity.Preset.NORMAL, 40f, 0f))
        assertTrue(SwipeSensitivity.accepts(SwipeSensitivity.Preset.NORMAL, 0f, 250f))
        assertTrue(!SwipeSensitivity.accepts(SwipeSensitivity.Preset.NORMAL, 10f, 100f))
        assertTrue(SwipeSensitivity.direction(5f, 1f) == 0)
        assertTrue(SwipeSensitivity.direction(1f, -5f) == 3)
        assertTrue(SwipeSensitivity.direction(0f, 0f) == -1)
    }
}
