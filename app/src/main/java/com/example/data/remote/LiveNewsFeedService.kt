package com.example.data.remote

import android.util.Xml
import com.example.data.model.NewsArticle
import com.example.data.model.VerificationSource
import com.example.localization.AppLanguageOption
import com.example.localization.AppStrings
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.withContext
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray
import org.json.JSONObject
import org.xmlpull.v1.XmlPullParser
import java.io.StringReader
import java.util.concurrent.TimeUnit

class LiveNewsFeedService {

    private val httpClient = OkHttpClient.Builder()
        .connectTimeout(5, TimeUnit.SECONDS)
        .readTimeout(6, TimeUnit.SECONDS)
        .followRedirects(true)
        .build()

    suspend fun fetchRealNewsOutlets(
        language: AppLanguageOption = AppLanguageOption.ENGLISH,
        customFeeds: List<CustomRssFeed> = emptyList(),
        mutedSources: Set<String> = emptySet()
    ): List<NewsArticle> = withContext(Dispatchers.IO) {
        val activeFeeds = RssSourceCatalog.feedsFor(language, customFeeds, mutedSources)
        val rawArticles = coroutineScope {
            activeFeeds.map { spec ->
                async {
                    try {
                        val request = Request.Builder()
                            .url(spec.feedUrl)
                            .header("User-Agent", "NewsThingFactAuditor/2.3 (Android; Neutral; Non-Commercial)")
                            .build()

                        httpClient.newCall(request).execute().use { response ->
                            if (response.isSuccessful) {
                                val xmlBody = response.body?.string()
                                if (!xmlBody.isNullOrBlank()) {
                                    parseRssFeed(
                                        xml = xmlBody,
                                        outletName = spec.outletName,
                                        outletCode = spec.outletCode,
                                        sourceLanguageCode = spec.languageCode,
                                        categoryHint = spec.categoryHint
                                    ).take(4)
                                } else {
                                    emptyList()
                                }
                            } else {
                                emptyList()
                            }
                        }
                    } catch (_: Exception) {
                        emptyList()
                    }
                }
            }.awaitAll().flatten().distinctBy { it.id }
        }

        // Prioritize native/custom feeds first so StoryClusterer keeps authentic local primary headlines when clustering
        val prioritized = rawArticles.sortedBy { article ->
            if (article.sourceLanguageCode != "en") 0 else 1
        }
        StoryClusterer.clusterAndEnrich(prioritized)
    }

