package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "article_highlights")
data class ArticleHighlightEntity(
    @PrimaryKey val id: String,
    val articleId: String,
    val articleTitle: String,
    val articleSource: String,
    val quoteText: String,
    val note: String = "",
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "reading_activity")
data class ReadingActivityEntity(
    @PrimaryKey val dateKey: String,
    val articlesReadCount: Int = 0,
    val minutesRead: Int = 0,
    val listenedCount: Int = 0
)
