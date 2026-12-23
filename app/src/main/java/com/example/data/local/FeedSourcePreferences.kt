package com.example.data.local

import android.content.SharedPreferences
import com.example.data.remote.CustomRssFeed
import org.json.JSONArray
import org.json.JSONObject

object FeedSourcePreferences {
    private const val KEY_CUSTOM_RSS_FEEDS = "custom_rss_feeds_json"
    private const val KEY_MUTED_SOURCES = "muted_sources_set"
    private const val KEY_CLOUD_AI_ENABLED = "cloud_gemini_ai_enabled"
    private const val KEY_TTS_SPEECH_RATE = "tts_speech_rate"

    fun loadCustomFeeds(prefs: SharedPreferences?): List<CustomRssFeed> {
        val raw = prefs?.getString(KEY_CUSTOM_RSS_FEEDS, null) ?: return emptyList()
        return try {
            val arr = JSONArray(raw)
            buildList {
                for (i in 0 until arr.length()) {
                    val obj = arr.optJSONObject(i) ?: continue
                    val id = obj.optString("id")
                    val name = obj.optString("name")
                    val url = obj.optString("url")
                    if (id.isNotBlank() && name.isNotBlank() && url.isNotBlank()) {
                        add(
                            CustomRssFeed(
                                id = id,
                                name = name,
                                url = url,
                                categoryHint = obj.optString("categoryHint", "GLOBAL"),
                                languageCode = obj.optString("languageCode", "custom")
                            )
                        )
                    }
                }
            }
        } catch (_: Exception) {
            emptyList()
        }
    }

    fun saveCustomFeeds(prefs: SharedPreferences?, feeds: List<CustomRssFeed>) {
        if (prefs == null) return
        val arr = JSONArray()
        feeds.forEach { feed ->
            arr.put(
                JSONObject().apply {
                    put("id", feed.id)
                    put("name", feed.name)
                    put("url", feed.url)
                    put("categoryHint", feed.categoryHint)
                    put("languageCode", feed.languageCode)
                }
            )
        }
        prefs.edit().putString(KEY_CUSTOM_RSS_FEEDS, arr.toString()).apply()
    }

    fun loadMutedSources(prefs: SharedPreferences?): Set<String> =
        prefs?.getStringSet(KEY_MUTED_SOURCES, emptySet())?.toSet() ?: emptySet()

    fun saveMutedSources(prefs: SharedPreferences?, muted: Set<String>) {
        prefs?.edit()?.putStringSet(KEY_MUTED_SOURCES, muted.toSet())?.apply()
    }

    fun isCloudAiEnabled(prefs: SharedPreferences?): Boolean =
        prefs?.getBoolean(KEY_CLOUD_AI_ENABLED, false) ?: false

    fun setCloudAiEnabled(prefs: SharedPreferences?, enabled: Boolean) {
        prefs?.edit()?.putBoolean(KEY_CLOUD_AI_ENABLED, enabled)?.apply()
    }

    fun loadTtsSpeechRate(prefs: SharedPreferences?): Float =
        (prefs?.getFloat(KEY_TTS_SPEECH_RATE, 1.0f) ?: 1.0f).coerceIn(0.85f, 1.5f)

    fun saveTtsSpeechRate(prefs: SharedPreferences?, rate: Float) {
        prefs?.edit()?.putFloat(KEY_TTS_SPEECH_RATE, rate.coerceIn(0.85f, 1.5f))?.apply()
    }
}
