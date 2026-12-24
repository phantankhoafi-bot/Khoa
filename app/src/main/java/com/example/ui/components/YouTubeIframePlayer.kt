package com.example.ui.components

import android.annotation.SuppressLint
import android.os.Handler
import android.os.Looper
import android.webkit.JavascriptInterface
import android.webkit.WebChromeClient
import android.webkit.WebResourceRequest
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView

class YouTubePlayerController {
    internal var webView: WebView? = null
    internal var isPlayerReady: Boolean = false
    private var pendingRate: Float? = null

    fun seekTo(seconds: Double, autoPlay: Boolean = true) {
        val safeSec = seconds.coerceAtLeast(0.0)
        val playFlag = if (autoPlay) "true" else "false"
        evalJs("if (window.suomiSeekTo) window.suomiSeekTo($safeSec, $playFlag);")
    }

    fun setPlaybackRate(rate: Float) {
        pendingRate = rate
        evalJs("if (window.suomiSetRate) window.suomiSetRate($rate);")
    }

    fun play() {
        evalJs("if (window.suomiPlay) window.suomiPlay();")
    }

    fun pause() {
        evalJs("if (window.suomiPause) window.suomiPause();")
    }

    internal fun loadVideoId(videoId: String) {
        val safeId = videoId.replace(Regex("[^a-zA-Z0-9_-]"), "")
        if (safeId.isBlank()) return
        evalJs("if (window.suomiLoadVideo) window.suomiLoadVideo('$safeId');")
        pendingRate?.let { setPlaybackRate(it) }
    }

    internal fun applyPendingRate() {
        pendingRate?.let { rate ->
            evalJs("if (window.suomiSetRate) window.suomiSetRate($rate);")
        }
    }

    private fun evalJs(script: String) {
        val wv = webView ?: return
        wv.post { wv.evaluateJavascript(script, null) }
    }
}

@SuppressLint("SetJavaScriptEnabled")
@Composable
fun YouTubeIframePlayer(
    videoId: String,
    controller: YouTubePlayerController,
    onDurationReady: (Int) -> Unit,
    onTimeUpdate: (Double) -> Unit,
    onPlayingChanged: (Boolean) -> Unit,
    onError: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val mainHandler = remember { Handler(Looper.getMainLooper()) }

    val latestDurationCb by rememberUpdatedState(onDurationReady)
    val latestTimeCb by rememberUpdatedState(onTimeUpdate)
    val latestPlayingCb by rememberUpdatedState(onPlayingChanged)
    val latestErrorCb by rememberUpdatedState(onError)

    val safeInitialId = remember(videoId) { videoId.replace(Regex("[^a-zA-Z0-9_-]"), "") }

    val webView = remember(context) {
        WebView(context).apply {
            setBackgroundColor(android.graphics.Color.BLACK)
            settings.javaScriptEnabled = true
            settings.domStorageEnabled = true
            settings.mediaPlaybackRequiresUserGesture = false
            settings.loadWithOverviewMode = true
            settings.useWideViewPort = true
            webChromeClient = WebChromeClient()
            webViewClient = object : WebViewClient() {
                override fun shouldOverrideUrlLoading(view: WebView?, request: WebResourceRequest?): Boolean {
                    val host = request?.url?.host.orEmpty().lowercase()
                    return !(host.endsWith("youtube.com") || host.endsWith("youtube-nocookie.com") || host.endsWith("ytimg.com") || host.endsWith("googlevideo.com"))
                }
            }
            addJavascriptInterface(
                object {
                    @JavascriptInterface
                    fun onReady(durationSec: Double) {
                        mainHandler.post {
                            controller.isPlayerReady = true
                            controller.applyPendingRate()
                            if (durationSec > 0.0) {
                                latestDurationCb(durationSec.toInt())
                            }
                        }
                    }

                    @JavascriptInterface
                    fun onTimeUpdate(currentSec: Double) {
                        mainHandler.post {
                            latestTimeCb(currentSec)
                        }
                    }

                    @JavascriptInterface
                    fun onStateChange(state: Int, durationSec: Double) {
                        mainHandler.post {
                            if (durationSec > 0.0) {
                                latestDurationCb(durationSec.toInt())
                            }
                            // YouTube IFrame API: 1 = PLAYING
                            latestPlayingCb(state == 1)
                        }
                    }

                    @JavascriptInterface
                    fun onError(code: Int) {
                        val msg = when (code) {
                            2 -> "Link video YouTube không hợp lệ."
                            5 -> "Trình phát tạm gặp lỗi. Hãy bấm Thử lại."
                            100 -> "Video không tồn tại hoặc đang ở chế độ riêng tư."
                            101, 150 -> "Chủ kênh tắt chế độ nhúng cho video này. Hãy thử video công khai khác."
                            else -> "Không phát được video YouTube này (mã $code)."
                        }
                        mainHandler.post { latestErrorCb(msg) }
                    }
                },
                "AndroidYouTubeBridge"
            )
            loadDataWithBaseURL(
                "https://www.youtube.com",
                buildOfficialYouTubeIframeHtml(safeInitialId),
                "text/html",
                "utf-8",
                null
            )
        }
    }

    LaunchedEffect(videoId) {
        controller.webView = webView
        if (controller.isPlayerReady && safeInitialId.isNotBlank()) {
            controller.loadVideoId(safeInitialId)
        }
    }

    DisposableEffect(webView) {
        controller.webView = webView
        onDispose {
            controller.webView = null
            controller.isPlayerReady = false
            webView.stopLoading()
            webView.loadUrl("about:blank")
            webView.destroy()
        }
    }

    Box(
        modifier = modifier
            .fillMaxWidth()
            .aspectRatio(16f / 9f)
            .clip(RoundedCornerShape(14.dp))
            .background(Color.Black)
    ) {
        AndroidView(
            factory = { webView },
            modifier = Modifier.fillMaxSize()
        )
    }
}

