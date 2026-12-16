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
        KeyboardProfile("balanced", "Android · Gboard", 5f, 4f, 5f, 15f, 8f),
        KeyboardProfile("compact", "Samsung · Keyboard", 4f, 3f, 4f, 13f, 7f),
        KeyboardProfile("comfort", "iOS · Apple", 6f, 4f, 6f, 16f, 10f),
        KeyboardProfile("classic", "Essenziale", 5f, 3f, 4f, 15f, 3f)
    )

    fun get(id: String): KeyboardProfile =
        all.firstOrNull { it.id == id } ?: all.first()
}
