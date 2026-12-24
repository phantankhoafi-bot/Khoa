package com.example.util

import android.content.Context
import android.media.MediaPlayer
import android.media.MediaRecorder
import android.os.Build
import android.util.Log
import java.io.File

private const val TAG_REC = "FinnishAudioRecorder"

/**
 * Real Android microphone recorder (AAC/M4A) + self-playback helper
 * used to send authentic Finnish speech audio directly to Gemini multimodal audio evaluation.
 */
class FinnishAudioRecorder(private val context: Context) {
    private var recorder: MediaRecorder? = null
    private var player: MediaPlayer? = null
    private var currentFile: File? = null

    fun startRecording(): Result<File> {
        stopRecordingInternal(deleteFile = false)
        stopPlayback()

        return try {
            val dir = File(context.cacheDir, "suomi_voice").apply { mkdirs() }
            val outFile = File(dir, "speech_${System.currentTimeMillis()}.m4a")

            val rec = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
                MediaRecorder(context)
            } else {
                @Suppress("DEPRECATION")
                MediaRecorder()
            }

            rec.apply {
                setAudioSource(MediaRecorder.AudioSource.MIC)
                setOutputFormat(MediaRecorder.OutputFormat.MPEG_4)
                setAudioEncoder(MediaRecorder.AudioEncoder.AAC)
                setAudioEncodingBitRate(64_000)
                setAudioSamplingRate(16_000)
                setOutputFile(outFile.absolutePath)
                prepare()
                start()
            }

            recorder = rec
            currentFile = outFile
            Result.success(outFile)
        } catch (e: Exception) {
            Log.e(TAG_REC, "Failed to start audio recording", e)
            stopRecordingInternal(deleteFile = true)
            Result.failure(e)
        }
    }

    fun stopRecording(): File? {
        val out = currentFile
        stopRecordingInternal(deleteFile = false)
        return out?.takeIf { it.exists() && it.length() > 500L }
    }

    private fun stopRecordingInternal(deleteFile: Boolean) {
        try {
            recorder?.apply {
                try {
                    stop()
                } catch (_: Exception) {
                }
                reset()
                release()
            }
        } catch (_: Exception) {
        } finally {
            recorder = null
        }
        if (deleteFile) {
            currentFile?.delete()
            currentFile = null
        }
    }

    fun playFile(file: File, onComplete: () -> Unit = {}) {
        stopPlayback()
        if (!file.exists()) return
        try {
            val mp = MediaPlayer().apply {
                setDataSource(file.absolutePath)
                setOnCompletionListener {
                    stopPlayback()
                    onComplete()
                }
                setOnErrorListener { _, _, _ ->
                    stopPlayback()
                    onComplete()
                    true
                }
                prepare()
                start()
            }
            player = mp
        } catch (e: Exception) {
            Log.e(TAG_REC, "Failed to play recorded audio", e)
            stopPlayback()
            onComplete()
        }
    }

    fun stopPlayback() {
        try {
            player?.apply {
                if (isPlaying) stop()
                release()
            }
        } catch (_: Exception) {
        } finally {
            player = null
        }
    }

    fun release() {
        stopRecordingInternal(deleteFile = false)
        stopPlayback()
    }
}
