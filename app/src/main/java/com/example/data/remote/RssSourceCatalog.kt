package com.example.data.remote

import com.example.localization.AppLanguageOption

data class RssFeedSpec(
    val id: String,
    val outletName: String,
    val outletCode: String,
    val feedUrl: String,
    val languageCode: String = "en",
    val categoryHint: String = "GLOBAL",
    val isCustom: Boolean = false
)

data class CustomRssFeed(
    val id: String,
    val name: String,
    val url: String,
    val categoryHint: String = "GLOBAL",
    val languageCode: String = "custom"
) {
    fun toFeedSpec(): RssFeedSpec = RssFeedSpec(
        id = id,
        outletName = name,
        outletCode = name.replace(Regex("[^A-Za-z0-9]"), "").take(6).uppercase().ifBlank { "RSS" },
        feedUrl = url,
        languageCode = languageCode,
        categoryHint = categoryHint,
        isCustom = true
    )
}

/**
 * Provides global international RSS wires plus native-language RSS wires matching
 * the active [AppLanguageOption] so users receive authentic native reporting
 * alongside global English cross-checks.
 */
object RssSourceCatalog {

    val coreEnglishFeeds: List<RssFeedSpec> = listOf(
        RssFeedSpec("un_en", "UN News Global Wire", "UN", "https://news.un.org/feed/subscribe/en/news/all/rss.xml", "en"),
        RssFeedSpec("bbc_world", "BBC News", "BBC", "https://feeds.bbci.co.uk/news/world/rss.xml", "en"),
        RssFeedSpec("aje_en", "Al Jazeera English", "AJE", "https://www.aljazeera.com/xml/rss/all.xml", "en"),
        RssFeedSpec("dw_en", "DW (Deutsche Welle)", "DW", "https://rss.dw.com/rdf/rss-en-world", "en"),
        RssFeedSpec("f24_en", "France 24", "F24", "https://www.france24.com/en/rss", "en"),
        RssFeedSpec("cnn_en", "CNN International", "CNN", "https://rss.cnn.com/rss/edition_world.rss", "en"),
        RssFeedSpec("sky_en", "Sky News", "SKY", "https://feeds.skynews.com/feeds/rss/world.xml", "en"),
        RssFeedSpec("npr_world", "NPR International Desk", "NPR", "https://feeds.npr.org/1004/rss.xml", "en"),
        RssFeedSpec("bbc_sport", "BBC Sport", "BBC", "https://feeds.bbci.co.uk/sport/rss.xml", "en", "SPORTS"),
        RssFeedSpec("bbc_tech", "BBC Technology", "BBC", "https://feeds.bbci.co.uk/news/technology/rss.xml", "en", "TECH & SCIENCE"),
        RssFeedSpec("npr_tech", "NPR Technology", "NPR", "https://feeds.npr.org/1019/rss.xml", "en", "TECH & SCIENCE"),
        RssFeedSpec("bbc_sci", "BBC Science & Environment", "BBC", "https://feeds.bbci.co.uk/news/science_and_environment/rss.xml", "en", "CLIMATE")
    )

