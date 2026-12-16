package org.lokey.app

data class KeyboardProfile(
    val id: String,
    val name: String,
    val horizontalMarginDp: Float,
    val keyGapDp: Float,
    val verticalGapDp: Float,
    val indentedRowInsetDp: Float,
    val cornerRadiusDp: Float
)

object KeyboardProfiles {
    val all = listOf(
        KeyboardProfile("balanced", "Bilanciato", 5f, 4f, 5f, 15f, 8f),
        KeyboardProfile("compact", "Compatto", 3f, 2f, 3f, 10f, 5f),
        KeyboardProfile("comfort", "Comfort", 7f, 5f, 7f, 18f, 10f),
        KeyboardProfile("classic", "Classico", 5f, 3f, 4f, 15f, 3f)
    )

    fun get(id: String): KeyboardProfile =
        all.firstOrNull { it.id == id } ?: all.first()
}
