package id.rosdie.puzzle.domain.model

/** Rencana hemat baterai: tingkat penghematan dari persen baterai. */
object BatterySaverPlan {

    enum class Level { OFF, LIGHT, STRONG }

    fun level(batteryPercent: Int, charging: Boolean): Level {
        if (charging) return Level.OFF
        return when {
            batteryPercent <= 15 -> Level.STRONG
            batteryPercent <= 35 -> Level.LIGHT
            else -> Level.OFF
        }
    }

    /** Durasi animasi ubin dalam milidetik. */
    fun animationMs(level: Level): Int = when (level) {
        Level.OFF -> 180
        Level.LIGHT -> 100
        Level.STRONG -> 0
    }

    /** Benar bila efek latar boleh berjalan. */
    fun backgroundEffects(level: Level): Boolean = level == Level.OFF

    /** Batas bingkai per detik untuk animasi. */
    fun frameCap(level: Level): Int = when (level) {
        Level.OFF -> 120
        Level.LIGHT -> 60
        Level.STRONG -> 30
    }

    /** Perkiraan hemat persen dari tingkat ini. */
    fun savingPercent(level: Level): Int = when (level) {
        Level.OFF -> 0
        Level.LIGHT -> 18
        Level.STRONG -> 42
    }
}
