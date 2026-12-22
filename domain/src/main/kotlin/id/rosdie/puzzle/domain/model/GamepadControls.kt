package id.rosdie.puzzle.domain.model

/** Kontrol gamepad: D-pad, tombol aksi, dan pengulangan tahan. */
object GamepadControls {

    enum class Action { MOVE_UP, MOVE_DOWN, MOVE_LEFT, MOVE_RIGHT, UNDO, HINT, PAUSE, CONFIRM, NONE }

    /** Aksi dari kode tombol gamepad umum. */
    fun actionFor(button: String): Action = when (button.trim().uppercase()) {
        "DPAD_UP" -> Action.MOVE_UP
        "DPAD_DOWN" -> Action.MOVE_DOWN
        "DPAD_LEFT" -> Action.MOVE_LEFT
        "DPAD_RIGHT" -> Action.MOVE_RIGHT
        "BUTTON_B", "BUTTON_X" -> Action.UNDO
        "BUTTON_Y" -> Action.HINT
        "BUTTON_START", "BUTTON_SELECT" -> Action.PAUSE
        "BUTTON_A" -> Action.CONFIRM
        else -> Action.NONE
    }

    /** Jeda pengulangan saat tombol ditahan, milidetik. */
    fun repeatDelayMs(heldMs: Int): Int = when {
        heldMs < 400 -> 400
        heldMs < 1200 -> 180
        else -> 90
    }

    /** Jumlah gerak dari menahan tombol selama [heldMs]. */
    fun repeatsFor(heldMs: Int): Int {
        if (heldMs < 400) return 1
        if (heldMs < 1200) return 1 + (heldMs - 400) / 180
        return 1 + 800 / 180 + (heldMs - 1200) / 90
    }

    /** Benar bila aksi menggerakkan ubin. */
    fun isMove(action: Action): Boolean = action in setOf(
        Action.MOVE_UP, Action.MOVE_DOWN, Action.MOVE_LEFT, Action.MOVE_RIGHT
    )
}
