package com.vansh.muse

import android.content.ContentUris
import android.content.Context
import android.net.Uri
import android.provider.MediaStore
import org.json.JSONArray
import org.json.JSONObject
import java.io.File

/** Legacy metadata identity used to migrate existing favorites, playlists and history. */
fun songKey(title: String, artist: String, album: String) = "$title|$artist|$album".lowercase()

data class Song(
    val id: Long,
    val title: String,
    val artist: String,
    val album: String,
    val albumId: Long,
    val folder: String,
    val durationMs: Long,
    val dateAdded: Long,
) {
    val legacyKey: String = songKey(title, artist, album)
    /** MediaStore IDs distinguish files even when their metadata is identical. */
    val key: String = "media:$id"
    val uri: Uri get() = ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, id)
    val artworkUri: Uri
        get() = ContentUris.withAppendedId(Uri.parse("content://media/external/audio/albumart"), albumId)
}

@Suppress("DEPRECATION")
fun loadSongs(context: Context): List<Song> {
    val columns = arrayOf(
        MediaStore.Audio.Media._ID,
        MediaStore.Audio.Media.TITLE,
        MediaStore.Audio.Media.ARTIST,
        MediaStore.Audio.Media.ALBUM,
        MediaStore.Audio.Media.ALBUM_ID,
        MediaStore.Audio.Media.DATA,
        MediaStore.Audio.Media.DURATION,
        MediaStore.Audio.Media.DATE_ADDED,
    )
    val result = mutableListOf<Song>()
    context.contentResolver.query(
        MediaStore.Audio.Media.EXTERNAL_CONTENT_URI,
        columns,
        "${MediaStore.Audio.Media.IS_MUSIC} != 0",
        null,
        "${MediaStore.Audio.Media.TITLE} COLLATE NOCASE",
    )?.use { c ->
        while (c.moveToNext()) {
            result += Song(
                id = c.getLong(0),
                title = c.getString(1) ?: "Unknown title",
                artist = c.getString(2)?.takeIf { it != MediaStore.UNKNOWN_STRING } ?: "Unknown artist",
                album = c.getString(3) ?: "Unknown album",
                albumId = c.getLong(4),
                folder = c.getString(5)?.let { File(it).parentFile?.name } ?: "Unknown",
                durationMs = c.getLong(6),
                dateAdded = c.getLong(7),
            )
        }
    }
    return result
}

/** Small JSON store. Enough for one user's playlists, favorites and history. */
class Store(context: Context) {
    private val prefs = context.getSharedPreferences("muse", Context.MODE_PRIVATE)

    private fun obj(name: String) = JSONObject(prefs.getString(name, "{}")!!)
    private fun put(name: String, value: Any) = prefs.edit().putString(name, value.toString()).apply()
    private fun JSONArray.strings() = (0 until length()).map { getString(it) }

    fun favorites(): List<String> = JSONArray(prefs.getString("favorites", "[]")!!).strings()

    /**
     * Upgrade metadata-based keys to per-file MediaStore keys without dropping
     * orphaned references. Ambiguous legacy keys expand to every matching file.
     * Running this after scans and backup imports makes the migration idempotent.
     */
    fun migrateSongKeys(songs: List<Song>) {
        val byLegacy = songs.groupBy { it.legacyKey }
        fun migrated(key: String): List<String> =
            if (key.startsWith("media:")) listOf(key)
            else byLegacy[key]?.map { it.key } ?: listOf(key)

        val oldFavorites = favorites()
        val newFavorites = oldFavorites.flatMap(::migrated).distinct()
        if (newFavorites != oldFavorites) put("favorites", JSONArray(newFavorites))

        val oldPlaylists = obj("playlists")
        val newPlaylists = JSONObject()
        oldPlaylists.keys().forEach { name ->
            val oldKeys = oldPlaylists.getJSONArray(name).strings()
            newPlaylists.put(name, JSONArray(oldKeys.flatMap(::migrated).distinct()))
        }
        if (newPlaylists.toString() != oldPlaylists.toString()) put("playlists", newPlaylists)

        val oldStats = obj("stats")
        val newStats = JSONObject()
        val statKeys = oldStats.keys().asSequence().toList()
        statKeys.filter { it.startsWith("media:") }.forEach {
            newStats.put(it, oldStats.getJSONObject(it))
        }
        statKeys.filterNot { it.startsWith("media:") }.forEach { key ->
            migrated(key).forEach { target ->
                if (!newStats.has(target)) newStats.put(target, oldStats.getJSONObject(key))
            }
        }
        if (newStats.toString() != oldStats.toString()) put("stats", newStats)
    }

