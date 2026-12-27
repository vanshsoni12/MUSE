package com.vansh.muse

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.QueueMusic
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.delay

@Composable
fun MiniPlayer(vm: MainViewModel, open: () -> Unit) {
    val item = vm.state.current ?: return
    Surface(tonalElevation = 6.dp) {
        ListItem(
            modifier = Modifier.clickable(onClick = open),
            leadingContent = { Artwork(item.mediaId, item.mediaMetadata.artworkUri, Modifier.size(48.dp)) },
            headlineContent = { Text("${item.mediaMetadata.title}", maxLines = 1, overflow = TextOverflow.Ellipsis) },
            supportingContent = { Text("${item.mediaMetadata.artist}", maxLines = 1) },
            trailingContent = {
                Row {
                    IconButton(onClick = vm::toggle) {
                        Icon(
                            if (vm.state.playing) Icons.Default.Pause else Icons.Default.PlayArrow,
                            if (vm.state.playing) "Pause" else "Play",
                        )
                    }
                    IconButton(onClick = vm::next) { Icon(Icons.Default.SkipNext, "Next") }
                }
            },
        )
    }
}

@Composable
fun NowPlaying(vm: MainViewModel, close: () -> Unit) {
    val state = vm.state
    val item = state.current ?: return
    val song = vm.songFor(item)
    var showQueue by remember { mutableStateOf(false) }
    var speedDialog by remember { mutableStateOf(false) }
    var position by remember { mutableLongStateOf(0L) }
    var dragging by remember { mutableStateOf<Float?>(null) }
    BackHandler { if (showQueue) showQueue = false else close() }
    LaunchedEffect(item.mediaId) {
        while (true) {
            position = vm.position()
            delay(500)
        }
    }
    val duration = vm.duration().takeIf { it > 0 } ?: song?.durationMs ?: 0L
    val favorite = remember(vm.revision, item.mediaId) { song != null && song.key in vm.store.favorites() }

    Column(Modifier.fillMaxSize().systemBarsPadding().padding(16.dp)) {
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            IconButton(onClick = close) { Icon(Icons.Default.KeyboardArrowDown, "Close player") }
            Row {
                TextButton(onClick = { speedDialog = true }) { Text("${state.speed}x") }
                IconButton(onClick = { showQueue = !showQueue }) {
                    Icon(Icons.AutoMirrored.Filled.QueueMusic, "Queue")
                }
            }
        }
        if (showQueue) {
            LazyColumn(Modifier.weight(1f)) {
                itemsIndexed(state.queue) { i, queued ->
                    ListItem(
                        modifier = Modifier.clickable { vm.jump(i) },
                        headlineContent = {
                            Text(
                                "${queued.mediaMetadata.title}",
                                maxLines = 1,
                                color = if (i == state.index) MaterialTheme.colorScheme.primary
                                else MaterialTheme.colorScheme.onSurface,
                            )
                        },
                        trailingContent = {
                            Row {
                                IconButton(onClick = { vm.move(i, i - 1) }) { Icon(Icons.Default.ArrowUpward, "Move up") }
                                IconButton(onClick = { vm.move(i, i + 1) }) { Icon(Icons.Default.ArrowDownward, "Move down") }
                                IconButton(onClick = { vm.removeFromQueue(i) }) { Icon(Icons.Default.Close, "Remove") }
                            }
                        },
                    )
                }
            }
        } else {
            Column(
                Modifier.weight(1f).fillMaxWidth().verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center,
            ) {
                Artwork(item.mediaId, item.mediaMetadata.artworkUri, Modifier.widthIn(max = 360.dp).fillMaxWidth().aspectRatio(1f), 720)
            }
        }
        ListItem(
            headlineContent = { Text("${item.mediaMetadata.title}", maxLines = 1, overflow = TextOverflow.Ellipsis) },
            supportingContent = { Text("${item.mediaMetadata.artist}", maxLines = 1) },
            trailingContent = {
                IconButton(enabled = song != null, onClick = { song?.let { vm.toggleFavorite(it.key) } }) {
                    Icon(if (favorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder, "Favorite")
                }
            },
        )
        Slider(
            value = dragging ?: position.toFloat().coerceIn(0f, duration.toFloat()),
            onValueChange = { dragging = it },
            onValueChangeFinished = {
                dragging?.let { vm.seek(it.toLong()); position = it.toLong() }
                dragging = null
            },
            valueRange = 0f..duration.coerceAtLeast(1L).toFloat(),
        )
        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text(time(dragging?.toLong() ?: position))
            Text(time(duration))
        }
        Row(
            Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val on = MaterialTheme.colorScheme.primary
            val off = MaterialTheme.colorScheme.onSurfaceVariant
            IconButton(onClick = vm::toggleShuffle) {
                Icon(Icons.Default.Shuffle, if (state.shuffle) "Shuffle on" else "Shuffle off", tint = if (state.shuffle) on else off)
            }
            IconButton(onClick = vm::previous) { Icon(Icons.Default.SkipPrevious, "Previous") }
            FilledIconButton(onClick = vm::toggle, Modifier.size(64.dp)) {
                Icon(if (state.playing) Icons.Default.Pause else Icons.Default.PlayArrow, if (state.playing) "Pause" else "Play")
            }
            IconButton(onClick = vm::next) { Icon(Icons.Default.SkipNext, "Next") }
            IconButton(onClick = vm::cycleRepeat) {
                Icon(
                    if (state.repeat == 1) Icons.Default.RepeatOne else Icons.Default.Repeat,
                    listOf("Repeat off", "Repeat one", "Repeat all")[state.repeat],
                    tint = if (state.repeat == 0) off else on,
                )
            }
        }
    }
    if (speedDialog) {
        ChoiceDialog("Playback speed", listOf("0.75", "1.0", "1.25", "1.5", "2.0"), { vm.speed(it.toFloat()) }) {
            speedDialog = false
        }
    }
}

