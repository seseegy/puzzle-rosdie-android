package id.rosdie.puzzle.domain

import id.rosdie.puzzle.domain.model.HomeCluster
import org.junit.Assert.assertTrue
import org.junit.Test

class HomeClusterTest {
    @Test
    fun `feature checks pass`() {
        assertTrue(HomeCluster.clustered(listOf(1,2,3,4,5,6,7,8,0),3) == 6)
        assertTrue(HomeCluster.clustered(listOf(1,3,2,0),2) == 0)
        assertTrue(HomeCluster.points(listOf(1,2,3,0),2) == 12)
    }
}
