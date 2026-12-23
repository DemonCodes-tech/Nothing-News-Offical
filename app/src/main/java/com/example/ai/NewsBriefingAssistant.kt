package com.example.ai

import android.util.Log
import com.example.data.model.NewsArticle
import com.example.localization.AppLanguageOption
import com.example.localization.AppStrings
import com.google.firebase.Firebase
import com.google.firebase.ai.GenerativeModel
import com.google.firebase.ai.ai
import com.google.firebase.ai.type.QuotaExceededException
import com.google.firebase.ai.type.RequestTimeoutException
import com.google.firebase.ai.type.ServerException
import com.google.firebase.ai.type.ThinkingLevel
import com.google.firebase.ai.type.content
import com.google.firebase.ai.type.generationConfig
import com.google.firebase.ai.type.thinkingConfig
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.TimeoutCancellationException
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.withTimeout

private const val TAG = "NewsBriefingAI"
private const val PRIMARY_TIMEOUT_MS = 25_000L
private const val FALLBACK_TIMEOUT_MS = 35_000L

private val TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:429|503|504)\\b")
private val NON_TRANSIENT_HTTP_STATUS_REGEX = Regex("\\b(?:400|401|403)\\b")
private val TRANSIENT_SERVER_ERROR_PHRASES = listOf(
    "unavailable",
    "overloaded",
    "high demand",
    "resource exhausted",
    "resource_exhausted",
    "quota",
    "rate limit",
    "too many requests",
    "deadline exceeded"
)

sealed interface AssistantUiState {
    data object Idle : AssistantUiState
    data object Loading : AssistantUiState
    data class Streaming(val text: String, val isCloudAi: Boolean) : AssistantUiState
    data class Success(val text: String, val isCloudAi: Boolean) : AssistantUiState
    data class Error(val message: String, val isCloudAi: Boolean) : AssistantUiState
}

data class DailyBriefingResult(
    val title: String,
    val verifiedHighlights: List<String>,
    val contestedAlerts: List<String>,
    val keyNumbers: List<String>,
    val digestBody: String,
    val isCloudAi: Boolean
)

data class StoryQaMessage(
    val id: String,
    val isUser: Boolean,
    val text: String,
    val isCloudAi: Boolean = false
)

/**
 * Default 100% on-device deterministic assistant: zero network calls, zero telemetry.
 */
object OnDeviceNewsAssistant {

    private val SENTENCE_SPLIT_REGEX = Regex("(?<=[.!?。！？])\\s+")
    private val TOKEN_REGEX = Regex("[\\p{L}\\p{N}]{2,}")
    private val STAT_REGEX = Regex("\\b\\d[\\d.,/%\\-]*\\s*(?:%|liters?|L|MW|GW|TWh|km|m|s|ms|kV|patients?|children|people|billion|million|thousand)?\\b", RegexOption.IGNORE_CASE)

    fun buildLocalDailyBriefing(
        articles: List<NewsArticle>,
        language: AppLanguageOption
    ): DailyBriefingResult {
        val strings = AppStrings.of(language)
        if (articles.isEmpty()) {
            return DailyBriefingResult(
                title = strings.briefingTitle,
                verifiedHighlights = emptyList(),
                contestedAlerts = emptyList(),
                keyNumbers = emptyList(),
                digestBody = strings.noReportsHint,
                isCloudAi = false
            )
        }

        val ranked = articles
            .sortedWith(
                compareByDescending<NewsArticle> { it.primarySourcesCount }
                    .thenByDescending { it.factScore }
            )
            .take(6)

        val highlights = ranked.take(4).map { article ->
            val factSnippet = article.keyFacts.firstOrNull() ?: article.summary.take(120)
            "${article.source} (${article.factScore}% • ${article.primarySourcesCount}x): ${article.title} — $factSnippet"
        }

        val contested = articles
            .filter { it.flaggedDiscrepancies.any { d -> d.isContested } }
            .take(3)
            .map { article ->
                val disc = article.flaggedDiscrepancies.first { it.isContested }
                "${article.source}: ${disc.claimText} -> ${disc.establishedConsensus}"
            }

        val keyNumbers = ranked
            .flatMap { it.keyFacts + it.summary }
            .flatMap { line ->
                STAT_REGEX.findAll(line).map { m ->
                    "${m.value.trim()} — ${line.take(90).trim()}"
                }.toList()
            }
            .distinctBy { it.substringBefore(" — ").lowercase() }
            .take(4)

        val narrative = buildString {
            ranked.forEachIndexed { idx, article ->
                append("${idx + 1}. ${article.title}\n")
                append("${article.summary}\n")
                if (article.keyFacts.isNotEmpty()) {
                    append("• ${article.keyFacts.first()}\n")
                }
                if (idx < ranked.lastIndex) append("\n")
            }
        }.trim()

        return DailyBriefingResult(
            title = strings.briefingTitle,
            verifiedHighlights = highlights,
            contestedAlerts = contested,
            keyNumbers = keyNumbers,
            digestBody = narrative,
            isCloudAi = false
        )
    }