    val nativeFeedsByLanguage: Map<AppLanguageOption, List<RssFeedSpec>> = mapOf(
        AppLanguageOption.ARABIC to listOf(
            RssFeedSpec("aja_ar", "Al Jazeera Arabic", "AJA", "https://www.aljazeera.net/aljazeerarss/a7c186be-1baa-4bd4-9d80-a84db769f779/73d0e1b4-532f-45ef-b135-bfdff8b8cab9", "ar"),
            RssFeedSpec("bbc_ar", "BBC Arabic", "BBC-AR", "https://feeds.bbci.co.uk/arabic/rss.xml", "ar"),
            RssFeedSpec("f24_ar", "France 24 Arabic", "F24-AR", "https://www.france24.com/ar/rss", "ar"),
            RssFeedSpec("dw_ar", "DW Arabic", "DW-AR", "https://rss.dw.com/xml/rss-ar-all", "ar")
        ),
        AppLanguageOption.FRENCH to listOf(
            RssFeedSpec("f24_fr", "France 24 Français", "F24-FR", "https://www.france24.com/fr/rss", "fr"),
            RssFeedSpec("rfi_fr", "RFI Monde", "RFI", "https://www.rfi.fr/fr/rss", "fr"),
            RssFeedSpec("bbc_fr", "BBC Afrique / Monde", "BBC-FR", "https://feeds.bbci.co.uk/afrique/rss.xml", "fr"),
            RssFeedSpec("dw_fr", "DW Français", "DW-FR", "https://rss.dw.com/xml/rss-fr-all", "fr")
        ),
        AppLanguageOption.SPANISH to listOf(
            RssFeedSpec("bbc_es", "BBC Mundo", "BBC-ES", "https://feeds.bbci.co.uk/mundo/rss.xml", "es"),
            RssFeedSpec("f24_es", "France 24 Español", "F24-ES", "https://www.france24.com/es/rss", "es"),
            RssFeedSpec("dw_es", "DW Español", "DW-ES", "https://rss.dw.com/xml/rss-sp-all", "es"),
            RssFeedSpec("elpais_es", "El País Internacional", "ELPAIS", "https://feeds.elpais.com/mrss-s/pages/ep/site/elpais.com/section/internacional/portada", "es")
        ),
        AppLanguageOption.RUSSIAN to listOf(
            RssFeedSpec("bbc_ru", "BBC Russian", "BBC-RU", "https://feeds.bbci.co.uk/russian/rss.xml", "ru"),
            RssFeedSpec("dw_ru", "DW на русском", "DW-RU", "https://rss.dw.com/xml/rss-ru-all", "ru"),
            RssFeedSpec("meduza_ru", "Meduza", "MEDUZA", "https://meduza.io/rss/all", "ru")
        ),
        AppLanguageOption.CHINESE_SIMPLIFIED to listOf(
            RssFeedSpec("bbc_zh", "BBC 中文", "BBC-ZH", "https://feeds.bbci.co.uk/zhongwen/simp/rss.xml", "zh"),
            RssFeedSpec("dw_zh", "德国之声 DW 中文", "DW-ZH", "https://rss.dw.com/xml/rss-chi-all", "zh"),
            RssFeedSpec("rfi_zh", "RFI 法广", "RFI-ZH", "https://www.rfi.fr/cn/rss", "zh")
        ),
        AppLanguageOption.CHINESE_TRADITIONAL to listOf(
            RssFeedSpec("bbc_zh_tw", "BBC 中文 (繁體)", "BBC-TW", "https://feeds.bbci.co.uk/zhongwen/trad/rss.xml", "zh-tw"),
            RssFeedSpec("cna_tw", "中央社 Focus Taiwan", "CNA-TW", "https://feeds.feedburner.com/rsscna/intworld", "zh-tw"),
            RssFeedSpec("dw_zh_tw", "德國之聲 DW", "DW-ZH", "https://rss.dw.com/xml/rss-chi-all", "zh")
        )
    )

    fun feedsFor(
        language: AppLanguageOption,
        customFeeds: List<CustomRssFeed> = emptyList(),
        mutedSources: Set<String> = emptySet()
    ): List<RssFeedSpec> {
        val normalizedMuted = mutedSources.map { it.trim().lowercase() }.toSet()
        val nativeFeeds = nativeFeedsByLanguage[language].orEmpty()
        val customSpecs = customFeeds.map { it.toFeedSpec() }

        // Native language feeds + custom user feeds take top priority alongside global English wires
        val combined = (customSpecs + nativeFeeds + coreEnglishFeeds)
            .distinctBy { it.feedUrl.trim().lowercase() }

        return combined.filterNot { spec ->
            normalizedMuted.contains(spec.outletCode.lowercase()) ||
                normalizedMuted.contains(spec.outletName.lowercase()) ||
                normalizedMuted.contains(spec.id.lowercase())
        }
    }

    val knownBroadcasterChips: List<Pair<String, String>> = listOf(
        "BBC" to "BBC News",
        "CNN" to "CNN International",
        "AJE" to "Al Jazeera",
        "DW" to "DW (Deutsche Welle)",
        "F24" to "France 24",
        "SKY" to "Sky News",
        "NPR" to "NPR",
        "UN" to "UN News",
        "REUTERS" to "Reuters",
        "BLOOM" to "Bloomberg",
        "NHK" to "NHK World"
    )
}
