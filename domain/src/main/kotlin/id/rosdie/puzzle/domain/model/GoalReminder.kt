package id.rosdie.puzzle.domain.model

/** Pengingat target: kapan pengingat boleh tampil. */
object GoalReminder {

    /** Benar bila pengingat boleh tampil pada jam [hour]. */
    fun shouldRemind(hour: Int, goalMet: Boolean, remindedToday: Boolean): Boolean =
        !goalMet && !remindedToday && hour in 9..20

    /** Jam pengingat berikutnya, atau -1 bila tidak perlu. */
    fun nextHour(hour: Int, goalMet: Boolean): Int = when {
        goalMet -> -1
        hour < 9 -> 9
        hour in 9..20 -> hour
        else -> -1
    }

    /** Benar bila jam ini jam tenang. */
    fun isQuietHour(hour: Int): Boolean = hour !in 9..20
}