    fun summarizeArticle(article: NewsArticle, language: AppLanguageOption): String {
        val strings = AppStrings.of(language)
        val bullets = linkedSetOf<String>()

        article.keyFacts.take(4).forEach { fact ->
            val trimmed = fact.trim()
            if (trimmed.isNotBlank()) bullets.add(trimmed)
        }

        val bodySentences = article.content
            .replace("\n", " ")
            .split(SENTENCE_SPLIT_REGEX)
            .map { it.trim() }
            .filter { it.length >= 35 }

        for (sentence in bodySentences) {
            if (bullets.size >= 4) break
            if (bullets.none { it.contains(sentence.take(24), ignoreCase = true) }) {
                bullets.add(sentence.take(200))
            }
        }

        if (bullets.isEmpty() && article.summary.isNotBlank()) {
            bullets.add(article.summary.trim())
        }

        return buildString {
            append("${strings.summaryHeaderLocal} (${article.factScore}% • ${article.primarySourcesCount} ${strings.sourcesLabelShort})\n\n")
            bullets.forEach { b ->
                append("• $b\n")
            }
            if (article.flaggedDiscrepancies.any { it.isContested }) {
                val disc = article.flaggedDiscrepancies.first { it.isContested }
                append("\n! ${disc.establishedConsensus}")
            }
        }.trim()
    }

    fun answerQuestion(
        article: NewsArticle,
        question: String,
        language: AppLanguageOption
    ): String {
        val strings = AppStrings.of(language)
        val queryTokens = TOKEN_REGEX.findAll(question.lowercase()).map { it.value }.toSet()

        val candidates = buildList {
            add(article.summary)
            article.keyFacts.forEach { add(it) }
            article.content.split("\n\n").flatMap { para ->
                para.split(SENTENCE_SPLIT_REGEX)
            }.forEach { add(it) }
            article.verifiedSources.forEach { src ->
                add("${src.name}: ${src.corroboratingExcerpt}")
            }
            article.flaggedDiscrepancies.forEach { disc ->
                add("${disc.claimText} ${disc.varianceDetails} ${disc.establishedConsensus}")
            }
        }.map { it.trim() }.filter { it.length >= 16 }.distinct()

        if (candidates.isEmpty()) {
            return article.summary.ifBlank { article.title }
        }

        val scored = candidates.map { line ->
            val lineTokens = TOKEN_REGEX.findAll(line.lowercase()).map { it.value }.toSet()
            val overlap = if (queryTokens.isEmpty()) 0 else queryTokens.count { q ->
                lineTokens.any { t -> t == q || (q.length >= 4 && t.contains(q)) }
            }
            val boost = if (line.any { it.isDigit() } && question.any { it.isDigit() }) 2 else 0
            line to (overlap * 3 + boost)
        }.sortedByDescending { it.second }

        val topMatches = scored.filter { it.second > 0 }.take(3).map { it.first }
        val chosen = if (topMatches.isNotEmpty()) topMatches else candidates.take(2)

        return buildString {
            append("${strings.qaGroundedPrefix}\n")
            chosen.forEach { line ->
                append("• $line\n")
            }
            append("\n[${article.source} • ${article.factScore}% • ${article.verifiedSources.size.coerceAtLeast(article.primarySourcesCount)} ${strings.sourcesLabelShort}]")
        }.trim()
    }
}

