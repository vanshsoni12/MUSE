package com.vansh.muse

import android.app.PendingIntent
import android.content.ContentUris
import android.content.Intent
import android.media.audiofx.Equalizer
import android.os.Handler
import android.os.Looper
import android.provider.MediaStore
import androidx.annotation.OptIn
import androidx.media3.common.AudioAttributes
import androidx.media3.common.C
import androidx.media3.common.MediaItem
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.common.util.UnstableApi
import androidx.media3.exoplayer.ExoPlayer
import androidx.media3.session.MediaSession
import androidx.media3.session.MediaSessionService
import com.google.common.util.concurrent.Futures
import com.google.common.util.concurrent.ListenableFuture

/** The UI and service share one process, so these small controllers are plain objects. */
object SleepTimer {
    private val handler = Handler(Looper.getMainLooper())
    var player: ExoPlayer? = null

    private val stop = Runnable { player?.pause() }

    fun inMinutes(minutes: Int) {
        cancel()
        handler.postDelayed(stop, minutes * 60_000L)
    }

    @OptIn(UnstableApi::class)
    fun afterTrack() {
        cancel()
        player?.pauseAtEndOfMediaItems = true
    }

    @OptIn(UnstableApi::class)
    fun cancel() {
        handler.removeCallbacks(stop)
        player?.pauseAtEndOfMediaItems = false
    }
}

object Effects {
    var equalizer: Equalizer? = null
}

class PlaybackService : MediaSessionService() {
    private var session: MediaSession? = null
    private lateinit var store: Store
    private val handler = Handler(Looper.getMainLooper())
    private var counted: String? = null
    private var errorsInRow = 0

    private val ticker = object : Runnable {
        override fun run() {
            session?.player?.let { if (it.isPlaying) save(it) }
            handler.postDelayed(this, 5_000)
        }
    }

    @OptIn(UnstableApi::class)
    override fun onCreate() {
        super.onCreate()
        store = Store(this)
        val attributes = AudioAttributes.Builder()
            .setUsage(C.USAGE_MEDIA)
            .setContentType(C.AUDIO_CONTENT_TYPE_MUSIC)
            .build()
        val player = ExoPlayer.Builder(this)
            .setAudioAttributes(attributes, true)
            .setHandleAudioBecomingNoisy(true)
            .setWakeMode(C.WAKE_MODE_LOCAL)
            .build()
        player.addListener(listener(player))
        SleepTimer.player = player
        attachEqualizer(player.audioSessionId)

        val openApp = PendingIntent.getActivity(
            this, 0, Intent(this, MainActivity::class.java), PendingIntent.FLAG_IMMUTABLE,
        )
        session = MediaSession.Builder(this, player)
            .setSessionActivity(openApp)
            .setCallback(object : MediaSession.Callback {
                override fun onAddMediaItems(
                    mediaSession: MediaSession,
                    controller: MediaSession.ControllerInfo,
                    mediaItems: MutableList<MediaItem>,
                ): ListenableFuture<MutableList<MediaItem>> = Futures.immediateFuture(
                    mediaItems.map { item ->
                        val uri = item.mediaId.toLongOrNull()?.let {
                            ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, it)
                        }
                        item.buildUpon().setUri(uri).build()
                    }.toMutableList(),
                )
            })
            .build()
        handler.post(ticker)
    }

    private fun attachEqualizer(audioSessionId: Int) {
        Effects.equalizer?.release()
        // Some devices have no equalizer; the UI then says it is unavailable.
        Effects.equalizer = runCatching { Equalizer(0, audioSessionId) }.getOrNull()
    }

    @OptIn(UnstableApi::class)
    private fun listener(player: ExoPlayer) = object : Player.Listener {
        override fun onMediaItemTransition(mediaItem: MediaItem?, reason: Int) {
            counted = null
        }

        override fun onPlayWhenReadyChanged(playWhenReady: Boolean, reason: Int) {
            if (reason == Player.PLAY_WHEN_READY_CHANGE_REASON_END_OF_MEDIA_ITEM) {
                player.pauseAtEndOfMediaItems = false
            }
        }

        override fun onAudioSessionIdChanged(audioSessionId: Int) = attachEqualizer(audioSessionId)

        override fun onEvents(p: Player, events: Player.Events) {
            val item = p.currentMediaItem
            if (p.isPlaying && item != null && counted != item.mediaId) {
                counted = item.mediaId
                errorsInRow = 0
                val m = item.mediaMetadata
                store.recordPlay("media:${item.mediaId}")
            }
            save(p)
        }

        override fun onPlayerError(error: PlaybackException) {
            // Skip a deleted or damaged file, but do not loop forever over a broken queue.
            if (player.hasNextMediaItem() && errorsInRow++ < 5) {
                player.seekToNextMediaItem()
                player.prepare()
            }
        }
    }

    private fun save(player: Player) {
        val hasItems = player.mediaItemCount > 0
        store.saveQueue(
            (0 until player.mediaItemCount).map { player.getMediaItemAt(it).mediaId },
            if (hasItems) player.currentMediaItemIndex.coerceAtLeast(0) else 0,
            if (hasItems) player.currentPosition.coerceAtLeast(0L) else 0L,
            player.shuffleModeEnabled,
            player.repeatMode,
        )
    }

    override fun onGetSession(controllerInfo: MediaSession.ControllerInfo) = session

    override fun onTaskRemoved(rootIntent: Intent?) {
        val player = session?.player
        if (player == null || !player.playWhenReady || player.mediaItemCount == 0) stopSelf()
    }

    override fun onDestroy() {
        handler.removeCallbacks(ticker)
        SleepTimer.cancel()
        SleepTimer.player = null
        Effects.equalizer?.release()
        Effects.equalizer = null
        session?.run {
            save(player)
            player.release()
            release()
        }
        session = null
        super.onDestroy()
    }
}
