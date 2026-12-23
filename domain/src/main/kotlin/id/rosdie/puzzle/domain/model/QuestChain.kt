package id.rosdie.puzzle.domain.model

/** Rantai misi: selesaikan tahap berurutan untuk bonus yang naik. */
object QuestChain {

    /** Persen rantai selesai. */
    fun percent(completed: Int, total: Int = 5): Int {
        if (total <= 0) return 0
        return completed.coerceIn(0, total) * 100 / total
    }

    /** Bonus poin untuk tahap ke-[stage], mulai 1. */
    fun bonusForStage(stage: Int): Int =
        if (stage <= 0) 0 else stage * 20

    /** Total bonus rantai penuh. */
    fun totalBonus(total: Int = 5): Int {
        var sum = 0
        for (stage in 1..total.coerceAtLeast(0)) {
            sum += bonusForStage(stage)
        }
        return sum
    }

    /** Label keadaan rantai. */
    fun label(completed: Int, total: Int = 5): String = when {
        total > 0 && completed >= total -> "complete"
        completed <= 0 -> "start"
        else -> "going"
    }
}
