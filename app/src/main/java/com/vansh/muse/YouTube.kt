package com.vansh.muse

import android.webkit.WebChromeClient
import android.webkit.WebView
import android.webkit.WebViewClient
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.compose.LocalLifecycleOwner
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.net.URLEncoder

data class YouTubeVideo(val id: String, val title: String, val channel: String)

object YouTubeSearchApi {
    fun search(query: String, apiKey: String): List<YouTubeVideo> {
        val encoded = URLEncoder.encode(query, "UTF-8")
        val endpoint = URL("https://www.googleapis.com/youtube/v3/search?part=snippet&type=video&maxResults=15&q=$encoded&key=$apiKey")
        val connection = endpoint.openConnection() as HttpURLConnection
        connection.connectTimeout = 12000
        connection.readTimeout = 12000
        connection.requestMethod = "GET"
        try {
            val code = connection.responseCode
            val stream = if (code in 200..299) connection.inputStream else connection.errorStream
            val body = stream?.bufferedReader()?.use { it.readText() }.orEmpty()
            if (code !in 200..299) {
                val message = runCatching {
                    JSONObject(body).getJSONObject("error").getString("message")
                }.getOrDefault("YouTube request failed (HTTP $code)")
                throw IllegalStateException(message)
            }
            val items = JSONObject(body).optJSONArray("items") ?: return emptyList()
            return (0 until items.length()).mapNotNull { index ->
                val item = items.optJSONObject(index) ?: return@mapNotNull null
                val id = item.optJSONObject("id")?.optString("videoId").orEmpty()
                val snippet = item.optJSONObject("snippet") ?: return@mapNotNull null
                if (id.isBlank()) return@mapNotNull null
                YouTubeVideo(id, snippet.optString("title", "Untitled video"), snippet.optString("channelTitle", "YouTube"))
            }
        } finally {
            connection.disconnect()
        }
    }
}

@Composable
fun YouTubeSearchPanel(query: String, onQueryChange: (String) -> Unit, vm: MainViewModel, onPlay: (YouTubeVideo) -> Unit) {
    Column(Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = query, onValueChange = onQueryChange,
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            singleLine = true, label = { Text("Search YouTube videos") },
        )
        Button(
            onClick = { vm.searchYouTube(query) },
            enabled = query.isNotBlank() && !vm.youtubeLoading,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        ) { Text(if (vm.youtubeLoading) "Searching…" else "Search YouTube") }
        if (vm.youtubeLoading) LinearProgressIndicator(Modifier.fillMaxWidth())
        vm.youtubeError?.let { Text(it, Modifier.padding(16.dp), color = MaterialTheme.colorScheme.error) }
        if (!vm.youtubeLoading && vm.youtubeError == null && vm.youtubeResults.isEmpty()) {
            Text("Search YouTube for music videos, live sessions and performances.", Modifier.padding(16.dp))
        }
        LazyColumn(Modifier.weight(1f)) {
            items(vm.youtubeResults, key = { it.id }) { video ->
                ListItem(
                    modifier = Modifier.clickable { onPlay(video) },
                    headlineContent = { Text(video.title, maxLines = 2) },
                    supportingContent = { Text(video.channel, maxLines = 1) },
                    trailingContent = { Text("▶") },
                )
                HorizontalDivider()
            }
        }
    }
}

@Composable
fun YouTubePlayerScreen(video: YouTubeVideo, onBack: () -> Unit) {
    val context = LocalContext.current
    val lifecycleOwner = LocalLifecycleOwner.current
    var playerWebView by remember { mutableStateOf<WebView?>(null) }
    BackHandler(onBack = onBack)

    DisposableEffect(lifecycleOwner, playerWebView) {
        val observer = LifecycleEventObserver { _, event ->
            when (event) {
                Lifecycle.Event.ON_PAUSE -> {
                    playerWebView?.evaluateJavascript(
                        "document.querySelector('iframe')?.contentWindow?.postMessage(JSON.stringify({event:'command',func:'pauseVideo',args:[]}), '*')",
                        null,
                    )
                    playerWebView?.onPause()
                }
                Lifecycle.Event.ON_RESUME -> playerWebView?.onResume()
                else -> Unit
            }
        }
        lifecycleOwner.lifecycle.addObserver(observer)
        onDispose {
            lifecycleOwner.lifecycle.removeObserver(observer)
            playerWebView?.apply {
                evaluateJavascript(
                    "document.querySelector('iframe')?.contentWindow?.postMessage(JSON.stringify({event:'command',func:'pauseVideo',args:[]}), '*')",
                    null,
                )
                stopLoading()
                destroy()
            }
            playerWebView = null
        }
    }

    Column(Modifier.fillMaxSize()) {
        Row(Modifier.fillMaxWidth().padding(8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            TextButton(onClick = onBack) { Text("← Back") }
            Text("YouTube", style = MaterialTheme.typography.titleMedium)
        }
        Text(video.title, Modifier.padding(horizontal = 16.dp), style = MaterialTheme.typography.titleMedium)
        Text(video.channel, Modifier.padding(horizontal = 16.dp, vertical = 4.dp), style = MaterialTheme.typography.bodySmall)
        AndroidView(
            modifier = Modifier.fillMaxWidth().height(240.dp),
            factory = {
                WebView(context).also { playerWebView = it }.apply {
                    settings.javaScriptEnabled = true
                    settings.domStorageEnabled = true
                    settings.mediaPlaybackRequiresUserGesture = true
                    webChromeClient = WebChromeClient()
                    webViewClient = WebViewClient()
                    val html = """
                        <!doctype html><html><head><meta name="viewport" content="width=device-width, initial-scale=1">
                        <style>html,body{margin:0;padding:0;background:#000;width:100%;height:100%;overflow:hidden}
                        iframe{width:100%;height:100%;border:0}</style></head><body>
                        <iframe src="https://www.youtube.com/embed/${video.id}?playsinline=1&enablejsapi=1"
                        title="YouTube video player" allow="accelerometer; autoplay; clipboard-write; encrypted-media; gyroscope; picture-in-picture; web-share"
                        referrerpolicy="strict-origin-when-cross-origin" allowfullscreen></iframe>
                        </body></html>
                    """.trimIndent()
                    loadDataWithBaseURL("https://www.youtube.com/", html, "text/html", "UTF-8", null)
                }
            },
            update = {},
        )
        Text(
            "Playback is provided by YouTube. It stops when you leave this player; YouTube audio is not added to the local background queue.",
            Modifier.padding(16.dp), style = MaterialTheme.typography.bodySmall,
        )
    }
}
