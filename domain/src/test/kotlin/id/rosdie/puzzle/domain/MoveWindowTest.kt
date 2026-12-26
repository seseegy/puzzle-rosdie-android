package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.MoveWindow
import org.junit.Assert.assertTrue
import org.junit.Test

class MoveWindowTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(MoveWindow.goodInWindow(listOf(true,false,true,true),3) == 2)
        assertTrue(MoveWindow.percent(listOf(true,true,true,false),4) == 75)
        assertTrue(MoveWindow.isHot(listOf(true,true,true,true,false),5))
        assertTrue(MoveWindow.percent(emptyList(),5) == 0)
    }
}