@Composable
fun SleepDialog(close: () -> Unit) {
    ChoiceDialog(
        "Sleep timer",
        listOf("15 minutes", "30 minutes", "60 minutes", "After this track", "Off"),
        { choice ->
            when (choice) {
                "Off" -> SleepTimer.cancel()
                "After this track" -> SleepTimer.afterTrack()
                else -> SleepTimer.inMinutes(choice.substringBefore(" ").toInt())
            }
        },
        close,
    )
}

@Composable
fun EqualizerDialog(close: () -> Unit) {
    val eq = Effects.equalizer
    var enabled by remember { mutableStateOf(eq?.enabled == true) }
    var tick by remember { mutableIntStateOf(0) }
    AlertDialog(
        onDismissRequest = close,
        title = { Text("Equalizer") },
        text = {
            if (eq == null) Text("Play a song first. If it still does not appear, this phone does not offer an equalizer.")
            else Column(Modifier.verticalScroll(rememberScrollState())) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Switch(enabled, { enabled = it; eq.enabled = it })
                    Text("  Enabled")
                }
                val range = eq.bandLevelRange
                repeat(eq.numberOfBands.toInt()) { i ->
                    val band = i.toShort()
                    val level = remember(tick) { eq.getBandLevel(band).toFloat() }
                    Text("${eq.getCenterFreq(band) / 1000} Hz: ${level.toInt() / 100} dB")
                    Slider(
                        value = level,
                        onValueChange = { eq.setBandLevel(band, it.toInt().toShort()); tick++ },
                        valueRange = range[0].toFloat()..range[1].toFloat(),
                        enabled = enabled,
                    )
                }
                TextButton(onClick = {
                    repeat(eq.numberOfBands.toInt()) { eq.setBandLevel(it.toShort(), 0) }
                    tick++
                }) { Text("Reset") }
            }
        },
        confirmButton = { TextButton(onClick = close) { Text("Done") } },
    )
}
