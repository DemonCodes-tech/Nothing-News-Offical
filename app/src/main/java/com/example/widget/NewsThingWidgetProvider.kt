package com.example.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.widget.RemoteViews
import com.example.MainActivity
import com.example.R
import com.example.data.model.NewsArticle
import com.example.data.repository.NewsRepository
import com.example.localization.AppLanguageManager
import com.example.localization.AppStrings
import com.example.localization.CuratedStoryLocalizer
import com.example.ui.theme.DesignStyle

class NewsThingWidgetProvider : AppWidgetProvider() {

    override fun onUpdate(
        context: Context,
        appWidgetManager: AppWidgetManager,
        appWidgetIds: IntArray
    ) {
        appWidgetIds.forEach { appWidgetId ->
            val views = buildRemoteViews(context)
            appWidgetManager.updateAppWidget(appWidgetId, views)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)
        if (intent.action == ACTION_REFRESH_WIDGET) {
            updateAllWidgets(context)
        }
    }

    companion object {
        const val PREFS_NAME = "nothing_news_prefs"
        const val KEY_WIDGET_HEADLINE = "widget_top_headline"
        const val KEY_WIDGET_SOURCE = "widget_top_source"
        const val KEY_WIDGET_FACT_SCORE = "widget_top_fact_score"
        const val KEY_WIDGET_SOURCES_COUNT = "widget_top_sources_count"
        const val ACTION_REFRESH_WIDGET = "com.example.widget.REFRESH_WIDGET"
        const val EXTRA_OPEN_BRIEFING = "extra_widget_open_briefing"
        const val EXTRA_START_LISTEN = "extra_widget_start_listen"

        fun saveTopStorySnapshot(context: Context?, article: NewsArticle?) {
            if (context == null || article == null) return
            context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE).edit()
                .putString(KEY_WIDGET_HEADLINE, article.title)
                .putString(KEY_WIDGET_SOURCE, article.source)
                .putInt(KEY_WIDGET_FACT_SCORE, article.factScore)
                .putInt(KEY_WIDGET_SOURCES_COUNT, article.primarySourcesCount)
                .apply()
            updateAllWidgets(context)
        }

        fun updateAllWidgets(context: Context?) {
            val ctx = context ?: return
            try {
                val manager = AppWidgetManager.getInstance(ctx)
                val component = ComponentName(ctx, NewsThingWidgetProvider::class.java)
                val ids = manager.getAppWidgetIds(component)
                if (ids.isNotEmpty()) {
                    val views = buildRemoteViews(ctx)
                    ids.forEach { id -> manager.updateAppWidget(id, views) }
                }
            } catch (_: Throwable) {
            }
        }

        internal fun buildRemoteViews(context: Context): RemoteViews {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val designStyle = try {
                DesignStyle.valueOf(prefs.getString("design_style", DesignStyle.NOTHING_OS.name) ?: DesignStyle.NOTHING_OS.name)
            } catch (_: Exception) {
                DesignStyle.NOTHING_OS
            }
            val isDarkMode = prefs.getBoolean("dark_mode", true)
            val isNothing = designStyle == DesignStyle.NOTHING_OS

            val lang = AppLanguageManager.getEffectiveLanguage(context)
            val strings = AppStrings.of(lang)
            val fallbackHeadline = CuratedStoryLocalizer.localize(NewsRepository.getBaselineArticles().take(1), lang).firstOrNull()

            val headline = prefs.getString(KEY_WIDGET_HEADLINE, null)?.takeIf { it.isNotBlank() }
                ?: fallbackHeadline?.title
                ?: strings.widgetNoSavedHint
            val source = prefs.getString(KEY_WIDGET_SOURCE, null)?.takeIf { it.isNotBlank() }
                ?: fallbackHeadline?.source
                ?: "NewsThing"
            val score = prefs.getInt(KEY_WIDGET_FACT_SCORE, fallbackHeadline?.factScore ?: 98)
            val sourcesCount = prefs.getInt(KEY_WIDGET_SOURCES_COUNT, fallbackHeadline?.primarySourcesCount ?: 3)

            val bgRes = when {
                isNothing && isDarkMode -> R.drawable.widget_bg_nothing_dark
                isNothing && !isDarkMode -> R.drawable.widget_bg_nothing_light
                !isNothing && isDarkMode -> R.drawable.widget_bg_material_dark
                else -> R.drawable.widget_bg_material_light
            }
            val accentChipRes = if (isNothing) R.drawable.widget_chip_nothing else R.drawable.widget_chip_material
            val headlineColor = if (isDarkMode) Color.WHITE else Color.parseColor("#141418")
            val metaColor = if (isDarkMode) Color.parseColor("#B5B5C2") else Color.parseColor("#4E4E5A")
            val badgeColor = if (isNothing) {
                Color.parseColor("#D71921")
            } else if (isDarkMode) {
                Color.parseColor("#D0BCFF")
            } else {
                Color.parseColor("#6750A4")
            }

            val views = RemoteViews(context.packageName, R.layout.widget_newsthing)
            views.setInt(R.id.widget_root, "setBackgroundResource", bgRes)
            views.setTextViewText(R.id.widget_badge, strings.widgetTopStoryTag)
            views.setTextColor(R.id.widget_badge, badgeColor)
            views.setTextViewText(R.id.widget_meta, "$source • $score% • ${sourcesCount}x")
            views.setTextColor(R.id.widget_meta, metaColor)
            views.setTextViewText(R.id.widget_headline, headline)
            views.setTextColor(R.id.widget_headline, headlineColor)

            views.setTextViewText(R.id.widget_btn_briefing, strings.widgetBriefingShortcut)
            views.setInt(R.id.widget_btn_briefing, "setBackgroundResource", accentChipRes)
            views.setTextViewText(R.id.widget_btn_listen, strings.widgetListenShortcut)
            views.setInt(R.id.widget_btn_listen, "setBackgroundResource", accentChipRes)

            val launchAppIntent = PendingIntent.getActivity(
                context,
                5001,
                Intent(context, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                },
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_headline, launchAppIntent)

            val briefingIntent = PendingIntent.getActivity(
                context,
                5002,
                Intent(context, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    putExtra(EXTRA_OPEN_BRIEFING, true)
                },
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_btn_briefing, briefingIntent)

            val listenIntent = PendingIntent.getActivity(
                context,
                5003,
                Intent(context, MainActivity::class.java).apply {
                    flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
                    putExtra(EXTRA_START_LISTEN, true)
                },
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_btn_listen, listenIntent)

            return views
        }
    }
}
