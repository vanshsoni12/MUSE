package com.vansh.muse

import android.widget.Toast
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

private val tabs = listOf("Songs", "Albums", "Artists", "Folders", "Playlists", "Favorites")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun App(vm: MainViewModel) {
    var page by remember { mutableStateOf("Home") }
    var tab by remember { mutableIntStateOf(0) }
    var detail by remember { mutableStateOf<String?>(null) }
    var query by remember { mutableStateOf("") }
    var youtubeMode by remember { mutableStateOf(false) }
    var youtubePlayer by remember { mutableStateOf<YouTubeVideo?>(null) }
    var sort by remember { mutableStateOf("Title") }
    var player by remember { mutableStateOf(false) }
    var menu by remember { mutableStateOf(false) }
    var dialog by remember { mutableStateOf("") }
    var adding by remember { mutableStateOf<Song?>(null) }
    val context = LocalContext.current
    fun toast(text: String) = Toast.makeText(context, text, Toast.LENGTH_SHORT).show()

    val export = rememberLauncherForActivityResult(ActivityResultContracts.CreateDocument("application/json")) {
        if (it != null) toast(if (vm.backup(it)) "Backup saved" else "Backup failed")
    }
    val restore = rememberLauncherForActivityResult(ActivityResultContracts.OpenDocument()) {
        if (it != null) toast(if (vm.restore(it)) "Backup merged" else "That file is not a MUSE backup")
    }

    if (youtubePlayer != null) {
        YouTubePlayerScreen(youtubePlayer!!) { youtubePlayer = null }
        return
    }
    if (player && vm.state.current != null) {
        NowPlaying(vm) { player = false }
        return
    }
    BackHandler(detail != null) { detail = null }
    BackHandler(detail == null && page != "Home") { page = "Home" }

    // Reading revision makes this screen update when stored data changes.
    val revision = vm.revision
    val favorites = remember(revision) { vm.store.favorites() }
    val playlists = remember(revision) { vm.store.playlists() }
    val recent = remember(revision, vm.songs) { vm.byKeys(vm.store.recent()) }
    val most = remember(revision, vm.songs) { vm.byKeys(vm.store.mostPlayed()) }

    fun LazyListScope.songList(list: List<Song>, playlist: String? = null) {
        itemsIndexed(list) { index, song ->
            val actions = mutableListOf<Pair<String, () -> Unit>>(
                "Play next" to { vm.playNext(song) },
                "Add to queue" to { vm.addToQueue(song) },
                (if (song.key in favorites) "Remove favorite" else "Add to favorites") to
                    { vm.toggleFavorite(song.key) },
                "Add to playlist" to { adding = song },
            )
            if (playlist != null) actions += "Remove from playlist" to { vm.removeFromPlaylist(playlist, song.key) }
            SongRow(song, { vm.play(list, index) }, actions)
        }
    }

    fun LazyListScope.playButtons(list: List<Song>) {
        if (list.isNotEmpty()) item {
            Row(Modifier.padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = { vm.play(list, 0) }) { Text("Play all") }
                OutlinedButton(onClick = { vm.play(list, list.indices.random(), shuffle = true) }) { Text("Shuffle") }
            }
        }
    }

    fun LazyListScope.heading(text: String) {
        item { Text(text, Modifier.padding(16.dp), style = MaterialTheme.typography.titleMedium) }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(detail ?: if (page == "Home") "MUSE" else page) },
                navigationIcon = {
                    if (detail != null) IconButton(onClick = { detail = null }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                actions = {
                    IconButton(onClick = { menu = true }) { Icon(Icons.Default.MoreVert, "Menu") }
                    DropdownMenu(menu, onDismissRequest = { menu = false }) {
                        listOf("Sort", "Sleep timer", "Equalizer", "Theme", "Back up", "Restore", "Rescan music")
                            .forEach { label ->
                                DropdownMenuItem(text = { Text(label) }, onClick = {
                                    menu = false
                                    when (label) {
                                        "Back up" -> export.launch("muse-backup.json")
                                        "Restore" -> restore.launch(arrayOf("*/*"))
                                        "Rescan music" -> vm.load()
                                        else -> dialog = label
                                    }
                                })
                            }
                    }
                },
            )
        },
        bottomBar = {
            Column {
                MiniPlayer(vm) { player = true }
                NavigationBar {
                    listOf(
                        "Home" to Icons.Default.Home,
                        "Search" to Icons.Default.Search,
                        "Library" to Icons.Default.LibraryMusic,
                    ).forEach { (name, icon) ->
                        NavigationBarItem(
                            selected = page == name,
                            onClick = { page = name; detail = null },
                            icon = { Icon(icon, null) },
                            label = { Text(name) },
                        )
                    }
                }
            }
        },
    ) { padding ->
        Column(Modifier.padding(padding).fillMaxSize()) {
            if (vm.loading) LinearProgressIndicator(Modifier.fillMaxWidth())
            if (!vm.loading && vm.songs.isEmpty()) {
                Text(
                    "No music found. Copy audio files to this phone, then choose Rescan music from the menu.",
                    Modifier.padding(24.dp),
                )
            }
            val sorted = remember(vm.songs, sort) {
                when (sort) {
                    "Artist" -> vm.songs.sortedBy { it.artist.lowercase() }
                    "Recently added" -> vm.songs.sortedByDescending { it.dateAdded }
                    "Duration" -> vm.songs.sortedBy { it.durationMs }
                    else -> vm.songs
                }
            }
            when (page) {
                "Home" -> LazyColumn(Modifier.fillMaxSize()) {
                    playButtons(sorted)
                    if (recent.isNotEmpty()) { heading("Recently played"); songList(recent.take(5)) }
                    if (most.isNotEmpty()) { heading("Most played"); songList(most.take(5)) }
                    heading("Recently added")
                    songList(vm.songs.sortedByDescending { it.dateAdded }.take(10))
                }
                "Search" -> {
                    Row(Modifier.fillMaxWidth().padding(horizontal = 16.dp), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        FilterChip(selected = !youtubeMode, onClick = { youtubeMode = false }, label = { Text("On device") })
                        FilterChip(selected = youtubeMode, onClick = { youtubeMode = true }, label = { Text("YouTube") })
                    }
                    if (youtubeMode) {
                        YouTubeSearchPanel(query, { query = it }, vm) { youtubePlayer = it }
                    } else {
                        OutlinedTextField(
                            query, { query = it },
                            Modifier.fillMaxWidth().padding(horizontal = 16.dp),
                            singleLine = true,
                            label = { Text("Title, artist or album") },
                            leadingIcon = { Icon(Icons.Default.Search, null) },
                        )
                        val words = query.trim().lowercase().split(" ").filter { it.isNotEmpty() }
                        val results = if (words.isEmpty()) emptyList()
                        else sorted.filter { song -> words.all { it in song.legacyKey } }
                        LazyColumn(Modifier.fillMaxSize()) { songList(results) }
                    }
                }
                else -> {
                    ScrollableTabRow(tab, edgePadding = 8.dp) {
                        tabs.forEachIndexed { i, name ->
                            Tab(tab == i, onClick = { tab = i; detail = null }, text = { Text(name) })
                        }
                    }
                    val name = tabs[tab]
                    val group: ((Song) -> String)? = when (name) {
                        "Albums" -> { s -> s.album }
                        "Artists" -> { s -> s.artist }
                        "Folders" -> { s -> s.folder }
                        else -> null
                    }
                    LazyColumn(Modifier.fillMaxSize()) {
                        val open = detail
                        when {
                            group != null && open == null -> {
                                val groups = sorted.groupBy(group).toList().sortedBy { it.first.lowercase() }
                                items(groups) { (title, list) ->
                                    ListItem(
                                        modifier = Modifier.clickable { detail = title },
                                        headlineContent = { Text(title) },
                                        supportingContent = { Text("${list.size} songs") },
                                    )
                                }
                            }
                            group != null -> {
                                val list = sorted.filter { group(it) == open }
                                playButtons(list)
                                songList(list)
                            }
                            name == "Playlists" && open == null -> {
                                item {
                                    TextButton(onClick = { dialog = "New playlist" }, Modifier.padding(8.dp)) {
                                        Text("+ New playlist")
                                    }
                                }
                                items(playlists.keys.toList()) { title ->
                                    ListItem(
                                        modifier = Modifier.clickable { detail = title },
                                        headlineContent = { Text(title) },
                                        supportingContent = { Text("${vm.byKeys(playlists[title].orEmpty()).size} songs") },
                                    )
                                }
                            }
                            name == "Playlists" && open != null -> {
                                val list = vm.byKeys(playlists[open].orEmpty())
                                playButtons(list)
                                songList(list, open)
                                item {
                                    TextButton(onClick = { dialog = "Delete playlist" }, Modifier.padding(8.dp)) {
                                        Text("Delete playlist")
                                    }
                                }
                            }
                            else -> {
                                val list = if (name == "Favorites") sorted.filter { it.key in favorites } else sorted
                                playButtons(list)
                                songList(list)
                            }
                        }
                    }
                }
            }
        }
    }

    val close = { dialog = "" }
    when (dialog) {
        "Sort" -> ChoiceDialog("Sort by", listOf("Title", "Artist", "Recently added", "Duration"), { sort = it }, close)
        "Theme" -> ChoiceDialog("Theme", listOf("System", "Light", "Dark"), { vm.applyTheme(it) }, close)
        "Sleep timer" -> SleepDialog(close)
        "Equalizer" -> EqualizerDialog(close)
        "New playlist" -> NameDialog({ name ->
            vm.createPlaylist(name)
            adding?.let { vm.addToPlaylist(name, it.key) }
            adding = null
        }, close)
        "Delete playlist" -> AlertDialog(
            onDismissRequest = close,
            title = { Text("Delete this playlist?") },
            text = { Text("Your audio files are not deleted.") },
            confirmButton = {
                TextButton(onClick = { detail?.let { vm.deletePlaylist(it) }; detail = null; close() }) {
                    Text("Delete")
                }
            },
            dismissButton = { TextButton(onClick = close) { Text("Cancel") } },
        )
    }
    val song = adding
    if (song != null && dialog != "New playlist") {
        ChoiceDialog(
            "Add to playlist",
            listOf("+ New playlist") + playlists.keys,
            { choice ->
                if (choice == "+ New playlist") dialog = "New playlist"
                else { vm.addToPlaylist(choice, song.key); adding = null }
            },
            // ChoiceDialog dismisses after a pick, so keep the song while naming a new playlist.
            { if (dialog != "New playlist") adding = null },
        )
    }
}
