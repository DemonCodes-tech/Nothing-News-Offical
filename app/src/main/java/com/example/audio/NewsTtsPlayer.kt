package com.example.audio

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.MainActivity
import com.example.R
import com.example.data.model.NewsArticle
import com.example.data.notifications.NewsNotificationHelper
import com.example.localization.AppLanguageOption
import com.example.localization.AppStrings
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import java.util.UUID

data class TtsPlaybackState(
    val isActive: Boolean = false,
    val isPlaying: Boolean = false,
    val isPaused: Boolean = false,
    val isQueueMode: Boolean = false,
    val currentArticle: NewsArticle? = null,
    val customTitle: String? = null,
    val queueIndex: Int = 0,
    val queueSize: Int = 0,
    val currentChunkIndex: Int = 0,
    val totalChunks: Int = 0,
    val speechRate: Float = 1.0f,
    val isEngineReady: Boolean = false
)

class TtsPlaybackActionReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context?, intent: Intent?) {
        val player = NewsTtsPlayer.activeInstance ?: return
        when (intent?.action) {
            ACTION_TOGGLE_PLAY_PAUSE -> player.togglePlayPause()
            ACTION_NEXT -> player.next()
            ACTION_PREV -> player.previous()
            ACTION_STOP -> player.stop()
        }
    }

    companion object {
        const val ACTION_TOGGLE_PLAY_PAUSE = "com.example.tts.TOGGLE_PLAY_PAUSE"
        const val ACTION_NEXT = "com.example.tts.NEXT"
        const val ACTION_PREV = "com.example.tts.PREV"
        const val ACTION_STOP = "com.example.tts.STOP"
    }
}

