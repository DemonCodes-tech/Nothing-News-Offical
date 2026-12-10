package com.example.localization

import android.content.Context
import android.content.ContextWrapper
import android.content.res.Configuration
import android.content.res.Resources
import androidx.compose.runtime.staticCompositionLocalOf
import java.util.Locale

enum class AppLanguageOption(
    val storageKey: String,
    val bcp47Tag: String,
    val endonym: String,
    val shortCode: String,
    val isRtl: Boolean
) {
    SYSTEM(
        storageKey = "SYSTEM",
        bcp47Tag = "",
        endonym = "Auto",
        shortCode = "AUTO",
        isRtl = false
    ),
    ARABIC(
        storageKey = "AR",
        bcp47Tag = "ar",
        endonym = "العربية",
        shortCode = "AR",
        isRtl = true
    ),
    CHINESE_SIMPLIFIED(
        storageKey = "ZH_CN",
        bcp47Tag = "zh-CN",
        endonym = "简体中文",
        shortCode = "简中",
        isRtl = false
    ),
    CHINESE_TRADITIONAL(
        storageKey = "ZH_TW",
        bcp47Tag = "zh-TW",
        endonym = "繁體中文",
        shortCode = "繁中",
        isRtl = false
    ),
    ENGLISH(
        storageKey = "EN",
        bcp47Tag = "en",
        endonym = "English",
        shortCode = "EN",
        isRtl = false
    ),
    FRENCH(
        storageKey = "FR",
        bcp47Tag = "fr",
        endonym = "Français",
        shortCode = "FR",
        isRtl = false
    ),
    RUSSIAN(
        storageKey = "RU",
        bcp47Tag = "ru",
        endonym = "Русский",
        shortCode = "RU",
        isRtl = false
    ),
    SPANISH(
        storageKey = "ES",
        bcp47Tag = "es",
        endonym = "Español",
        shortCode = "ES",
        isRtl = false
    );

    fun toJavaLocale(): Locale = when (this) {
        SYSTEM -> Locale.getDefault()
        ARABIC -> Locale("ar")
        CHINESE_SIMPLIFIED -> Locale.SIMPLIFIED_CHINESE
        CHINESE_TRADITIONAL -> Locale.TRADITIONAL_CHINESE
        ENGLISH -> Locale.ENGLISH
        FRENCH -> Locale.FRENCH
        RUSSIAN -> Locale("ru")
        SPANISH -> Locale("es")
    }

    companion object {
        val selectableLanguages: List<AppLanguageOption> = listOf(
            ARABIC,
            CHINESE_SIMPLIFIED,
            CHINESE_TRADITIONAL,
            ENGLISH,
            FRENCH,
            RUSSIAN,
            SPANISH
        )

        fun fromStorageKey(raw: String?): AppLanguageOption {
            return entries.find { it.storageKey.equals(raw, ignoreCase = true) || it.name.equals(raw, ignoreCase = true) }
                ?: SYSTEM
        }
    }
}

val LocalAppLanguage = staticCompositionLocalOf { AppLanguageOption.ENGLISH }
val LocalSelectedAppLanguageOption = staticCompositionLocalOf { AppLanguageOption.SYSTEM }

private class LocalizedResourcesContextWrapper(
    base: Context,
    private val localizedResources: Resources
) : ContextWrapper(base) {
    override fun getResources(): Resources = localizedResources
}

object AppLanguageManager {
    private const val PREFS_NAME = "nothing_news_prefs"
    private const val KEY_APP_LANGUAGE = "app_language"

    fun loadSavedPreference(context: Context?): AppLanguageOption {
        if (context == null) return AppLanguageOption.SYSTEM
        val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
        return AppLanguageOption.fromStorageKey(prefs.getString(KEY_APP_LANGUAGE, AppLanguageOption.SYSTEM.storageKey))
    }

    fun savePreference(context: Context?, option: AppLanguageOption) {
        context?.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            ?.edit()
            ?.putString(KEY_APP_LANGUAGE, option.storageKey)
            ?.apply()
    }

    fun resolveFromLocale(locale: Locale = Locale.getDefault()): AppLanguageOption {
        return when (locale.language.lowercase(Locale.ROOT)) {
            "ar" -> AppLanguageOption.ARABIC
            "fr" -> AppLanguageOption.FRENCH
            "ru" -> AppLanguageOption.RUSSIAN
            "es" -> AppLanguageOption.SPANISH
            "zh" -> {
                val script = locale.script
                val country = locale.country.uppercase(Locale.ROOT)
                if (script.equals("Hant", ignoreCase = true) || country in setOf("TW", "HK", "MO")) {
                    AppLanguageOption.CHINESE_TRADITIONAL
                } else {
                    AppLanguageOption.CHINESE_SIMPLIFIED
                }
            }
            else -> AppLanguageOption.ENGLISH
        }
    }

    fun resolveEffective(
        option: AppLanguageOption,
        systemLocale: Locale = Locale.getDefault()
    ): AppLanguageOption {
        return if (option == AppLanguageOption.SYSTEM) {
            resolveFromLocale(systemLocale)
        } else {
            option
        }
    }

    fun getEffectiveLanguage(
        context: Context?,
        systemLocale: Locale = context?.resources?.configuration?.locales?.get(0) ?: Locale.getDefault()
    ): AppLanguageOption {
        return resolveEffective(loadSavedPreference(context), systemLocale)
    }

    fun createLocalizedContext(
        base: Context,
        resolvedLanguage: AppLanguageOption
    ): Context {
        val targetLocale = resolvedLanguage.toJavaLocale()
        val config = Configuration(base.resources.configuration)
        config.setLocale(targetLocale)
        config.setLayoutDirection(targetLocale)
        val configContext = base.createConfigurationContext(config)
        return LocalizedResourcesContextWrapper(base, configContext.resources)
    }

    fun localizedTagLabel(lang: AppLanguageOption): String = when (lang) {
        AppLanguageOption.SYSTEM -> "Auto"
        AppLanguageOption.ARABIC -> "العربية (Arabic)"
        AppLanguageOption.CHINESE_SIMPLIFIED -> "简体中文 (Simplified)"
        AppLanguageOption.CHINESE_TRADITIONAL -> "繁體中文 (Traditional)"
        AppLanguageOption.ENGLISH -> "English"
        AppLanguageOption.FRENCH -> "Français"
        AppLanguageOption.RUSSIAN -> "Русский"
        AppLanguageOption.SPANISH -> "Español"
    }
}
