package com.vansh.muse

import android.app.Application
import android.content.ComponentName
import android.net.Uri
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.core.content.ContextCompat
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import com.google.common.util.concurrent.ListenableFuture
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

data class PlayerState(
    val queue: List<MediaItem> = emptyList(),
    val index: Int = 0,
    val playing: Boolean = false,
    val shuffle: Boolean = false,
    val repeat: Int = Player.REPEAT_MODE_OFF,
    val speed: Float = 1f,
) {
    val current: MediaItem? get() = queue.getOrNull(index)
}

private fun Song.toMediaItem() = MediaItem.Builder()
    .setMediaId(id.toString())
    .setUri(uri)
    .setMediaMetadata(
        MediaMetadata.Builder()
            .setTitle(title).setArtist(artist).setAlbumTitle(album)
            .setArtworkUri(artworkUri)
            .build(),
    )
    .build()

class MainViewModel(app: Application) : AndroidViewModel(app) {
    val store = Store(app)
    var songs by mutableStateOf(emptyList<Song>())
        private set
    var loading by mutableStateOf(false)
        private set
    var state by mutableStateOf(PlayerState())
        private set
    var theme by mutableStateOf(store.theme)
        private set
    var youtubeResults by mutableStateOf<List<YouTubeVideo>>(emptyList())
        private set
    var youtubeLoading by mutableStateOf(false)
        private set
    var youtubeError by mutableStateOf<String?>(null)
        private set

    fun searchYouTube(query: String) {
        val cleaned = query.trim()
        if (cleaned.isEmpty() || youtubeLoading) return
        if (BuildConfig.YOUTUBE_API_KEY.isBlank()) {
            youtubeError = "Add YOUTUBE_API_KEY to local.properties, then sync Gradle."
            youtubeResults = emptyList()
            return
        }
        viewModelScope.launch {
            youtubeLoading = true
            youtubeError = null
            val result = withContext(Dispatchers.IO) {
                runCatching { YouTubeSearchApi.search(cleaned, BuildConfig.YOUTUBE_API_KEY) }
            }
            result.onSuccess { youtubeResults = it }
                .onFailure {
                    youtubeResults = emptyList()
                    youtubeError = it.message ?: "YouTube search failed. Try again."
                }
            youtubeLoading = false
        }
    }

    /** Bumped whenever stored data changes so that screens read it again. */
    var revision by mutableIntStateOf(0)
        private set

    private var controller: MediaController? = null
    private val future: ListenableFuture<MediaController> =
        MediaController.Builder(app, SessionToken(app, ComponentName(app, PlaybackService::class.java)))
            .buildAsync()
    private var loaded = false

    init {
        future.addListener({
            val c = runCatching { future.get() }.getOrNull() ?: return@addListener
            controller = c
            c.addListener(object : Player.Listener {
                override fun onEvents(player: Player, events: Player.Events) {
                    refresh()
                    revision++
                }
            })
            refresh()
            restoreQueue()
        }, ContextCompat.getMainExecutor(app))
    }

    fun load() {
        if (loading) return
        loading = true
        viewModelScope.launch {
            songs = withContext(Dispatchers.IO) {
                runCatching { loadSongs(getApplication()) }.getOrDefault(emptyList())
            }
            store.migrateSongKeys(songs)
            revision++
            loading = false
            loaded = true
            restoreQueue()
        }
    }

    private fun restoreQueue() {
        val c = controller ?: return
        if (!loaded || c.mediaItemCount > 0) return
        val saved = store.savedQueue() ?: return
        val byId = songs.associateBy { it.id }
        val items = saved.ids.mapNotNull { byId[it]?.toMediaItem() }
        if (items.isEmpty()) return
        val wanted = saved.ids.getOrNull(saved.index)?.toString()
        val found = items.indexOfFirst { it.mediaId == wanted }
        c.shuffleModeEnabled = saved.shuffle
        c.repeatMode = saved.repeat
        c.setMediaItems(items, found.coerceAtLeast(0), if (found >= 0) saved.positionMs else 0L)
        c.prepare()
    }

