package id.rosdie.puzzle.domain.model

/** Isi energi: satu energi kembali tiap beberapa menit. */
object EnergyRefillPlan {
    fun minutesPerEnergy(): Int = 10
    fun energyAfter(minutes: Int, maxEnergy: Int): Int =
        (minutes.coerceAtLeast(0) / minutesPerEnergy()).coerceAtMost(maxEnergy.coerceAtLeast(0))
    fun minutesToFull(current: Int, maxEnergy: Int): Int =
        (maxEnergy - current).coerceAtLeast(0) * minutesPerEnergy()
}