    fun toggleFavorite(key: String) {
        val list = favorites()
        put("favorites", JSONArray(if (key in list) list - key else list + key))
    }

    fun playlists(): Map<String, List<String>> {
        val o = obj("playlists")
        return o.keys().asSequence().toList().sorted().associateWith { o.getJSONArray(it).strings() }
    }

    fun createPlaylist(name: String) {
        val o = obj("playlists")
        if (!o.has(name)) put("playlists", o.put(name, JSONArray()))
    }

    fun deletePlaylist(name: String) {
        val o = obj("playlists")
        o.remove(name)
        put("playlists", o)
    }

    fun setPlaylist(name: String, keys: List<String>) =
        put("playlists", obj("playlists").put(name, JSONArray(keys)))

    fun recordPlay(key: String) {
        val o = obj("stats")
        val count = o.optJSONObject(key)?.optInt("count") ?: 0
        put("stats", o.put(key, JSONObject().put("count", count + 1).put("last", System.currentTimeMillis())))
    }

    private fun ranked(field: String): List<String> {
        val o = obj("stats")
        return o.keys().asSequence().toList()
            .sortedByDescending { o.getJSONObject(it).optLong(field) }
            .take(20)
    }

    fun recent() = ranked("last")
    fun mostPlayed() = ranked("count")

    var theme: String
        get() = prefs.getString("theme", "System")!!
        set(value) = prefs.edit().putString("theme", value).apply()

    fun saveQueue(ids: List<String>, index: Int, positionMs: Long, shuffle: Boolean, repeat: Int) =
        put(
            "queue",
            JSONObject().put("ids", JSONArray(ids)).put("index", index)
                .put("position", positionMs).put("shuffle", shuffle).put("repeat", repeat),
        )

    class SavedQueue(val ids: List<Long>, val index: Int, val positionMs: Long, val shuffle: Boolean, val repeat: Int)

    fun savedQueue(): SavedQueue? {
        val o = obj("queue")
        val ids = o.optJSONArray("ids") ?: return null
        return SavedQueue(
            ids.strings().mapNotNull { it.toLongOrNull() },
            o.optInt("index"), o.optLong("position"), o.optBoolean("shuffle"), o.optInt("repeat"),
        )
    }

    fun exportBackup(): String = JSONObject()
        .put("version", 1)
        .put("favorites", JSONArray(favorites()))
        .put("playlists", obj("playlists"))
        .put("stats", obj("stats"))
        .toString(2)

    /** Merges a backup into current data. Never removes anything. */
    fun importBackup(text: String) {
        val backup = JSONObject(text)
        require(backup.getInt("version") == 1) { "Unsupported backup version" }
        val newFavorites = backup.getJSONArray("favorites").strings()
        val newPlaylists = backup.getJSONObject("playlists")
        val merged = obj("playlists")
        newPlaylists.keys().forEach { name ->
            val old = merged.optJSONArray(name)?.strings().orEmpty()
            merged.put(name, JSONArray((old + newPlaylists.getJSONArray(name).strings()).distinct()))
        }
        val stats = obj("stats")
        val newStats = backup.getJSONObject("stats")
        newStats.keys().forEach { if (!stats.has(it)) stats.put(it, newStats.getJSONObject(it)) }
        put("favorites", JSONArray((favorites() + newFavorites).distinct()))
        put("playlists", merged)
        put("stats", stats)
    }
}