/**
 * Optional Cloud Gemini AI assistant backed by Firebase AI Logic (`Firebase.ai`) and App Check.
 * Uses `gemini-4-hydrogen` (`ThinkingLevel.LOW`) with automatic failover to
 * `gemini-3.5-flash-lite` (`ThinkingLevel.MINIMAL`) on transient unavailability/timeouts.
 */
class GeminiNewsAssistant {

    private fun createModel(
        modelName: String,
        level: ThinkingLevel,
        systemInstructionText: String
    ): GenerativeModel = Firebase.ai.generativeModel(
        modelName = modelName,
        generationConfig = generationConfig {
            thinkingConfig = thinkingConfig {
                thinkingLevel = level
            }
        },
        systemInstruction = content {
            text(systemInstructionText)
        }
    )

    private fun languageInstruction(language: AppLanguageOption): String {
        val langName = when (language) {
            AppLanguageOption.ARABIC -> "Arabic"
            AppLanguageOption.CHINESE_SIMPLIFIED -> "Simplified Chinese"
            AppLanguageOption.CHINESE_TRADITIONAL -> "Traditional Chinese"
            AppLanguageOption.FRENCH -> "French"
            AppLanguageOption.RUSSIAN -> "Russian"
            AppLanguageOption.SPANISH -> "Spanish"
            AppLanguageOption.ENGLISH, AppLanguageOption.SYSTEM -> "English"
        }
        return "You are NewsThing's neutral, zero-spin factual journalism analyst. " +
            "Respond strictly in $langName. Rely only on the supplied dispatches and verification logs; " +
            "highlight consensus numbers, source attribution, and any contested discrepancies plainly without opinion."
    }

