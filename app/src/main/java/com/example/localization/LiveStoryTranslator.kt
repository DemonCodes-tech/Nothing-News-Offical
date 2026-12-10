package com.example.localization

import android.icu.text.Transliterator
import android.os.Build
import com.example.data.model.NewsArticle
import com.google.mlkit.common.model.DownloadConditions
import com.google.mlkit.nl.translate.TranslateLanguage
import com.google.mlkit.nl.translate.Translation
import com.google.mlkit.nl.translate.TranslatorOptions
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.sync.Semaphore
import kotlinx.coroutines.sync.withPermit
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import okhttp3.OkHttpClient
import okhttp3.Request
import org.json.JSONArray
import java.net.URLEncoder
import java.util.concurrent.ConcurrentHashMap
import java.util.concurrent.TimeUnit
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

/**
 * Translates dynamically fetched live RSS stories and full-article bodies into the user's chosen
 * [AppLanguageOption]. Uses on-device Google ML Kit Translation as primary engine (with native ICU
 * Simplified-to-Traditional conversion when targeting Traditional Chinese), and seamlessly falls
 * back to an unauthenticated HTTPS translation endpoint when ML Kit models are unavailable on AOSP
 * emulators or haven't finished downloading yet.
 */
class LiveStoryTranslator(
    private val httpClient: OkHttpClient = OkHttpClient.Builder()
        .connectTimeout(3500, TimeUnit.MILLISECONDS)
        .readTimeout(4500, TimeUnit.MILLISECONDS)
        .build()
) {
    private val cache = ConcurrentHashMap<String, String>()
    private val concurrencyGate = Semaphore(permits = 5)

    suspend fun translateArticles(
        articles: List<NewsArticle>,
        targetLanguage: AppLanguageOption
    ): List<NewsArticle> {
        val resolved = resolveTarget(targetLanguage)
        if (resolved == AppLanguageOption.ENGLISH || articles.isEmpty()) return articles
        return withContext(Dispatchers.IO) {
            coroutineScope {
                articles.map { article ->
                    async {
                        concurrencyGate.withPermit {
                            translateArticleInternal(article, resolved)
                        }
                    }
                }.awaitAll()
            }
        }
    }

    suspend fun translateArticle(
        article: NewsArticle,
        targetLanguage: AppLanguageOption
    ): NewsArticle {
        val resolved = resolveTarget(targetLanguage)
        if (resolved == AppLanguageOption.ENGLISH) return article
        return withContext(Dispatchers.IO) {
            translateArticleInternal(article, resolved)
        }
    }

    suspend fun translateText(
        text: String,
        targetLanguage: AppLanguageOption
    ): String {
        val resolved = resolveTarget(targetLanguage)
        if (resolved == AppLanguageOption.ENGLISH || text.isBlank()) return text
        return translateTextInternal(text, resolved)
    }

    private fun resolveTarget(language: AppLanguageOption): AppLanguageOption {
        return if (language == AppLanguageOption.SYSTEM) AppLanguageManager.resolveFromLocale() else language
    }

    private suspend fun translateArticleInternal(
        article: NewsArticle,
        targetLanguage: AppLanguageOption
    ): NewsArticle = coroutineScope {
        val strings = AppStrings.of(targetLanguage)
        val titleJob = async { translateTextInternal(article.title, targetLanguage) }
        val summaryJob = async { translateTextInternal(article.summary, targetLanguage) }
        val contentJob = async { translateMultilineBody(article.content, targetLanguage) }
        val factsJob = async {
            article.keyFacts.map { fact ->
                async { translateTextInternal(fact, targetLanguage) }
            }.awaitAll()
        }
        val captionJob = async { translateTextInternal(article.imageCaption, targetLanguage) }
        val sourcesJob = async {
            article.verifiedSources.map { src ->
                async {
                    val localizedTs = when (src.timestamp) {
                        "Full Story In-App Ready" -> strings.fullStoryReady
                        else -> translateTextInternal(src.timestamp, targetLanguage)
                    }
                    src.copy(
                        timestamp = localizedTs,
                        corroboratingExcerpt = translateTextInternal(src.corroboratingExcerpt, targetLanguage),
                        tier = translateTextInternal(src.tier, targetLanguage)
                    )
                }
            }.awaitAll()
        }
        val discrepanciesJob = async {
            article.flaggedDiscrepancies.map { d ->
                async {
                    d.copy(
                        claimText = translateTextInternal(d.claimText, targetLanguage),
                        varianceDetails = translateTextInternal(d.varianceDetails, targetLanguage),
                        establishedConsensus = translateTextInternal(d.establishedConsensus, targetLanguage)
                    )
                }
            }.awaitAll()
        }

        val localizedTimestamp = when {
            article.timestampString.equals("LIVE // WIRE SYNC", ignoreCase = true) ->
                strings.liveFullNothingFmt.format("WIRE")
            else -> translateTextInternal(article.timestampString, targetLanguage)
        }
        val localizedLastUpdated = when (article.lastUpdatedString) {
            "Full story ready", "Full Story In-App Ready" -> strings.fullStoryReady
            "Updated via feed sync" -> strings.updatedViaSync
            "Updated just now" -> strings.updatedJustNow
            "Full story cached in-app" -> strings.cachedInApp
            null -> null
            else -> if (article.lastUpdatedString.startsWith("Updated ")) {
                strings.updatedAtFmt.format(article.lastUpdatedString.removePrefix("Updated "))
            } else if (article.lastUpdatedString.startsWith("Checked ")) {
                strings.checkedAtFmt.format(article.lastUpdatedString.removePrefix("Checked "))
            } else {
                translateTextInternal(article.lastUpdatedString, targetLanguage)
            }
        }

        article.copy(
            title = titleJob.await(),
            summary = summaryJob.await(),
            content = contentJob.await(),
            timestampString = localizedTimestamp,
            lastUpdatedString = localizedLastUpdated,
            keyFacts = factsJob.await(),
            imageCaption = captionJob.await(),
            verifiedSources = sourcesJob.await(),
            flaggedDiscrepancies = discrepanciesJob.await()
        )
    }

    private suspend fun translateMultilineBody(
        body: String,
        targetLanguage: AppLanguageOption
    ): String {
        if (body.isBlank()) return body
        val paragraphs = body.split("\n\n")
        val translated = coroutineScope {
            paragraphs.map { chunk ->
                async {
                    if (chunk.isBlank()) chunk else translateTextInternal(chunk, targetLanguage)
                }
            }.awaitAll()
        }
        return translated.joinToString("\n\n")
    }

    private suspend fun translateTextInternal(
        raw: String,
        targetLanguage: AppLanguageOption
    ): String {
        val trimmed = raw.trim()
        if (trimmed.isEmpty()) return raw
        val cacheKey = "${targetLanguage.storageKey}|$trimmed"
        cache[cacheKey]?.let { return it }

        val mlKitTarget = mlKitLanguageCode(targetLanguage)
        val translated = if (mlKitTarget != null) {
            tryMlKitTranslate(trimmed, mlKitTarget, convertTraditional = targetLanguage == AppLanguageOption.CHINESE_TRADITIONAL)
                ?: tryNetworkTranslate(trimmed, targetLanguage)
                ?: raw
        } else {
            raw
        }

        if (translated != raw && translated.isNotBlank()) {
            cache[cacheKey] = translated
        }
        return translated
    }

    private fun mlKitLanguageCode(language: AppLanguageOption): String? = when (language) {
        AppLanguageOption.ARABIC -> TranslateLanguage.ARABIC
        AppLanguageOption.CHINESE_SIMPLIFIED,
        AppLanguageOption.CHINESE_TRADITIONAL -> TranslateLanguage.CHINESE
        AppLanguageOption.FRENCH -> TranslateLanguage.FRENCH
        AppLanguageOption.RUSSIAN -> TranslateLanguage.RUSSIAN
        AppLanguageOption.SPANISH -> TranslateLanguage.SPANISH
        AppLanguageOption.ENGLISH, AppLanguageOption.SYSTEM -> null
    }

    private fun networkTargetCode(language: AppLanguageOption): String = when (language) {
        AppLanguageOption.ARABIC -> "ar"
        AppLanguageOption.CHINESE_SIMPLIFIED -> "zh-CN"
        AppLanguageOption.CHINESE_TRADITIONAL -> "zh-TW"
        AppLanguageOption.FRENCH -> "fr"
        AppLanguageOption.RUSSIAN -> "ru"
        AppLanguageOption.SPANISH -> "es"
        AppLanguageOption.ENGLISH, AppLanguageOption.SYSTEM -> "en"
    }

    private suspend fun tryMlKitTranslate(
        text: String,
        targetMlKitLang: String,
        convertTraditional: Boolean
    ): String? {
        return try {
            val options = TranslatorOptions.Builder()
                .setSourceLanguage(TranslateLanguage.ENGLISH)
                .setTargetLanguage(targetMlKitLang)
                .build()
            val translator = Translation.getClient(options)
            val result = withTimeoutOrNull(4200L) {
                awaitTask(translator.downloadModelIfNeeded(DownloadConditions.Builder().build()))
                awaitTask(translator.translate(text))
            }
            translator.close()
            if (result.isNullOrBlank()) {
                null
            } else if (convertTraditional) {
                toTraditionalChinese(result)
            } else {
                result
            }
        } catch (_: Throwable) {
            null
        }
    }

    private fun toTraditionalChinese(simplified: String): String? {
        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                Transliterator.getInstance("Simplified-Traditional").transliterate(simplified)
            } else {
                null
            }
        } catch (_: Throwable) {
            null
        }
    }

    internal fun tryNetworkTranslate(
        text: String,
        targetLanguage: AppLanguageOption
    ): String? {
        return try {
            val encoded = URLEncoder.encode(text.take(1800), "UTF-8")
            val tl = networkTargetCode(targetLanguage)
            val url = "https://translate.googleapis.com/translate_a/single?client=gtx&sl=auto&tl=$tl&dt=t&q=$encoded"
            val request = Request.Builder()
                .url(url)
                .header("User-Agent", "Mozilla/5.0 NewsThing/2.2")
                .build()
            httpClient.newCall(request).execute().use { response ->
                if (!response.isSuccessful) return null
                val body = response.body?.string() ?: return null
                parseGtxResponse(body)
            }
        } catch (_: Throwable) {
            null
        }
    }

    companion object {
        private val sharedInstance by lazy { LiveStoryTranslator() }

        suspend fun translate(
            article: NewsArticle,
            targetLanguage: AppLanguageOption
        ): NewsArticle = sharedInstance.translateArticle(article, targetLanguage)

        internal fun parseGtxResponse(json: String): String? {
            return try {
                val root = JSONArray(json)
                val sentences = root.optJSONArray(0) ?: return null
                val sb = StringBuilder()
                for (i in 0 until sentences.length()) {
                    val part = sentences.optJSONArray(i)?.optString(0).orEmpty()
                    sb.append(part)
                }
                sb.toString().takeIf { it.isNotBlank() }
            } catch (_: Throwable) {
                null
            }
        }
    }

    private suspend fun <T> awaitTask(task: com.google.android.gms.tasks.Task<T>): T =
        suspendCancellableCoroutine { cont ->
            task.addOnSuccessListener { result ->
                if (cont.isActive) cont.resume(result)
            }.addOnFailureListener { e ->
                if (cont.isActive) cont.resumeWithException(e)
            }
        }
}
