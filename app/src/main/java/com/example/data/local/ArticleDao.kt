package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao {
    @Query("SELECT * FROM saved_articles ORDER BY savedAtTimestamp DESC")
    fun getAllSaved(): Flow<List<ArticleEntity>>

    @Query("SELECT * FROM saved_articles WHERE id = :id")
    suspend fun getSavedById(id: String): ArticleEntity?

    @Query("SELECT id FROM saved_articles")
    fun getAllSavedIds(): Flow<List<String>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(article: ArticleEntity)

    @Query("UPDATE saved_articles SET readingProgress = MAX(readingProgress, :progress) WHERE id = :id")
    suspend fun updateProgress(id: String, progress: Float)

    @Query(
        """
        UPDATE saved_articles
        SET title = :title,
            summary = :summary,
            content = :content,
            timestampString = :timestampString,
            keyFactsJoined = :keyFactsJoined,
            verifiedSourcesSerialized = :verifiedSourcesSerialized,
            imageCaption = :imageCaption,
            imageUrl = :imageUrl,
            readTimeMinutes = :readTimeMinutes,
            sourceUrl = :sourceUrl,
            isFullArticleLoaded = :isFullArticleLoaded,
            lastUpdatedString = :lastUpdatedString
        WHERE id = :id
        """
    )
    suspend fun updateArticleContent(
        id: String,
        title: String,
        summary: String,
        content: String,
        timestampString: String,
        keyFactsJoined: String,
        verifiedSourcesSerialized: String,
        imageCaption: String,
        imageUrl: String?,
        readTimeMinutes: Int,
        sourceUrl: String?,
        isFullArticleLoaded: Boolean,
        lastUpdatedString: String?
    )

    @Query("DELETE FROM saved_articles WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM saved_articles")
    suspend fun deleteAllSaved()

    @Query("UPDATE saved_articles SET folderName = :folderName WHERE id = :id")
    suspend fun updateFolder(id: String, folderName: String)

    @Query("SELECT * FROM article_highlights ORDER BY createdAt DESC")
    fun getAllHighlights(): Flow<List<ArticleHighlightEntity>>

    @Query("SELECT * FROM article_highlights WHERE articleId = :articleId ORDER BY createdAt DESC")
    fun getHighlightsForArticle(articleId: String): Flow<List<ArticleHighlightEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHighlight(highlight: ArticleHighlightEntity)

    @Query("DELETE FROM article_highlights WHERE id = :id")
    suspend fun deleteHighlightById(id: String)

    @Query("SELECT * FROM reading_activity ORDER BY dateKey DESC")
    fun getAllReadingActivity(): Flow<List<ReadingActivityEntity>>

    @Query("SELECT * FROM reading_activity WHERE dateKey = :dateKey")
    suspend fun getReadingActivityByDate(dateKey: String): ReadingActivityEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertReadingActivity(entry: ReadingActivityEntity)
}