class NewsTtsPlayer(
    private val context: Context?,
    private val coroutineScope: CoroutineScope,
    initialRate: Float = 1.0f,
    private val onArticleStartedOrHeard: (NewsArticle) -> Unit = {}
) {
    private val _state = MutableStateFlow(TtsPlaybackState(speechRate = initialRate.coerceIn(0.85f, 1.5f)))
    val state: StateFlow<TtsPlaybackState> = _state.asStateFlow()

    private var tts: TextToSpeech? = null
    private var activeLanguage: AppLanguageOption = AppLanguageOption.ENGLISH
    private var queue: List<NewsArticle> = emptyList()
    private var chunks: List<String> = emptyList()
    private var pendingSpeakOnReady: Boolean = false

    init {
        activeInstance = this
        initEngineIfPossible()
    }

    private fun initEngineIfPossible() {
        val ctx = context?.applicationContext ?: return
        if (tts != null) return
        try {
            tts = TextToSpeech(ctx) { status ->
                val ready = status == TextToSpeech.SUCCESS
                coroutineScope.launch(Dispatchers.Main) {
                    _state.value = _state.value.copy(isEngineReady = ready)
                    if (ready) {
                        applyLanguageAndRate()
                        if (pendingSpeakOnReady && _state.value.isPlaying) {
                            pendingSpeakOnReady = false
                            speakCurrentChunk()
                        }
                    }
                }
            }.apply {
                setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onDone(utteranceId: String?) {
                        coroutineScope.launch(Dispatchers.Main) {
                            handleChunkFinished()
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        coroutineScope.launch(Dispatchers.Main) {
                            handleChunkFinished()
                        }
                    }

                    override fun onError(utteranceId: String?, errorCode: Int) {
                        coroutineScope.launch(Dispatchers.Main) {
                            handleChunkFinished()
                        }
                    }
                })
            }
        } catch (_: Throwable) {
            // Safe fallback on headless Robolectric / unsupported devices
        }
    }

    fun setLanguage(language: AppLanguageOption) {
        activeLanguage = language
        applyLanguageAndRate()
    }

    fun setSpeechRate(rate: Float) {
        val clamped = rate.coerceIn(0.85f, 1.5f)
        _state.value = _state.value.copy(speechRate = clamped)
        try {
            tts?.setSpeechRate(clamped)
        } catch (_: Throwable) {
        }
        if (_state.value.isActive && _state.value.isPlaying) {
            speakCurrentChunk()
        }
    }

    fun playSingleArticle(
        article: NewsArticle,
        language: AppLanguageOption,
        startParagraphIndex: Int = 0
    ) {
        activeLanguage = language
        queue = listOf(article)
        val bodyChunks = buildChunksForArticle(article)
        chunks = bodyChunks
        val clampedIdx = startParagraphIndex.coerceIn(0, (bodyChunks.size - 1).coerceAtLeast(0))
        _state.value = _state.value.copy(
            isActive = true,
            isPlaying = true,
            isPaused = false,
            isQueueMode = false,
            currentArticle = article,
            customTitle = null,
            queueIndex = 0,
            queueSize = 1,
            currentChunkIndex = clampedIdx,
            totalChunks = bodyChunks.size
        )
        onArticleStartedOrHeard(article)
        speakCurrentChunk()
        postPlaybackNotification()
    }

    fun playQueue(
        articles: List<NewsArticle>,
        startIndex: Int = 0,
        language: AppLanguageOption
    ) {
        if (articles.isEmpty()) return
        activeLanguage = language
        queue = articles
        val idx = startIndex.coerceIn(0, articles.lastIndex)
        loadQueueItem(idx, autoSpeak = true)
    }

    fun speakBriefing(
        title: String,
        body: String,
        language: AppLanguageOption
    ) {
        activeLanguage = language
        queue = emptyList()
        val parsed = body.split(Regex("\\n+"))
            .map { it.trim() }
            .filter { it.isNotBlank() }
            .ifEmpty { listOf(title) }
        chunks = listOf(title) + parsed
        _state.value = _state.value.copy(
            isActive = true,
            isPlaying = true,
            isPaused = false,
            isQueueMode = false,
            currentArticle = null,
            customTitle = title,
            queueIndex = 0,
            queueSize = 1,
            currentChunkIndex = 0,
            totalChunks = chunks.size
        )
        speakCurrentChunk()
        postPlaybackNotification()
    }

    fun togglePlayPause() {
        val current = _state.value
        if (!current.isActive) return
        if (current.isPlaying) {
            try {
                tts?.stop()
            } catch (_: Throwable) {
            }
            _state.value = current.copy(isPlaying = false, isPaused = true)
        } else {
            _state.value = current.copy(isPlaying = true, isPaused = false)
            speakCurrentChunk()
        }
        postPlaybackNotification()
    }

    fun next() {
        val current = _state.value
        if (!current.isActive) return
        if (current.isQueueMode && queue.isNotEmpty()) {
            if (current.queueIndex + 1 < queue.size) {
                loadQueueItem(current.queueIndex + 1, autoSpeak = true)
            } else {
                stop()
            }
        } else {
            nextParagraph()
        }
    }

    fun previous() {
        val current = _state.value
        if (!current.isActive) return
        if (current.isQueueMode && queue.isNotEmpty()) {
            val targetIdx = (current.queueIndex - 1).coerceAtLeast(0)
            loadQueueItem(targetIdx, autoSpeak = true)
        } else {
            previousParagraph()
        }
    }

    fun nextParagraph() {
        val current = _state.value
        if (!current.isActive) return
        val nextChunk = current.currentChunkIndex + 1
        if (nextChunk < chunks.size) {
            _state.value = current.copy(
                currentChunkIndex = nextChunk,
                isPlaying = true,
                isPaused = false
            )
            speakCurrentChunk()
            postPlaybackNotification()
        } else if (current.isQueueMode && current.queueIndex + 1 < queue.size) {
            loadQueueItem(current.queueIndex + 1, autoSpeak = true)
        } else {
            stop()
        }
    }

    fun previousParagraph() {
        val current = _state.value
        if (!current.isActive) return
        val prevChunk = (current.currentChunkIndex - 1).coerceAtLeast(0)
        _state.value = current.copy(
            currentChunkIndex = prevChunk,
            isPlaying = true,
            isPaused = false
        )
        speakCurrentChunk()
        postPlaybackNotification()
    }

    fun stop() {
        pendingSpeakOnReady = false
        try {
            tts?.stop()
        } catch (_: Throwable) {
        }
        queue = emptyList()
        chunks = emptyList()
        _state.value = TtsPlaybackState(
            speechRate = _state.value.speechRate,
            isEngineReady = _state.value.isEngineReady
        )
        cancelPlaybackNotification()
    }

    fun shutdown() {
        stop()
        try {
            tts?.shutdown()
        } catch (_: Throwable) {
        }
        tts = null
        if (activeInstance === this) {
            activeInstance = null
        }
    }

    private fun loadQueueItem(index: Int, autoSpeak: Boolean) {
        val article = queue.getOrNull(index) ?: return
        chunks = buildChunksForQueueArticle(article)
        _state.value = _state.value.copy(
            isActive = true,
            isPlaying = autoSpeak,
            isPaused = !autoSpeak,
            isQueueMode = true,
            currentArticle = article,
            customTitle = null,
            queueIndex = index,
            queueSize = queue.size,
            currentChunkIndex = 0,
            totalChunks = chunks.size
        )
        onArticleStartedOrHeard(article)
        if (autoSpeak) {
            speakCurrentChunk()
        }
        postPlaybackNotification()
    }

    private fun handleChunkFinished() {
        val current = _state.value
        if (!current.isActive || !current.isPlaying) return
        val nextChunk = current.currentChunkIndex + 1
        if (nextChunk < chunks.size) {
            _state.value = current.copy(currentChunkIndex = nextChunk)
            speakCurrentChunk()
            postPlaybackNotification()
        } else if (current.isQueueMode && current.queueIndex + 1 < queue.size) {
            loadQueueItem(current.queueIndex + 1, autoSpeak = true)
        } else {
            stop()
        }
    }

    private fun applyLanguageAndRate() {
        try {
            tts?.language = activeLanguage.toJavaLocale()
            tts?.setSpeechRate(_state.value.speechRate)
        } catch (_: Throwable) {
        }
    }

    private fun speakCurrentChunk() {
        val engine = tts
        val idx = _state.value.currentChunkIndex
        val text = chunks.getOrNull(idx) ?: return
        if (engine == null || !_state.value.isEngineReady) {
            pendingSpeakOnReady = true
            return
        }
        try {
            applyLanguageAndRate()
            val params = Bundle()
            engine.speak(text, TextToSpeech.QUEUE_FLUSH, params, "nt-tts-${UUID.randomUUID()}")
        } catch (_: Throwable) {
        }
    }

    private fun buildChunksForArticle(article: NewsArticle): List<String> {
        val paragraphs = article.content
            .split("\n\n")
            .map { it.trim() }
            .filter { it.isNotBlank() }
        val lead = "${article.source}. ${article.title}."
        val result = mutableListOf(lead)
        if (article.summary.isNotBlank() && paragraphs.none { it.contains(article.summary.take(30)) }) {
            result.add(article.summary.trim())
        }
        result.addAll(paragraphs)
        return result
    }

    private fun buildChunksForQueueArticle(article: NewsArticle): List<String> {
        return buildList {
            add("${article.source}. ${article.title}.")
            if (article.summary.isNotBlank()) add(article.summary.trim())
            article.keyFacts.take(2).forEach { add(it) }
        }
    }

    private fun postPlaybackNotification() {
        val ctx = context ?: return
        if (!NewsNotificationHelper.hasNotificationPermission(ctx)) return
        val current = _state.value
        if (!current.isActive) return

        val strings = AppStrings.of(activeLanguage)
        ensurePlaybackChannel(ctx, strings.listenNotifChannelName)

        val title = current.currentArticle?.title ?: current.customTitle ?: strings.listenModeLabel
        val subText = if (current.isQueueMode) {
            strings.listenQueueFmt.format(current.queueIndex + 1, current.queueSize)
        } else {
            strings.listenParagraphFmt.format(current.currentChunkIndex + 1, current.totalChunks.coerceAtLeast(1))
        }

        val launchIntent = Intent(ctx, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
        }
        val contentPi = PendingIntent.getActivity(
            ctx, 4010, launchIntent, PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val prevPi = actionPendingIntent(ctx, 4011, TtsPlaybackActionReceiver.ACTION_PREV)
        val togglePi = actionPendingIntent(ctx, 4012, TtsPlaybackActionReceiver.ACTION_TOGGLE_PLAY_PAUSE)
        val nextPi = actionPendingIntent(ctx, 4013, TtsPlaybackActionReceiver.ACTION_NEXT)
        val stopPi = actionPendingIntent(ctx, 4014, TtsPlaybackActionReceiver.ACTION_STOP)

        val notification = NotificationCompat.Builder(ctx, CHANNEL_AUDIO_PLAYBACK)
            .setSmallIcon(R.drawable.ic_notification_wire)
            .setContentTitle(title)
            .setContentText("${current.currentArticle?.source ?: strings.listenModeLabel} • $subText")
            .setOngoing(current.isPlaying)
            .setOnlyAlertOnce(true)
            .setPriority(NotificationCompat.PRIORITY_LOW)
            .setContentIntent(contentPi)
            .addAction(0, strings.listenPrevious, prevPi)
            .addAction(0, if (current.isPlaying) strings.listenPause else strings.listenPlay, togglePi)
            .addAction(0, strings.listenNext, nextPi)
            .addAction(0, strings.listenStop, stopPi)
            .build()

        try {
            NotificationManagerCompat.from(ctx).notify(NOTIFICATION_ID_PLAYBACK, notification)
        } catch (_: SecurityException) {
        }
    }

    private fun actionPendingIntent(ctx: Context, code: Int, action: String): PendingIntent {
        val intent = Intent(ctx, TtsPlaybackActionReceiver::class.java).apply {
            this.action = action
        }
        return PendingIntent.getBroadcast(
            ctx,
            code,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    private fun ensurePlaybackChannel(ctx: Context, name: String) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = ctx.getSystemService(Context.NOTIFICATION_SERVICE) as? NotificationManager ?: return
            val channel = NotificationChannel(
                CHANNEL_AUDIO_PLAYBACK,
                name,
                NotificationManager.IMPORTANCE_LOW
            )
            manager.createNotificationChannel(channel)
        }
    }

    private fun cancelPlaybackNotification() {
        val ctx = context ?: return
        try {
            NotificationManagerCompat.from(ctx).cancel(NOTIFICATION_ID_PLAYBACK)
        } catch (_: Throwable) {
        }
    }

    companion object {
        const val CHANNEL_AUDIO_PLAYBACK = "newsthing_listen_playback"
        const val NOTIFICATION_ID_PLAYBACK = 4099

        @Volatile
        var activeInstance: NewsTtsPlayer? = null
            private set

        val SPEECH_RATES = listOf(0.85f, 1.0f, 1.25f, 1.5f)

        fun formatRateLabel(rate: Float): String = when {
            rate <= 0.9f -> "0.85x"
            rate <= 1.1f -> "1.0x"
            rate <= 1.35f -> "1.25x"
            else -> "1.5x"
        }
    }
}
