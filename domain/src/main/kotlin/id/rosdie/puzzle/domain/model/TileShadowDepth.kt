package id.rosdie.puzzle.domain.model

/** Kedalaman bayangan ubin: ubin jauh dari rumah tampak lebih terangkat. */
object TileShadowDepth {

    /** Tinggi bayangan dalam dp dari jarak ubin ke rumah. */
    fun elevationDp(distanceToHome: Int): Int = when {
        distanceToHome <= 0 -> 0
        distanceToHome == 1 -> 2
        distanceToHome == 2 -> 4
        else -> 8
    }

    /** Kepekatan bayangan dalam persen. */
    fun alphaPercent(distanceToHome: Int): Int = when {
        distanceToHome <= 0 -> 0
        distanceToHome == 1 -> 15
        distanceToHome == 2 -> 25
        else -> 40
    }

    /** Benar bila ubin tampak terangkat dari papan. */
    fun isLifted(distanceToHome: Int): Boolean = elevationDp(distanceToHome) > 0
}
