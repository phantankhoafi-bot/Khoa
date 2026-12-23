package com.example.util

import android.content.Context
import android.speech.tts.TextToSpeech
import java.util.Locale

class FinnishTtsManager(context: Context) {
    private var tts: TextToSpeech? = null
    private var ready = false

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val res = tts?.setLanguage(Locale("fi", "FI"))
                ready = res != TextToSpeech.LANG_MISSING_DATA && res != TextToSpeech.LANG_NOT_SUPPORTED
            }
        }
    }

    fun speak(text: String, slow: Boolean = false): Boolean {
        val engine = tts ?: return false
        if (!ready || text.isBlank()) return false
        engine.setSpeechRate(if (slow) 0.65f else 0.98f)
        engine.speak(text, TextToSpeech.QUEUE_FLUSH, null, "suomipro_${System.currentTimeMillis()}")
        return true
    }

    fun stop() {
        tts?.stop()
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        ready = false
    }
}