    private fun refresh() {
        val c = controller ?: return
        state = PlayerState(
            queue = (0 until c.mediaItemCount).map { c.getMediaItemAt(it) },
            index = c.currentMediaItemIndex,
            playing = c.playWhenReady && c.playbackState != Player.STATE_ENDED,
            shuffle = c.shuffleModeEnabled,
            repeat = c.repeatMode,
            speed = c.playbackParameters.speed,
        )
    }

    fun songFor(item: MediaItem?) = songs.firstOrNull { it.id.toString() == item?.mediaId }
    fun byKeys(keys: List<String>): List<Song> {
        val byKey = songs.associateBy { it.key }
        val byLegacy = songs.groupBy { it.legacyKey }
        return keys.flatMap { key -> listOfNotNull(byKey[key]) + byLegacy[key].orEmpty() }
            .distinctBy { it.key }
    }

    fun play(list: List<Song>, index: Int, shuffle: Boolean = false) {
        val c = controller ?: return
        if (list.isEmpty()) return
        c.shuffleModeEnabled = shuffle
        c.setMediaItems(list.map { it.toMediaItem() }, index, 0L)
        c.prepare()
        c.play()
    }

    fun playNext(song: Song) {
        val c = controller ?: return
        if (c.mediaItemCount == 0) play(listOf(song), 0)
        else c.addMediaItem(c.currentMediaItemIndex + 1, song.toMediaItem())
    }

    fun addToQueue(song: Song) {
        val c = controller ?: return
        if (c.mediaItemCount == 0) play(listOf(song), 0) else c.addMediaItem(song.toMediaItem())
    }

    fun toggle() {
        val c = controller ?: return
        if (state.playing) c.pause() else {
            if (c.playbackState == Player.STATE_ENDED) c.seekTo(0)
            c.prepare()
            c.play()
        }
    }

    fun next() { controller?.seekToNext() }
    fun previous() { controller?.seekToPrevious() }
    fun seek(ms: Long) { controller?.seekTo(ms) }
    fun position() = controller?.currentPosition ?: 0L
    fun duration() = controller?.duration?.coerceAtLeast(0L) ?: 0L
    fun toggleShuffle() { controller?.let { it.shuffleModeEnabled = !it.shuffleModeEnabled } }
    fun cycleRepeat() { controller?.let { it.repeatMode = (it.repeatMode + 1) % 3 } }
    fun speed(value: Float) { controller?.setPlaybackSpeed(value) }
    fun jump(index: Int) { controller?.let { it.seekTo(index, 0L); it.play() } }
    fun move(from: Int, to: Int) { if (to in state.queue.indices) controller?.moveMediaItem(from, to) }
    fun removeFromQueue(index: Int) { controller?.removeMediaItem(index) }

    private fun changed(block: Store.() -> Unit) {
        store.block()
        revision++
    }

    fun toggleFavorite(key: String) = changed { toggleFavorite(key) }
    fun createPlaylist(name: String) = changed { createPlaylist(name) }
    fun deletePlaylist(name: String) = changed { deletePlaylist(name) }
    fun addToPlaylist(name: String, key: String) =
        changed { setPlaylist(name, (playlists()[name].orEmpty() + key).distinct()) }
    fun removeFromPlaylist(name: String, key: String) =
        changed { setPlaylist(name, playlists()[name].orEmpty() - key) }

    fun applyTheme(value: String) {
        store.theme = value
        theme = value
    }

    fun backup(uri: Uri): Boolean = runCatching {
        getApplication<Application>().contentResolver.openOutputStream(uri, "wt")!!.use {
            it.write(store.exportBackup().toByteArray())
        }
    }.isSuccess

    fun restore(uri: Uri): Boolean = runCatching {
        val text = getApplication<Application>().contentResolver.openInputStream(uri)!!.use {
            it.readBytes().decodeToString()
        }
        store.importBackup(text)
        store.migrateSongKeys(songs)
        revision++
    }.isSuccess

    override fun onCleared() {
        MediaController.releaseFuture(future)
    }
}
