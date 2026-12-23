package com.example.data.remote

import com.example.data.model.DiscrepancyClaim
import com.example.data.model.NewsArticle
import com.example.data.model.VerificationSource
import kotlin.math.min

/**
 * Clusters related live dispatches reported across distinct outlets so NewsThing
 * computes real multi-source corroboration counts, merges actual outlet citations,
 * and flags concrete cross-outlet numeric discrepancies when figures diverge.
 */
object StoryClusterer {

    private val STOP_WORDS = setOf(
        "the", "and", "for", "with", "that", "this", "from", "into", "over", "after",
        "about", "under", "amid", "says", "said", "will", "have", "has", "been", "were",
        "more", "than", "new", "world", "news", "report", "reports", "live", "update",
        "les", "des", "une", "dans", "pour", "avec", "sur", "par", "los", "las", "del",
        "con", "por", "para", "una", "что", "как", "для", "при", "или", "под"
    )

    private val WORD_REGEX = Regex("[\\p{L}\\p{N}]{3,}")
    private val CJK_SEQ_REGEX = Regex("[\\p{IsHan}]{2,}")
    private val NUMBER_TOKEN_REGEX = Regex("\\b\\d{2,}(?:[.,]\\d+)?%?")

    fun clusterAndEnrich(articles: List<NewsArticle>): List<NewsArticle> {
        if (articles.size <= 1) return articles

        val tokensByIdx = articles.map { extractSemanticTokens("${it.title} ${it.summary}") }
        val numbersByIdx = articles.map { extractNumbers("${it.title} ${it.summary}") }
        val clusters = mutableListOf<MutableList<Int>>()

        for (i in articles.indices) {
            var matchedCluster: MutableList<Int>? = null
            for (cluster in clusters) {
                val repIdx = cluster.first()
                // Only merge distinct outlets into multi-source corroboration clusters
                val sameOutlet = cluster.any { memberIdx ->
                    isSameOutlet(articles[memberIdx], articles[i])
                }
                if (sameOutlet) continue

                if (areRelated(tokensByIdx[repIdx], tokensByIdx[i])) {
                    matchedCluster = cluster
                    break
                }
            }
            if (matchedCluster != null) {
                matchedCluster.add(i)
            } else {
                clusters.add(mutableListOf(i))
            }
        }

        return clusters.map { memberIndices ->
            if (memberIndices.size == 1) {
                articles[memberIndices.first()]
            } else {
                mergeCluster(memberIndices.map { articles[it] }, memberIndices.map { numbersByIdx[it] })
            }
        }
    }

    internal fun extractSemanticTokens(text: String): Set<String> {
        val result = mutableSetOf<String>()
        WORD_REGEX.findAll(text.lowercase()).forEach { match ->
            val word = match.value
            if (!STOP_WORDS.contains(word) && !CJK_SEQ_REGEX.containsMatchIn(word)) {
                result.add(word)
            }
        }
        // Generate character bigrams for CJK headlines so Chinese wires cluster accurately
        CJK_SEQ_REGEX.findAll(text).forEach { match ->
            val seq = match.value
            for (k in 0 until seq.length - 1) {
                result.add(seq.substring(k, k + 2))
            }
        }
        return result
    }

    private fun extractNumbers(text: String): Set<String> =
        NUMBER_TOKEN_REGEX.findAll(text).map { it.value }.toSet()

    private fun isSameOutlet(a: NewsArticle, b: NewsArticle): Boolean {
        val codeA = a.outletCode?.trim()?.lowercase()
        val codeB = b.outletCode?.trim()?.lowercase()
        if (!codeA.isNullOrBlank() && codeA == codeB) return true
        return a.source.trim().equals(b.source.trim(), ignoreCase = true)
    }

