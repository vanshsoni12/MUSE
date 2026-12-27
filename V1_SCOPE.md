# MUSE — V1 Scope

V1 is a local-file Android player. All other decisions stay in the backlog.

## Included
- Songs, albums, artists, folders, playlists, favorites
- Home (recently played, most played, recently added), Search, Library
- Background playback, notification and headset controls, audio focus
- Mini-player, Now Playing, queue editing, shuffle, repeat, speed
- Queue restore, sleep timer, device equalizer, theme choice
- Manual backup and restore of favorites, playlists and play counts

## Not included
- YouTube, downloads (no authorized provider chosen), cloud sync
- Lyrics, visualizer, crossfade, loudness normalization
- Tags, smart playlists, custom covers, app lock, private listening
- Android Auto, casting, AI features, notifications beyond playback

## Technical choices for v1
- minSdk 26, targetSdk 35, Media3 1.5.1 (conservative versions)
- SharedPreferences with JSON instead of Room; no Hilt, DataStore or Coil
- Songs are identified by title, artist and album for saved lists

## Done when
Daily use for one week with no playback bug, and backup restores after a reinstall.