private fun buildOfficialYouTubeIframeHtml(initialVideoId: String): String = """
<!DOCTYPE html>
<html>
<head>
  <meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
  <style>
    html, body { margin: 0; padding: 0; width: 100%; height: 100%; background: #000; overflow: hidden; }
    #player { position: absolute; top: 0; left: 0; width: 100%; height: 100%; }
  </style>
</head>
<body>
  <div id="player"></div>
  <script src="https://www.youtube.com/iframe_api"></script>
  <script>
    var player = null;
    var pollTimer = null;
    var pendingVideoId = '$initialVideoId';

    function onYouTubeIframeAPIReady() {
      player = new YT.Player('player', {
        width: '100%',
        height: '100%',
        videoId: pendingVideoId,
        playerVars: {
          playsinline: 1,
          rel: 0,
          modestbranding: 1,
          enablejsapi: 1,
          origin: 'https://www.youtube.com'
        },
        events: {
          onReady: function(e) {
            var dur = 0;
            try { dur = e.target.getDuration() || 0; } catch (err) {}
            if (window.AndroidYouTubeBridge) {
              AndroidYouTubeBridge.onReady(dur);
            }
            startPolling();
          },
          onStateChange: function(e) {
            var dur = 0;
            try { dur = e.target.getDuration() || 0; } catch (err) {}
            if (window.AndroidYouTubeBridge) {
              AndroidYouTubeBridge.onStateChange(e.data, dur);
            }
          },
          onError: function(e) {
            if (window.AndroidYouTubeBridge) {
              AndroidYouTubeBridge.onError(e.data);
            }
          }
        }
      });
    }

    function startPolling() {
      if (pollTimer) clearInterval(pollTimer);
      pollTimer = setInterval(function() {
        if (player && typeof player.getCurrentTime === 'function') {
          try {
            var t = player.getCurrentTime();
            if (typeof t === 'number' && !isNaN(t) && window.AndroidYouTubeBridge) {
              AndroidYouTubeBridge.onTimeUpdate(t);
            }
          } catch (err) {}
        }
      }, 250);
    }

    window.suomiLoadVideo = function(vid) {
      pendingVideoId = vid;
      if (player && typeof player.cueVideoById === 'function') {
        player.cueVideoById(vid);
      }
    };

    window.suomiSeekTo = function(sec, autoPlay) {
      if (player && typeof player.seekTo === 'function') {
        player.seekTo(sec, true);
        if (autoPlay && typeof player.playVideo === 'function') {
          player.playVideo();
        }
      }
    };

    window.suomiSetRate = function(rate) {
      if (player && typeof player.setPlaybackRate === 'function') {
        player.setPlaybackRate(rate);
      }
    };

    window.suomiPlay = function() {
      if (player && typeof player.playVideo === 'function') player.playVideo();
    };

    window.suomiPause = function() {
      if (player && typeof player.pauseVideo === 'function') player.pauseVideo();
    };
  </script>
</body>
</html>
""".trimIndent()