    internal fun areRelated(tokensA: Set<String>, tokensB: Set<String>): Boolean {
        if (tokensA.isEmpty() || tokensB.isEmpty()) return false
        val intersectionCount = tokensA.count { tokensB.contains(it) }
        if (intersectionCount < 2) return false
        val minSize = min(tokensA.size, tokensB.size).coerceAtLeast(1)
        val overlapCoeff = intersectionCount.toFloat() / minSize.toFloat()
        val unionSize = (tokensA.size + tokensB.size - intersectionCount).coerceAtLeast(1)
        val jaccard = intersectionCount.toFloat() / unionSize.toFloat()
        return (intersectionCount >= 3 && overlapCoeff >= 0.36f) || jaccard >= 0.28f
    }

    private fun mergeCluster(
        members: List<NewsArticle>,
        memberNumbers: List<Set<String>>
    ): NewsArticle {
        // Prefer the richest article (image + longer content/summary) as primary card
        val primary = members.maxByOrNull { member ->
            (if (!member.imageUrl.isNullOrBlank()) 500 else 0) +
                member.content.length +
                member.summary.length
        } ?: members.first()

        val distinctOutlets = members.map { it.source }.distinct()
        val mergedSources = members.map { member ->
            VerificationSource(
                name = member.source,
                credibilityScore = if (member.source.contains("UN", true) || member.source.contains("BBC", true) || member.source.contains("Reuters", true)) 98 else 95,
                timestamp = member.timestampString,
                corroboratingExcerpt = "\"${member.title} — ${member.summary.take(120)}\"",
                tier = if (member.outletCode in listOf("UN", "BBC", "DW", "F24", "NPR", "AJE")) {
                    "Corroborated Wire"
                } else {
                    "Multi-Outlet Match"
                }
            )
        }

        // Detect concrete cross-outlet numeric discrepancies when figures conflict
        val discrepancies = mutableListOf<DiscrepancyClaim>()
        if (members.size >= 2) {
            val allNumericSets = memberNumbers.filter { it.isNotEmpty() }
            if (allNumericSets.size >= 2) {
                val firstSet = allNumericSets[0]
                val secondSet = allNumericSets[1]
                val onlyInA = firstSet - secondSet
                val onlyInB = secondSet - firstSet
                if (onlyInA.isNotEmpty() && onlyInB.isNotEmpty()) {
                    val outletA = members[memberNumbers.indexOf(firstSet)].source
                    val outletB = members[memberNumbers.indexOf(secondSet)].source
                    discrepancies.add(
                        DiscrepancyClaim(
                            claimText = "$outletA cites figures (${onlyInA.take(2).joinToString(", ")}) while $outletB cites (${onlyInB.take(2).joinToString(", ")}).",
                            isContested = true,
                            varianceDetails = "Automatic multi-outlet audit detected divergent numeric counts between $outletA and $outletB on the same event.",
                            establishedConsensus = "Core event confirmed across ${distinctOutlets.size} outlets; review primary sources for figure scope."
                        )
                    )
                }
            }
        }

        val enrichedFacts = (primary.keyFacts + members.drop(1).map { "${it.source}: ${it.title.take(110)}" })
            .distinct()
            .take(5)

        val computedScore = (89 + distinctOutlets.size * 3 - if (discrepancies.isNotEmpty()) 2 else 0).coerceIn(88, 99)

        return primary.copy(
            imageUrl = primary.imageUrl ?: members.firstNotNullOfOrNull { it.imageUrl },
            primarySourcesCount = distinctOutlets.size,
            factScore = computedScore,
            verifiedSources = mergedSources,
            crossCheckSources = distinctOutlets,
            flaggedDiscrepancies = discrepancies + primary.flaggedDiscrepancies,
            keyFacts = enrichedFacts,
            imageCaption = if (distinctOutlets.size > 1) {
                "Corroborated across ${distinctOutlets.size} outlets (${distinctOutlets.joinToString(", ")})"
            } else {
                primary.imageCaption
            }
        )
    }
}
