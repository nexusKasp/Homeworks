package ru.hw4.atlas

import android.content.Context

class Settings(context: Context) {
    private val prefs = context.getSharedPreferences("hw4_settings", Context.MODE_PRIVATE)

    val onboardingDone: Boolean
        get() = prefs.getBoolean("onboarding_done", false)

    fun completeOnboarding() {
        prefs.edit().putBoolean("onboarding_done", true).apply()
    }

    var sortRule: SortRule
        get() {
            val saved = prefs.getString("sort_rule", null)
            return SortRule.entries.firstOrNull { it.name == saved } ?: SortRule.ALPHABET
        }
        set(value) {
            prefs.edit().putString("sort_rule", value.name).apply()
        }
}