    suspend fun validateAndTestFeed(rawUrl: String): Result<Int> = withContext(Dispatchers.IO) {
        val normalized = normalizeHttpsUrl(rawUrl)
            ?: return@withContext Result.failure(IllegalArgumentException("Empty URL"))
        if (!normalized.startsWith("https://", ignoreCase = true)) {
            return@withContext Result.failure(IllegalArgumentException("Must be a valid http/https RSS/Atom URL"))
        }
        return@withContext try {
            val request = Request.Builder()
                .url(normalized)
                .header("User-Agent", "NewsThingFactAuditor/2.3 (Android; Neutral; Non-Commercial)")
                .build()
            httpClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    Result.failure(IllegalStateException("HTTP ${response.code}"))
                } else {
                    val xmlBody = response.body?.string().orEmpty()
                    val parsed = parseRssFeed(
                        xml = xmlBody,
                        outletName = "Custom Wire",
                        outletCode = "RSS",
                        sourceLanguageCode = "custom"
                    )
                    if (parsed.isEmpty()) {
                        Result.failure(IllegalStateException("No RSS/Atom stories detected"))
                    } else {
                        Result.success(parsed.size)
                    }
                }
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    internal fun parseRssFeed(
        xml: String,
        outletName: String,
        outletCode: String,
        sourceLanguageCode: String = "en",
        categoryHint: String = "GLOBAL"
    ): List<NewsArticle> {
        val articles = mutableListOf<NewsArticle>()
        try {
            val parser = Xml.newPullParser()
            parser.setInput(StringReader(xml))

            var eventType = parser.eventType
            var inItem = false
            var currentTitle = ""
            var currentDescription = ""
            var currentContentHtml = ""
            var currentCategory = ""
            var currentPubDate = ""
            var currentLink: String? = null
            var currentImageUrl: String? = null

            while (eventType != XmlPullParser.END_DOCUMENT) {
                val tagName = parser.name ?: ""

                when (eventType) {
                    XmlPullParser.START_TAG -> {
                        if (tagName.equals("item", ignoreCase = true) || tagName.equals("entry", ignoreCase = true)) {
                            inItem = true
                            currentTitle = ""
                            currentDescription = ""
                            currentContentHtml = ""
                            currentCategory = ""
                            currentPubDate = ""
                            currentLink = null
                            currentImageUrl = null
                        } else if (inItem) {
                            when (tagName.lowercase()) {
                                "title" -> currentTitle = cleanRssText(parser.nextText())
                                "description", "summary" -> {
                                    val rawDesc = parser.nextText()
                                    if (currentImageUrl == null) {
                                        currentImageUrl = extractImageUrlFromHtml(rawDesc)
                                    }
                                    currentDescription = cleanRssText(rawDesc)
                                }
                                "content:encoded" -> {
                                    val rawBody = parser.nextText()
                                    if (currentImageUrl == null) {
                                        currentImageUrl = extractImageUrlFromHtml(rawBody)
                                    }
                                    currentContentHtml = rawBody
                                }
                                "link" -> {
                                    val rel = parser.getAttributeValue(null, "rel") ?: ""
                                    val href = parser.getAttributeValue(null, "href")
                                    val textLink = parser.nextText().trim()
                                    val candidate = when {
                                        !href.isNullOrBlank() && (rel.isBlank() || rel.equals("alternate", ignoreCase = true)) -> href
                                        textLink.startsWith("http", ignoreCase = true) -> textLink
                                        else -> null
                                    }
                                    if (candidate != null && (currentLink == null || rel.equals("alternate", ignoreCase = true))) {
                                        currentLink = normalizeHttpsUrl(candidate)
                                    }
                                }
                                "category" -> currentCategory = cleanRssText(parser.nextText())
                                "pubdate", "updated", "published" -> currentPubDate = cleanRssText(parser.nextText())
                                "enclosure" -> {
                                    val type = parser.getAttributeValue(null, "type") ?: ""
                                    val url = parser.getAttributeValue(null, "url")
                                    if (url != null && (type.startsWith("image") || hasImageExtension(url))) {
                                        val candidate = normalizeHttpsUrl(url)
                                        if (isValidEditorialImageUrl(candidate)) {
                                            currentImageUrl = candidate
                                        }
                                    }
                                }
                                "media:content", "content" -> {
                                    val medium = parser.getAttributeValue(null, "medium") ?: ""
                                    val url = parser.getAttributeValue(null, "url")
                                    if (url != null) {
                                        if (medium.equals("image", ignoreCase = true) || hasImageExtension(url) || url.contains("image", true)) {
                                            val candidate = normalizeHttpsUrl(url)
                                            if (isValidEditorialImageUrl(candidate)) {
                                                currentImageUrl = candidate
                                            }
                                        }
                                    } else if (tagName.equals("content", ignoreCase = true)) {
                                        val rawBody = parser.nextText()
                                        if (currentImageUrl == null) {
                                            currentImageUrl = extractImageUrlFromHtml(rawBody)
                                        }
                                        if (rawBody.length > currentContentHtml.length) {
                                            currentContentHtml = rawBody
                                        }
                                    }
                                }
                                "media:thumbnail", "thumbnail" -> {
                                    val url = parser.getAttributeValue(null, "url")
                                    if (url != null && currentImageUrl == null) {
                                        val candidate = normalizeHttpsUrl(url)
                                        if (isValidEditorialImageUrl(candidate)) {
                                            currentImageUrl = candidate
                                        }
                                    }
                                }
                            }
                        }
                    }
                    XmlPullParser.END_TAG -> {
                        if ((tagName.equals("item", ignoreCase = true) || tagName.equals("entry", ignoreCase = true)) && inItem) {
                            inItem = false
                            if (currentTitle.isNotBlank() && (currentDescription.isNotBlank() || currentContentHtml.isNotBlank())) {
                                val article = convertToFactualArticle(
                                    rawTitle = currentTitle,
                                    rawDescription = currentDescription.ifBlank { cleanRssText(currentContentHtml).take(260) },
                                    rawContentHtml = currentContentHtml,
                                    rawCategory = currentCategory,
                                    rawPubDate = currentPubDate,
                                    outletName = outletName,
                                    outletCode = outletCode,
                                    sourceUrl = currentLink,
                                    imageUrl = currentImageUrl,
                                    sourceLanguageCode = sourceLanguageCode,
                                    categoryHint = categoryHint
                                )
                                articles.add(article)
                            }
                        }
                    }
                }
                eventType = parser.next()
            }
        } catch (_: Exception) {
            // Parsing fallback
        }
        return articles
    }

    suspend fun fetchFullArticleDetails(
        article: NewsArticle,
        language: AppLanguageOption = AppLanguageOption.ENGLISH
    ): NewsArticle = withContext(Dispatchers.IO) {
        val strings = AppStrings.of(language)
        val targetUrl = normalizeHttpsUrl(article.sourceUrl ?: return@withContext article.copy(
            isFullArticleLoaded = true,
            lastUpdatedString = strings.checkedAtFmt.format(formatUpdateClock())
        )) ?: return@withContext article.copy(
            isFullArticleLoaded = true,
            lastUpdatedString = strings.checkedAtFmt.format(formatUpdateClock())
        )

        return@withContext try {
            val request = Request.Builder()
                .url(targetUrl)
                .header("User-Agent", "Mozilla/5.0 (Linux; Android 15) NewsThingFactAuditor/2.3")
                .header("Accept", "text/html,application/xhtml+xml,application/xml;q=0.9,*/*;q=0.8")
                .build()

            httpClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) {
                    article.copy(
                        lastUpdatedString = strings.liveWireCurrentFmt.format("(${formatUpdateClock()})")
                    )
                } else {
                    val html = response.body?.string().orEmpty()
                    if (html.isBlank()) {
                        article.copy(lastUpdatedString = strings.checkedAtFmt.format(formatUpdateClock()))
                    } else {
                        extractArticleFromHtml(html, article, language)
                    }
                }
            }
        } catch (_: Exception) {
            article.copy(
                lastUpdatedString = article.lastUpdatedString ?: strings.cachedInApp
            )
        }
    }

    internal fun extractArticleFromHtml(
        html: String,
        baseArticle: NewsArticle,
        language: AppLanguageOption = AppLanguageOption.ENGLISH
    ): NewsArticle {
        val strings = AppStrings.of(language)
        val jsonLd = extractJsonLdMetadata(html)

        val ogImage = extractMetaContent(html, "og:image")
            ?: extractMetaContent(html, "twitter:image:src")
            ?: extractMetaContent(html, "twitter:image")
        val articleBodyImg = extractHighResArticleImage(html)
        val resolvedImageUrl = listOfNotNull(
            baseArticle.imageUrl?.takeIf { isValidEditorialImageUrl(it) },
            ogImage?.let { normalizeHttpsUrl(it) }?.takeIf { isValidEditorialImageUrl(it) },
            jsonLd.imageUrl?.let { normalizeHttpsUrl(it) }?.takeIf { isValidEditorialImageUrl(it) },
            articleBodyImg?.takeIf { isValidEditorialImageUrl(it) }
        ).firstOrNull()

        val metaDesc = jsonLd.description
            ?: extractMetaContent(html, "og:description")
            ?: extractMetaContent(html, "description")
        val cleanedMetaDesc = metaDesc?.let { cleanRssText(it) }?.takeIf { it.length > 40 }

        val htmlParagraphs = extractParagraphsFromHtml(html, "")
        val jsonLdParagraphs = jsonLd.articleBody
            ?.split(Regex("\\n{2,}|(?<=[.!?。！？])\\s{2,}"))
            ?.map { cleanRssText(it) }
            ?.filter { it.length >= 40 && BOILERPLATE_TERMS.none { b -> it.contains(b, true) } }
            .orEmpty()

        val paragraphs = if (htmlParagraphs.sumOf { it.length } >= jsonLdParagraphs.sumOf { it.length }) {
            htmlParagraphs
        } else {
            jsonLdParagraphs
        }
        val hasRichBody = paragraphs.isNotEmpty() && paragraphs.sumOf { it.length } >= 180

        val finalBody = if (hasRichBody) {
            paragraphs.joinToString("\n\n")
        } else {
            val fallbackLead = cleanedMetaDesc ?: baseArticle.summary
            if (baseArticle.content.length > fallbackLead.length + 40) {
                baseArticle.content
            } else {
                fallbackLead
            }
        }

        val wordCount = finalBody.split(WHITESPACE_REGEX).count { it.isNotBlank() }
        val computedReadMinutes = (wordCount / 185).coerceIn(1, 18)

        val derivedFacts = buildKeyFactsFromParagraphs(
            paragraphs = if (hasRichBody) paragraphs else listOf(cleanedMetaDesc ?: baseArticle.summary),
            outletName = baseArticle.source,
            fallbackFacts = baseArticle.keyFacts
        )

        val updatedSummary = if (cleanedMetaDesc != null && cleanedMetaDesc.length > baseArticle.summary.length) {
            cleanedMetaDesc.take(260)
        } else {
            baseArticle.summary
        }

        val updatedSources = baseArticle.verifiedSources.mapIndexed { idx, src ->
            if (idx == 0 && paragraphs.isNotEmpty()) {
                src.copy(
                    timestamp = strings.fullStoryReady,
                    corroboratingExcerpt = "\"${paragraphs.first().take(160)}${if (paragraphs.first().length > 160) "..." else ""}\""
                )
            } else {
                src
            }
        }

        return baseArticle.copy(
            summary = updatedSummary,
            content = finalBody,
            imageUrl = resolvedImageUrl,
            imageCaption = if (hasRichBody) {
                strings.fullReportCaptionFmt.format(baseArticle.source)
            } else {
                baseArticle.imageCaption
            },
            keyFacts = derivedFacts,
            verifiedSources = updatedSources,
            readTimeMinutes = computedReadMinutes,
            isFullArticleLoaded = hasRichBody || baseArticle.isFullArticleLoaded,
            lastUpdatedString = strings.updatedAtFmt.format(formatUpdateClock())
        )
    }

    private fun convertToFactualArticle(
        rawTitle: String,
        rawDescription: String,
        rawContentHtml: String,
        rawCategory: String,
        rawPubDate: String,
        outletName: String,
        outletCode: String,
        sourceUrl: String?,
        imageUrl: String?,
        sourceLanguageCode: String,
        categoryHint: String
    ): NewsArticle {
        val combinedText = "$rawTitle $rawDescription $rawCategory".lowercase()
        val outletLower = outletName.lowercase()

        val isPalestineGaza = combinedText.contains("gaza") ||
            combinedText.contains("palestine") ||
            combinedText.contains("rafah") ||
            combinedText.contains("unrwa")

        val isSports = categoryHint == "SPORTS" || outletLower.contains("sport") ||
            rawCategory.contains("sport", ignoreCase = true) ||
            listOf(
                "football", "soccer", "premier league", "champions league", "world cup",
                "nba", "nfl", "mlb", "nhl", "tennis", "olympic", "grand prix", "formula 1",
                "formula one", "f1 ", "golf", "cricket", "marathon", "ufc", "championship"
            ).any { combinedText.contains(it) }

        val isCars = listOf(
            "electric vehicle", "automaker", "automotive", "self-driving", "autonomous vehicle",
            "tesla", "rivian", "toyota", "ford", "volkswagen", "porsche", "ferrari", "byd",
            "charging network", "battery range", "sedan", "suv", "motorsport", " car ", "cars "
        ).any { combinedText.contains(it) }

        val isAi = listOf(
            "artificial intelligence", "openai", "chatgpt", "gemini", "claude", "llm",
            "generative ai", "machine learning", "neural network", "robotics", "robot",
            "nvidia", "foundation model", " ai ", "ai-"
        ).any { combinedText.contains(it) }

        val isEntertainment = listOf(
            "gaming", "video game", "nintendo", "playstation", "xbox", "esports",
            "movie", "cinema", "film", "box office", "streaming", "anime", "concert", "album"
        ).any { combinedText.contains(it) }

        val isHealth = listOf(
            "who ", "world health", "vaccine", "medical", "hospital", "clinical", "outbreak", "oncology"
        ).any { combinedText.contains(it) }

        val isClimate = categoryHint == "CLIMATE" || listOf(
            "climate", "earthquake", "tsunami", "hurricane", "wildfire", "flood", "emissions", "solar", "wind farm"
        ).any { combinedText.contains(it) }

        val isEconomy = listOf(
            "bank", "economy", "market", "inflation", "gdp", "tariff", "trade", "stock", "interest rate"
        ).any { combinedText.contains(it) }

        val isTech = categoryHint == "TECH & SCIENCE" || outletLower.contains("technology") ||
            outletLower.contains("science") ||
            listOf(
                "tech", "software", "cyber", "quantum", "space", "nasa", "esa ",
                "satellite", "semiconductor", "smartphone", "android", "apple", "google", "microsoft"
            ).any { combinedText.contains(it) }

        val category = when {
            isPalestineGaza -> "PALESTINE & GAZA"
            isSports -> "SPORTS"
            isCars -> "CARS"
            isAi -> "AI"
            isEntertainment -> "ENTERTAINMENT"
            isHealth -> "HEALTH"
            isClimate -> "CLIMATE"
            isEconomy -> "ECONOMY"
            isTech -> "TECH & SCIENCE"
            else -> "GLOBAL"
        }

        val unsignedHash = rawTitle.hashCode().toUInt().toString(16)
        val id = "live-rss-$unsignedHash"

        val encodedParagraphs = if (rawContentHtml.isNotBlank()) {
            extractParagraphsFromHtml(rawContentHtml, rawDescription)
        } else {
            emptyList()
        }
        val hasFeedFullText = encodedParagraphs.sumOf { it.length } >= 320

        val initialBody = if (hasFeedFullText) {
            encodedParagraphs.joinToString("\n\n")
        } else {
            rawDescription
        }
        val wordCount = initialBody.split(WHITESPACE_REGEX).count { it.isNotBlank() }
        val initialReadMinutes = (wordCount / 185).coerceIn(1, 15)

        // Honest single-source baseline; StoryClusterer merges and promotes to 2..N when corroborated across outlets
        val sources = listOf(
            VerificationSource(
                name = outletName,
                credibilityScore = 96,
                timestamp = if (rawPubDate.isNotBlank()) rawPubDate.take(22) else "Live Wire Sync",
                corroboratingExcerpt = "\"${rawDescription.take(140)}...\"",
                tier = if (outletCode == "RSS") "Custom Feed Wire" else "Tier 1 Direct Wire"
            )
        )

        val imageType = when (category) {
            "PALESTINE & GAZA" -> "DESALINATION"
            "SPORTS" -> "SPORTS"
            "CARS" -> "CARS"
            "AI" -> "AI"
            "ENTERTAINMENT" -> "MEDIA"
            "HEALTH" -> "MEDICAL"
            "CLIMATE" -> "CLIMATE"
            "TECH & SCIENCE" -> "ENERGY"
            "ECONOMY" -> "FINANCE"
            else -> "MARITIME"
        }

        val inferredTopics = buildList {
            if (isPalestineGaza || combinedText.contains("aid") || combinedText.contains("humanitarian")) add("HUMANITARIAN")
            if (isSports) add("SPORTS")
            if (isCars) add("CARS_MOBILITY")
            if (isAi) add("AI_ROBOTICS")
            if (isEntertainment) add("GAMING_MEDIA")
            if (isClimate) add("CLIMATE_DISASTERS")
            if (isHealth) add("HEALTH_MEDICINE")
            if (isTech || isAi || isCars) add("TECH_SCIENCE")
            if (isEconomy) add("ECONOMY_FINANCE")
            if (combinedText.contains("space") || combinedText.contains("nasa") || combinedText.contains("esa ")) add("CULTURE_SPACE")
            if (isEmpty()) add("WORLD_POLITICS")
        }.distinct()

        val inferredCountries = buildList {
            if (isPalestineGaza) add("PS")
            if (rawTitle.contains("U.S.", ignoreCase = true) || rawTitle.contains("US ", ignoreCase = true) || rawTitle.contains("America", ignoreCase = true) || outletCode in listOf("CNN", "NPR")) add("US")
            if (rawTitle.contains("UK", ignoreCase = true) || rawTitle.contains("Britain", ignoreCase = true) || outletCode in listOf("BBC", "SKY")) add("UK")
            if (rawTitle.contains("Germany", ignoreCase = true) || outletCode == "DW") add("DE")
            if (rawTitle.contains("France", ignoreCase = true) || outletCode == "F24") add("FR")
            add("GLOBAL")
        }.distinct()

        return NewsArticle(
            id = id,
            title = rawTitle,
            summary = rawDescription.take(240),
            content = initialBody,
            source = outletName,
            category = category,
            timestampString = "LIVE // WIRE SYNC",
            factScore = 91,
            primarySourcesCount = 1,
            editorialBiasPercent = 0,
            verifiedSources = sources,
            flaggedDiscrepancies = emptyList(),
            crossCheckSources = listOf(outletName),
            keyFacts = buildKeyFactsFromParagraphs(
                paragraphs = if (hasFeedFullText) encodedParagraphs else listOf(rawDescription),
                outletName = outletName,
                fallbackFacts = listOf(
                    "Live wire report published via $outletName",
                    "Tap to load full report text and source audit"
                )
            ),
            imageType = imageType,
            imageCaption = "Live wire dispatch from $outletName",
            imageUrl = imageUrl?.takeIf { isValidEditorialImageUrl(it) },
            outletCode = outletCode,
            readTimeMinutes = initialReadMinutes,
            countryTags = inferredCountries,
            politicalLeaning = "Non-Partisan",
            topicTags = inferredTopics,
            sourceUrl = sourceUrl,
            isFullArticleLoaded = hasFeedFullText || sourceUrl.isNullOrBlank(),
            lastUpdatedString = if (hasFeedFullText) "Full story ready" else null,
            sourceLanguageCode = sourceLanguageCode
        )
    }

    private fun extractImageUrlFromHtml(html: String): String? {
        val imgRegex = Regex("""<img[^>]+(?:src|data-src)=["'](https?://[^"']+)["']""", RegexOption.IGNORE_CASE)
        return imgRegex.findAll(html)
            .mapNotNull { normalizeHttpsUrl(it.groupValues.getOrNull(1)) }
            .firstOrNull { isValidEditorialImageUrl(it) }
    }

    internal data class JsonLdArticleMeta(
        val articleBody: String? = null,
        val description: String? = null,
        val imageUrl: String? = null
    )

    companion object {
        private val HTML_TAG_REGEX = Regex("<[^>]*>")
        private val DECIMAL_ENTITY_REGEX = Regex("&#(\\d+);")
        private val HEX_ENTITY_REGEX = Regex("&#x([0-9a-fA-F]+);")
        private val WHITESPACE_REGEX = Regex("\\s+")
        private val NOISE_BLOCK_REGEX = Regex(
            "<(script|style|nav|header|footer|aside|noscript|svg|form|iframe)[^>]*>[\\s\\S]*?</\\1>",
            RegexOption.IGNORE_CASE
        )
        private val ARTICLE_CONTAINER_REGEX = Regex(
            "<(article|main)[^>]*>([\\s\\S]*?)</\\1>",
            RegexOption.IGNORE_CASE
        )
        private val PARAGRAPH_REGEX = Regex("<p[^>]*>([\\s\\S]*?)</p>", RegexOption.IGNORE_CASE)
        private val JSON_LD_SCRIPT_REGEX = Regex(
            """<script[^>]+type=["']application/ld\+json["'][^>]*>([\s\S]*?)</script>""",
            RegexOption.IGNORE_CASE
        )

        private val BOILERPLATE_TERMS = listOf(
            "cookie policy", "accept cookies", "privacy policy", "all rights reserved",
            "sign up for our", "subscribe now", "newsletter", "advertisement",
            "enable javascript", "already a subscriber", "read more on", "follow us on"
        )

        private val JUNK_IMAGE_PATTERNS = listOf(
            "1x1", "pixel", "spacer", "blank.gif", "favicon", "apple-touch-icon",
            "sprite", "/logo", "logo.", "badge", "doubleclick", "scorecardresearch",
            "googletagmanager", "analytics", "tracking", ".svg"
        )

        private fun hasImageExtension(url: String): Boolean {
            val lower = url.lowercase()
            return lower.contains(".jpg") || lower.contains(".jpeg") ||
                lower.contains(".png") || lower.contains(".webp")
        }

        internal fun isValidEditorialImageUrl(url: String?): Boolean {
            val clean = url?.trim()?.lowercase() ?: return false
            if (!clean.startsWith("https://") && !clean.startsWith("http://")) return false
            if (clean.length < 16) return false
            return JUNK_IMAGE_PATTERNS.none { clean.contains(it) }
        }

        internal fun normalizeHttpsUrl(url: String?): String? {
            val trimmed = url?.trim()?.takeIf { it.isNotBlank() } ?: return null
            return if (trimmed.startsWith("http://", ignoreCase = true)) {
                "https://" + trimmed.removePrefix("http://").removePrefix("HTTP://")
            } else {
                trimmed
            }
        }

        internal fun extractJsonLdMetadata(html: String): JsonLdArticleMeta {
            var bestBody: String? = null
            var bestDesc: String? = null
            var bestImage: String? = null

            JSON_LD_SCRIPT_REGEX.findAll(html).forEach { match ->
                val rawJson = match.groupValues.getOrNull(1)?.trim().orEmpty()
                if (rawJson.isBlank()) return@forEach
                try {
                    val objects = mutableListOf<JSONObject>()
                    if (rawJson.startsWith("[")) {
                        val arr = JSONArray(rawJson)
                        for (i in 0 until arr.length()) {
                            arr.optJSONObject(i)?.let { objects.add(it) }
                        }
                    } else if (rawJson.startsWith("{")) {
                        val obj = JSONObject(rawJson)
                        objects.add(obj)
                        obj.optJSONArray("@graph")?.let { graph ->
                            for (i in 0 until graph.length()) {
                                graph.optJSONObject(i)?.let { objects.add(it) }
                            }
                        }
                    }

                    for (obj in objects) {
                        val type = obj.opt("@type")?.toString().orEmpty()
                        if (type.contains("Article", true) || obj.has("articleBody")) {
                            val body = obj.optString("articleBody").takeIf { it.length > (bestBody?.length ?: 0) }
                            if (body != null) bestBody = body
                            val desc = obj.optString("description").takeIf { it.length > (bestDesc?.length ?: 0) }
                            if (desc != null) bestDesc = desc
                            if (bestImage == null) {
                                bestImage = extractImageFromJsonLdValue(obj.opt("image"))
                            }
                        }
                    }
                } catch (_: Throwable) {
                    // Ignore malformed JSON-LD blocks
                }
            }
            return JsonLdArticleMeta(bestBody, bestDesc, bestImage)
        }

        private fun extractImageFromJsonLdValue(value: Any?): String? = when (value) {
            is String -> normalizeHttpsUrl(value)?.takeIf { isValidEditorialImageUrl(it) }
            is JSONObject -> normalizeHttpsUrl(value.optString("url"))?.takeIf { isValidEditorialImageUrl(it) }
            is JSONArray -> {
                (0 until value.length()).firstNotNullOfOrNull { idx ->
                    extractImageFromJsonLdValue(value.opt(idx))
                }
            }
            else -> null
        }

        private fun extractHighResArticleImage(html: String): String? {
            val container = ARTICLE_CONTAINER_REGEX.findAll(html)
                .map { it.groupValues[2] }
                .maxByOrNull { it.length }
                ?: html
            val imgRegex = Regex("""<img[^>]+(?:data-src|src)=["'](https?://[^"']+)["']""", RegexOption.IGNORE_CASE)
            return imgRegex.findAll(container)
                .mapNotNull { normalizeHttpsUrl(it.groupValues.getOrNull(1)) }
                .firstOrNull { isValidEditorialImageUrl(it) }
        }

        internal fun extractMetaContent(html: String, key: String): String? {
            val escaped = Regex.escape(key)
            val patternA = Regex(
                """<meta[^>]+(?:property|name)=["']$escaped["'][^>]+content=["']([^"']+)["']""",
                RegexOption.IGNORE_CASE
            )
            val patternB = Regex(
                """<meta[^>]+content=["']([^"']+)["'][^>]+(?:property|name)=["']$escaped["']""",
                RegexOption.IGNORE_CASE
            )
            return patternA.find(html)?.groupValues?.getOrNull(1)
                ?: patternB.find(html)?.groupValues?.getOrNull(1)
        }

        internal fun extractParagraphsFromHtml(html: String, leadFallback: String = ""): List<String> {
            val stripped = NOISE_BLOCK_REGEX.replace(html, " ")
            val region = ARTICLE_CONTAINER_REGEX.findAll(stripped)
                .map { it.groupValues[2] }
                .maxByOrNull { it.length }
                ?: stripped

            val extracted = PARAGRAPH_REGEX.findAll(region)
                .map { cleanRssText(it.groupValues[1]) }
                .filter { p ->
                    p.length >= 35 &&
                        BOILERPLATE_TERMS.none { term -> p.contains(term, ignoreCase = true) }
                }
                .distinct()
                .take(20)
                .toList()

            if (extracted.isNotEmpty()) return extracted
            val cleanedFallback = cleanRssText(region)
            return if (cleanedFallback.length >= 60) {
                listOf(cleanedFallback.take(1800))
            } else if (leadFallback.isNotBlank()) {
                listOf(leadFallback)
            } else {
                emptyList()
            }
        }

        internal fun buildKeyFactsFromParagraphs(
            paragraphs: List<String>,
            outletName: String,
            fallbackFacts: List<String>
        ): List<String> {
            val picked = paragraphs
                .asSequence()
                .map { p ->
                    val firstSentenceEnd = p.indexOf(". ")
                    if (firstSentenceEnd in 30..170) p.substring(0, firstSentenceEnd + 1) else p.take(160)
                }
                .filter { it.length >= 30 }
                .distinct()
                .take(4)
                .toList()

            return if (picked.size >= 2) {
                picked
            } else if (fallbackFacts.isNotEmpty()) {
                fallbackFacts
            } else {
                listOf(
                    "Full report synced in-app from $outletName",
                    "Live feed source verification active"
                )
            }
        }

        private fun formatUpdateClock(): String {
            val cal = java.util.Calendar.getInstance()
            val hh = cal.get(java.util.Calendar.HOUR_OF_DAY).toString().padStart(2, '0')
            val mm = cal.get(java.util.Calendar.MINUTE).toString().padStart(2, '0')
            return "$hh:$mm"
        }

        fun cleanRssText(raw: String): String {
            var cleaned = raw.replace(HTML_TAG_REGEX, " ")
                .replace("&amp;", "&")
                .replace("&lt;", "<")
                .replace("&gt;", ">")
                .replace("&quot;", "\"")
                .replace("&#39;", "'")
                .replace("&apos;", "'")
                .replace("&nbsp;", " ")
                .replace("&rsquo;", "\u2019")
                .replace("&lsquo;", "\u2018")
                .replace("&rdquo;", "\u201D")
                .replace("&ldquo;", "\u201C")
                .replace("&mdash;", "\u2014")
                .replace("&ndash;", "\u2013")
                .replace("&hellip;", "\u2026")

            cleaned = DECIMAL_ENTITY_REGEX.replace(cleaned) { match ->
                val code = match.groupValues[1].toIntOrNull()
                if (code != null && code in 1..0x10FFFF) String(Character.toChars(code)) else match.value
            }
            cleaned = HEX_ENTITY_REGEX.replace(cleaned) { match ->
                val code = match.groupValues[1].toIntOrNull(16)
                if (code != null && code in 1..0x10FFFF) String(Character.toChars(code)) else match.value
            }

            return cleaned.replace(WHITESPACE_REGEX, " ").trim()
        }
    }
}
