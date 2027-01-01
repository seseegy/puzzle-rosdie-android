package id.rosdie.puzzle.domain.model

/** Hemat energi: tingkat efek dari baterai. */
object EnergySaverPlan {
    fun effectLevel(batteryPercent: Int): Int = when { batteryPercent >= 50 -> 3; batteryPercent >= 25 -> 2; batteryPercent >= 10 -> 1; else -> 0 }
    fun label(batteryPercent: Int): String = if (effectLevel(batteryPercent) == 0) "MINIMAL" else "NORMAL"
}
