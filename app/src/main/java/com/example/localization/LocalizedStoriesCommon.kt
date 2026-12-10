package com.example.localization

import com.example.data.model.NewsArticle

data class SourcePatch(
    val name: String,
    val timestamp: String,
    val excerpt: String,
    val tier: String
)

data class DiscrepancyPatch(
    val claimText: String,
    val varianceDetails: String,
    val establishedConsensus: String
)

data class StoryPatch(
    val title: String,
    val summary: String,
    val content: String,
    val source: String,
    val timestampString: String,
    val imageCaption: String,
    val keyFacts: List<String>,
    val crossCheckSources: List<String>,
    val sources: List<SourcePatch> = emptyList(),
    val discrepancies: List<DiscrepancyPatch> = emptyList()
)

object CuratedStoryLocalizer {
    fun localize(
        articles: List<NewsArticle>,
        language: AppLanguageOption
    ): List<NewsArticle> {
        val patches = when (language) {
            AppLanguageOption.ENGLISH, AppLanguageOption.SYSTEM -> return articles
            AppLanguageOption.ARABIC -> STORIES_AR
            AppLanguageOption.CHINESE_SIMPLIFIED -> STORIES_ZH_CN
            AppLanguageOption.CHINESE_TRADITIONAL -> STORIES_ZH_TW
            AppLanguageOption.FRENCH -> STORIES_FR
            AppLanguageOption.RUSSIAN -> STORIES_RU
            AppLanguageOption.SPANISH -> STORIES_ES
        }
        return articles.map { article ->
            val p = patches[article.id] ?: return@map article
            article.copy(
                title = p.title,
                summary = p.summary,
                content = p.content,
                source = p.source,
                timestampString = p.timestampString,
                imageCaption = p.imageCaption,
                keyFacts = p.keyFacts.ifEmpty { article.keyFacts },
                crossCheckSources = p.crossCheckSources.ifEmpty { article.crossCheckSources },
                verifiedSources = if (p.sources.size == article.verifiedSources.size) {
                    article.verifiedSources.mapIndexed { idx, s ->
                        val sp = p.sources[idx]
                        s.copy(
                            name = sp.name,
                            timestamp = sp.timestamp,
                            corroboratingExcerpt = sp.excerpt,
                            tier = sp.tier
                        )
                    }
                } else {
                    article.verifiedSources
                },
                flaggedDiscrepancies = if (p.discrepancies.size == article.flaggedDiscrepancies.size) {
                    article.flaggedDiscrepancies.mapIndexed { idx, d ->
                        val dp = p.discrepancies[idx]
                        d.copy(
                            claimText = dp.claimText,
                            varianceDetails = dp.varianceDetails,
                            establishedConsensus = dp.establishedConsensus
                        )
                    }
                } else {
                    article.flaggedDiscrepancies
                }
            )
        }
    }
}
