package com.example.util

import android.content.Context
import android.os.Handler
import android.os.Looper
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import java.util.Locale

class FinnishTtsManager(context: Context) {
    private var tts: TextToSpeech? = null
    private var ready = false
    private val mainHandler = Handler(Looper.getMainLooper())
    private var sequenceOnStart: ((Int) -> Unit)? = null
    private var sequenceOnDone: (() -> Unit)? = null
    private var sequenceLastIndex: Int = -1
    private var sequenceSessionId: Long = 0L

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val res = tts?.setLanguage(Locale("fi", "FI"))
                ready = res != TextToSpeech.LANG_MISSING_DATA && res != TextToSpeech.LANG_NOT_SUPPORTED
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        val parsed = parseSequenceId(utteranceId) ?: return
                        if (parsed.first != sequenceSessionId) return
                        mainHandler.post { sequenceOnStart?.invoke(parsed.second) }
                    }

                    override fun onDone(utteranceId: String?) {
                        val parsed = parseSequenceId(utteranceId) ?: return
                        if (parsed.first != sequenceSessionId) return
                        if (parsed.second >= sequenceLastIndex) {
                            mainHandler.post {
                                clearSequenceCallbacks()
                                sequenceOnDone?.invoke()
                            }
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        val parsed = parseSequenceId(utteranceId) ?: return
                        if (parsed.first != sequenceSessionId) return
                        mainHandler.post {
                            val done = sequenceOnDone
                            clearSequenceCallbacks()
                            done?.invoke()
                        }
                    }
                })
            }
        }
    }

    private fun parseSequenceId(utteranceId: String?): Pair<Long, Int>? {
        if (utteranceId.isNullOrBlank() || !utteranceId.startsWith("seq_")) return null
        val parts = utteranceId.split("_")
        if (parts.size != 3) return null
        val sid = parts[1].toLongOrNull() ?: return null
        val idx = parts[2].toIntOrNull() ?: return null
        return sid to idx
    }

    private fun clearSequenceCallbacks() {
        sequenceOnStart = null
        sequenceLastIndex = -1
    }

    fun isReady(): Boolean = ready

    fun speak(text: String, slow: Boolean = false): Boolean {
        val engine = tts ?: return false
        if (!ready || text.isBlank()) return false
        sequenceSessionId++
        clearSequenceCallbacks()
        sequenceOnDone = null
        engine.setSpeechRate(if (slow) 0.65f else 0.98f)
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "suomipro_${System.currentTimeMillis()}")
        return true
    }

    fun speakSequence(
        lines: List<String>,
        slow: Boolean = false,
        onLineStart: (Int) -> Unit = {},
        onFinished: () -> Unit = {}
    ): Boolean {
        val engine = tts ?: return false
        if (!ready || lines.isEmpty()) return false
        val sessionId = ++sequenceSessionId
        sequenceOnStart = onLineStart
        sequenceOnDone = onFinished
        sequenceLastIndex = lines.lastIndex
        engine.setSpeechRate(if (slow) 0.68f else 0.96f)
        lines.forEachIndexed { idx, line ->
            val mode = if (idx == 0) TextToSpeech.QUEUE_FLUSH else TextToSpeech.QUEUE_ADD
            engine.speak(line.ifBlank { " " }, mode, null, "seq_${sessionId}_$idx")
            if (idx < lines.lastIndex) {
                engine.playSilentUtterance(420L, TextToSpeech.QUEUE_ADD, "pause_${sessionId}_$idx")
            }
        }
        return true
    }

    fun stop() {
        sequenceSessionId++
        clearSequenceCallbacks()
        sequenceOnDone = null
        tts?.stop()
    }

    fun shutdown() {
        stop()
        tts?.shutdown()
        tts = null
        ready = false
    }
}
