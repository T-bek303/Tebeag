package com.example.data.i18n

enum class AppLanguage(
    val code: String,
    val displayName: String,
    val shortLabel: String,
    val flagEmoji: String
) {
    ENGLISH(
        code = "en",
        displayName = "English",
        shortLabel = "EN",
        flagEmoji = "🇺🇸"
    ),
    INDONESIAN(
        code = "id",
        displayName = "Bahasa Indonesia",
        shortLabel = "ID",
        flagEmoji = "🇮🇩"
    );

    companion object {
        fun fromCode(code: String): AppLanguage {
            return entries.find { it.code.equals(code, ignoreCase = true) } ?: ENGLISH
        }
    }
}