    private fun isTransientAiFailure(e: Exception): Boolean {
        if (e is RequestTimeoutException || e is QuotaExceededException) {
            return true
        }
        if (e is ServerException) {
            val message = e.message.orEmpty().lowercase()
            if ("app check" in message || NON_TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message)) {
                return false
            }
            return TRANSIENT_HTTP_STATUS_REGEX.containsMatchIn(message) ||
                TRANSIENT_SERVER_ERROR_PHRASES.any { phrase -> phrase in message }
        }
        return false
    }

    private suspend fun <T> runWithFallback(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        block: suspend (GenerativeModel) -> T
    ): T {
        try {
            return withTimeout(PRIMARY_TIMEOUT_MS) { block(primary) }
        } catch (e: TimeoutCancellationException) {
            currentCoroutineContext().ensureActive()
            Log.w(TAG, "Primary gemini-4-hydrogen timed out after ${PRIMARY_TIMEOUT_MS}ms; failing over", e)
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            if (!isTransientAiFailure(e)) {
                throw e
            }
            Log.w(TAG, "Primary model transient failure; failing over to gemini-3.5-flash-lite", e)
        }
        return withTimeout(FALLBACK_TIMEOUT_MS) { block(fallback) }
    }

    fun streamDailyBriefing(
        articles: List<NewsArticle>,
        language: AppLanguageOption
    ): Flow<AssistantUiState> = flow {
        emit(AssistantUiState.Loading)
        val systemText = languageInstruction(language)
        val primary by lazy { createModel("gemini-4-hydrogen", ThinkingLevel.LOW, systemText) }
        val fallback by lazy { createModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, systemText) }

        val contextBlock = articles.take(8).joinToString("\n---\n") { a ->
            "Title: ${a.title}\nOutlet: ${a.source} (Fact Score: ${a.factScore}%, Sources: ${a.primarySourcesCount})\n" +
                "Summary: ${a.summary}\nKey Facts: ${a.keyFacts.joinToString("; ")}\n" +
                if (a.flaggedDiscrepancies.isNotEmpty()) {
                    "Discrepancies: ${a.flaggedDiscrepancies.joinToString("; ") { "${it.claimText} -> ${it.establishedConsensus}" }}"
                } else ""
        }

        val prompt = """
            Create a crisp Daily Briefing from these verified dispatches:
            1. Top Verified Headlines (concise bullets)
            2. Key Numbers & Operational Facts
            3. Contested Claims / Discrepancies Radar (if any)

            Dispatches:
            $contextBlock
        """.trimIndent()

        streamPrompt(primary, fallback, prompt, emit = { emit(it) })
    }

    fun streamArticleSummary(
        article: NewsArticle,
        language: AppLanguageOption
    ): Flow<AssistantUiState> = flow {
        emit(AssistantUiState.Loading)
        val systemText = languageInstruction(language)
        val primary by lazy { createModel("gemini-4-hydrogen", ThinkingLevel.LOW, systemText) }
        val fallback by lazy { createModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, systemText) }

        val prompt = """
            Summarize this article into 4 concise, factual bullet points plus one closing source/discrepancy check line:
            Headline: ${article.title}
            Source: ${article.source} (${article.factScore}% factuality across ${article.primarySourcesCount} sources)
            Summary: ${article.summary}
            Content: ${article.content.take(4500)}
            Discrepancies: ${article.flaggedDiscrepancies.joinToString("; ") { "${it.claimText} / ${it.establishedConsensus}" }}
        """.trimIndent()

        streamPrompt(primary, fallback, prompt, emit = { emit(it) })
    }

    fun streamStoryQuestion(
        article: NewsArticle,
        question: String,
        language: AppLanguageOption
    ): Flow<AssistantUiState> = flow {
        emit(AssistantUiState.Loading)
        val systemText = languageInstruction(language)
        val primary by lazy { createModel("gemini-4-hydrogen", ThinkingLevel.LOW, systemText) }
        val fallback by lazy { createModel("gemini-3.5-flash-lite", ThinkingLevel.MINIMAL, systemText) }

        val prompt = """
            Answer the user's question strictly using the provided verified news report and source audit records.
            If a detail is not confirmed in the text, state clearly what is verified vs unconfirmed.

            Headline: ${article.title}
            Outlet: ${article.source} (${article.factScore}% factuality, ${article.primarySourcesCount} sources)
            Body:
            ${article.content.take(4500)}

            Key Facts:
            ${article.keyFacts.joinToString("\n") { "- $it" }}

            Verified Sources:
            ${article.verifiedSources.joinToString("\n") { "- ${it.name} (${it.tier}): ${it.corroboratingExcerpt}" }}

            Discrepancies:
            ${article.flaggedDiscrepancies.joinToString("\n") { "- ${it.claimText} -> Consensus: ${it.establishedConsensus}" }}

            User Question: $question
        """.trimIndent()

        streamPrompt(primary, fallback, prompt, emit = { emit(it) })
    }

    private suspend inline fun streamPrompt(
        primary: GenerativeModel,
        fallback: GenerativeModel,
        prompt: String,
        crossinline emit: suspend (AssistantUiState) -> Unit
    ) {
        try {
            val fullText = runWithFallback(primary, fallback) { model ->
                emit(AssistantUiState.Loading)
                val acc = StringBuilder()
                model.generateContentStream(prompt).collect { chunk ->
                    val delta = chunk.text
                    if (!delta.isNullOrEmpty()) {
                        acc.append(delta)
                        emit(AssistantUiState.Streaming(acc.toString(), isCloudAi = true))
                    }
                }
                acc.toString()
            }
            if (fullText.isNotBlank()) {
                emit(AssistantUiState.Success(fullText, isCloudAi = true))
            } else {
                emit(AssistantUiState.Error("Gemini returned an empty response.", isCloudAi = true))
            }
        } catch (e: TimeoutCancellationException) {
            Log.e(TAG, "Gemini generation timed out", e)
            emit(AssistantUiState.Error("Cloud AI timed out. Try again or switch to On-Device mode.", isCloudAi = true))
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Log.e(TAG, "Gemini AI call failed", e)
            emit(AssistantUiState.Error(e.localizedMessage ?: "Cloud AI request failed.", isCloudAi = true))
        }
    }
}
