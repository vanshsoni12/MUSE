# MUSE — Product Requirements

**Status:** Planning draft. Confirmed decisions are identified separately from proposals.

## 1. Product goals

MUSE should provide a convenient personal music experience on Android, combining music discovery, a durable local library, playlists, and permitted offline listening.

Primary goals:
- Broad Android compatibility: support the widest practical range of Android versions and devices, with version-aware fallbacks where feasible. The exact minimum Android version must be established by a compatibility audit before implementation; literal support for every Android release/device is not promised.
- A Spotify-inspired but distinct music interface, with a hybrid Home combining discovery/recommendations and prominent access to the user's own music, alongside Search, Library, playlists, and Now Playing.
- Adaptive theme: follow Android system appearance by default, with manual System, Dark, and Light choices.
- Free personal use with no mandatory MUSE subscription or paid MUSE account; third-party provider costs and restrictions remain separate.
- Discover music through supported sources.
- Import and play local audio files.
- Save music for offline use only when the source grants that capability.
- Keep library data and user organization available offline.
- Make storage use visible and predictable.

## 2. Confirmed decisions

| Area | Decision |
|---|---|
| Platform | Android, targeting the widest practical version/device range (exact minimum pending compatibility validation) |
| Use | Personal; MUSE intended to be free with no mandatory MUSE subscription/account |
| Discovery source | YouTube |
| Download behavior | Hybrid and permission-aware |
| Player design | Unified interface; source-appropriate engines |
| Background playback | Depends on source permissions and capabilities |
| Audio quality | Adaptive |
| Storage management | Advanced |
| Library organization | Advanced: smart collections, folders, tags, smart playlists, filters |

See [Product Decisions](PRODUCT_DECISIONS.md) for details.

## 3. Primary navigation

Confirmed bottom navigation: **Home | Search | Library | Downloads**.

- Home is the hybrid discovery and personal-music landing screen.
- Search is a dedicated destination.
- Library contains the user's music organization and an entry point to Settings.
- Downloads has a dedicated destination for the download queue and download management.
- Settings is accessed from within Library, not as a bottom-navigation item.

## 4. Home screen

Confirmed direction: Hybrid.

The Home should combine:
- Recently played and Continue Listening.
- Personalized recommendations and smart collections where sufficient data is available.
- Music discovery and playlist surfaces.
- Prominent shortcuts to the user's library, favorites, and playlists.

Recommendations should complement the personal library, not push it out of view.

## 5. Discovery and search

Proposed capabilities:
- Search YouTube for videos and music metadata through permitted official interfaces.
- Display available metadata such as title, artist/channel, artwork, duration, and source.
- Save YouTube references in MUSE playlists or bookmarks.
- Search authorized alternative sources and the local library for equivalent tracks.
- Match carefully by title, artist, album, duration, and version (original, remix, live, acoustic, etc.).
- Ask the user when a match is uncertain; do not silently substitute a different version.

YouTube discovery does not imply permission to download or extract audio.

Confirmed discovery direction: Both (Option C).
- Keep everyday search simple and fast for songs, artists, albums, and playlists.
- Provide advanced multi-source discovery across YouTube, the local library, and other authorized providers where official interfaces and terms permit.
- Offer filters such as source, genre, duration, artist, album, and other available metadata.
- Include new-release and related-music exploration only where reliable, permitted metadata is available.
- Preserve source identity, attribution, and playback/download capability on every result; discovery never implies rights or availability.
- Keep personalization local-first where practical and honor privacy settings and opt-in requirements.
- Do not extract YouTube audio, create unauthorized offline copies, or bypass player restrictions.

## 6. Local music library

Confirmed organization direction: Advanced.

The library should provide:
- Traditional sections: Songs, Albums, Artists, Playlists, and Favorites.
- Automatic smart collections, including mood, genre, recently played, and frequently played where data is available.
- Custom folders.
- User-defined tags.
- Smart playlists based on user-configurable rules.
- Powerful filtering and sorting.
- Import audio using Android-supported file access.
- Support common formats such as MP3, FLAC, M4A/AAC, WAV, and other formats supported by the playback engine.
- Browse tracks and available metadata.
- Create and edit playlists.
- Mark favorites.
- Retain library organization and metadata locally.
- Continue browsing imported music without an internet connection.

Mood and genre classifications may be inferred when source metadata is absent; inferred labels should be distinguishable and editable. Smart collections organize tracks but must not silently delete or alter source files.

## 7. Downloads

MUSE should support offline downloads from sources that explicitly permit downloading and from user-selected local/imported files where copying is permitted.

Expected download-manager capabilities:
- Individual track and playlist queues where permitted.
- Progress, pause/resume, retry, and clear failure states.
- Quality selection where the source supports it.
- File size, quality, source, and download status details.
- Duplicate detection.
- Download history.
- Playlist-level outcome report: completed, already available, uncertain match, unavailable, or not permitted.
- Storage limits and warnings.
- Protection for completed downloads.

MUSE must not provide an unauthorized YouTube audio-download workflow.

## 8. Playback

- One consistent Now Playing experience.
- Track artwork and metadata where available.
- Queue management.
- Favorites.
- Progress and supported shuffle/repeat controls.
- Android media notification and system controls where supported.
- Audio focus and interruption handling for native playback.
- Playback behavior appropriate to the source's rules.

## 9. Background and device integration

For supported local or licensed audio:
- Background playback service.
- Lock-screen and notification controls.
- Bluetooth and wired headset media controls.
- Audio focus handling.
- Recovery from ordinary interruptions.

Streaming integrations must follow their own playback rules. YouTube playback must use the official permitted player experience; MUSE will not hide the player or bypass background restrictions.

Connectivity scope (Option C):
- Support standard Android audio output/routing and Bluetooth or wired headset media controls where supported.
- Investigate Android Auto integration for eligible media experiences, subject to current Android for Cars policies, app-category eligibility, and UX requirements.
- Consider casting, smart speakers, and external receivers only through documented, authorized APIs/protocols and supported devices.
- Treat remote multi-device control and playback handoff as conditional on a supported receiver/session architecture, not a universal promise.
- Handle route changes, disconnects, audio focus, and unsupported controls gracefully; preserve provider-specific playback restrictions.
- Never intercept protected streams, emulate unauthorized receivers, or bypass provider playback rules.

## 10. Accounts, privacy, and cost

Current direction:
- MUSE is intended to be free for personal use, with no mandatory MUSE subscription or paid MUSE account.
- Third-party services, API access, licensed content, and provider offline features may still have separate costs or restrictions; do not promise that all music access is free.
- No mandatory MUSE account.
- No MUSE subscription requirement.
- No MUSE backend required for the personal local library in the initial design.
- Keep personal library data on-device by default.
- Any external API keys or provider credentials must be handled securely and must never be committed to this public repository.

## 11. Reliability and safety

- Never silently delete completed downloads, imported music, playlists, or favorites.
- Ask before removing protected user content.
- Do not mislabel audio quality or upsample and claim it is lossless.
- Show unavailable or restricted content clearly.
- Avoid unnecessary background network and battery use.
- Keep source attribution and provenance visible where practical.


## 12. Mini-player

When playback is active and the user is browsing other MUSE destinations, show a compact expandable mini-player bar above bottom navigation.

- Show essential track identity (such as artwork, title, and artist/source where available).
- Provide basic playback controls only when supported by the active source.
- Swiping up or tapping the mini-player opens the full Now Playing screen.
- Keep it visually and behaviorally consistent across Home, Search, Library, and Downloads.
- Do not imply controls or playback capabilities that the active source does not support.


## 13. Now Playing screen

Confirmed direction: Hybrid.

- Give album/track artwork a prominent, large presentation.
- Use artwork-inspired dynamic colors where practical while maintaining readable contrast.
- Keep playback controls clean, clear, and accessible.
- Provide expandable Lyrics and Queue sections.
- Show lyrics only when available through a permitted source/integration; clearly indicate when unavailable and do not fabricate lyrics or bypass restrictions.
- Show queue and playback controls only to the extent supported by the active source.
- Respect Android accessibility settings and reduced-motion preferences.


### Lyrics experience

Confirmed direction: Both (Option C).

- Show synchronized line-by-line lyrics by default when permitted timestamped lyrics are available.
- Offer an optional karaoke-style mode with highlighting and automatic scrolling when the lyrics provider supplies sufficiently granular timing and permits it.
- If only unsynchronized lyrics are available, display them plainly without implying timing accuracy.
- Clearly handle unavailable lyrics.
- Do not fabricate lyrics, scrape restricted sources, or bypass provider limitations.
- Communicate availability and synchronization precision according to the actual provider data.


### Queue experience

Confirmed direction: Both (Option C).

- Provide a simple queue view showing the current track and upcoming tracks.
- Provide an expanded queue with reorder, remove, and add-track actions where supported.
- Allow saving the current queue as a playlist where the active source and playlist model permit it.
- Clearly communicate source restrictions and never show unsupported queue actions as available.


### Playlist experience

Confirmed direction: Both (Option C).

- Support creating, renaming, and deleting playlists.
- Support adding tracks to and removing tracks from playlists.
- Support custom playlist covers and descriptions.
- Support playlist sorting and organization into folders.
- Support smart playlists based on user-configurable rules.
- Treat collaborative playlists as optional and conditional on a suitable authorized service/backend, synchronization, and privacy controls.
- Deleting a playlist must not silently delete the underlying audio files or other protected library content.


### Search experience

Confirmed direction: Both (Option C).

- Provide simple search for songs, artists, albums, and playlists.
- Provide optional advanced filters, including source, genre, duration, and other available metadata.
- Support search history and suggestions.
- Include typo-tolerant matching where practical.
- Clearly identify the source of each result and distinguish metadata discovery from actual playback/offline availability.
- Search only through authorized source interfaces and respect provider terms, quotas, and capability limits.


### Music recommendations

Confirmed direction: Both (Option C).

- Provide basic recommendations such as recently/frequently played and similar tracks or artists where metadata supports them.
- Offer optional personalized/AI-assisted discovery, potentially including listening-pattern insights, mood-aware discovery, artist exploration, and generated mixes where technically feasible.
- Prefer on-device/local-first personalization using the user's library and listening history.
- Do not transmit listening history to external services without clear user choice and disclosure.
- Distinguish inferred mood/genre labels and recommendations from verified source metadata; allow users to correct or ignore inferred labels.
- Never imply a recommendation is available to play or download unless the relevant source permits it.


### Equalizer and audio effects

Confirmed direction: Both (Option C).

- Provide easy-to-use sound presets and basic controls.
- Provide advanced controls where supported, including a multi-band equalizer, preamp, bass enhancement, reverb, virtualizer, limiter, and custom profiles.
- Allow users to save, select, reset, and disable profiles.
- Make effect availability dependent on the active playback source, Android version, device, and audio engine.
- Clearly indicate when an effect is unavailable; do not claim processing is system-wide unless it actually is.
- Prevent avoidable clipping and use conservative gain defaults; provide a neutral/off mode.


## 14. Spotify-benchmarked feature backlog

MUSE will use the [Spotify Feature Benchmark](SPOTIFY_FEATURE_BENCHMARK.md) as an expanded product backlog. The intended feature families are:

- **Playback polish:** sleep timer, gapless local playback, crossfade for compatible local playback, loudness normalization where supported, smart shuffle, and queue restore.
- **Discovery:** personalized daily/weekly mixes, new-release tracking for followed artists, artist/song radio, prompted playlists, and optional AI DJ.
- **Curation/social:** collaborative playlists, Blend-style shared taste playlists, share cards/links, and later Jam-style synchronized listening.
- **Artist and track knowledge:** artist pages, follow artists, credits, permitted lyrics, SongDNA-style relationships, and sourced About-the-song context.
- **Insights:** weekly listening snapshots, personal listening statistics, and an annual recap based on the history MUSE actually observed.
- **Optional media expansion:** music videos, podcasts, and audiobooks only through authorized players/catalogs or user-owned files.
- **Device integration:** supported Android audio routes and casting; remote multi-device control only if a real, secure, supported receiver/session architecture is available.

These are product targets with staged priorities, not a promise that every Spotify feature can be reproduced or that every source supports every control. Backend-, licensing-, catalog-, or provider-dependent capabilities are later/optional. Local-first privacy, accurate source attribution, no DRM/YouTube extraction bypass, and no mandatory MUSE subscription remain requirements. See D-029.


### Audio visualizer

Confirmed direction: Both (Option C).

- Provide a lightweight waveform and spectrum-bar visualizer.
- Offer an optional advanced visualizer studio with animated particles, waves, circular visualizations, and customizable styles where supported.
- Make visualizer rendering optional, battery-conscious, and disableable.
- Respect reduced-motion and accessibility preferences; provide a static or low-power fallback.
- Use only audio/visualization data exposed by the active playback path and permitted by its source. Do not inspect protected streams or claim unsupported provider compatibility.


### Notifications

Confirmed direction: Both (Option C).

- Provide essential permitted notifications for download progress, completion, failures, and important app/service status.
- Offer optional advanced notifications for followed-artist releases, personalized discovery, listening reminders, and relevant library updates where supported.
- Provide per-category preferences, global disable, and quiet hours or scheduling where practical.
- Prevent duplicate or excessive notifications and avoid misleading users about playback/download availability.
- Respect Android notification permission, notification channels, privacy choices, and source/provider limitations.


### Privacy and security

Confirmed direction: Both (Option C).

- Provide clear baseline privacy settings and optional app lock.
- Support biometric authentication where available, with secure device-credential fallback.
- Provide private listening mode that excludes sessions from ordinary listening history and personalization by default.
- Allow selected playlists/collections to be hidden from normal app surfaces; clearly explain that hiding is not encryption.
- Evaluate encryption for sensitive local data and use Android Keystore-backed key management where appropriate.
- Keep personal library and listening history local by default; minimize collection and require explicit informed opt-in before external services receive listening history or personal library data.
- Provide user controls for history and privacy preferences.
- Never hard-code secrets or encryption keys, and never commit credentials to the public repository.
- Describe app-lock and encryption limitations accurately; do not claim protection against a compromised/rooted device or all forensic access.


### Backup, restore, and synchronization

Confirmed direction: Both (Option C).

- Support user-initiated local backup/export and restore/import.
- Offer optional scheduled cloud backup and synchronization when a supported provider/backend is available; cloud use must not be required for core personal use.
- Let users select backup scope: playlists, library metadata, tags, folders, favorites, settings, listening history, and optionally eligible local audio files.
- Clearly display destination, backup size, progress, last successful backup, and actionable errors.
- Protect backups containing personal data with appropriate encryption and secure key handling.
- Preview restore contents and conflicts; offer safe merge/replace behavior where possible.
- Never silently overwrite newer user data or delete existing downloads/imported files during restore.
- Make cloud sync opt-in and easy to disable; disclose provider privacy terms, quotas, and potential costs.


### Offline experience

Confirmed direction: Both (Option C).

- Play local/imported audio and completed downloads that are available and authorized for offline playback.
- Support offline browsing of cached library metadata, permitted artwork, playlists, favorites, folders, tags, and listening history.
- Provide local/offline search over available cached data; clearly distinguish local results from online-only results.
- Show clear offline/online availability states and identify stale metadata or content requiring provider validation.
- Pause or queue downloads and cloud synchronization while offline; resume according to connectivity and user preferences.
- Do not promise offline playback for YouTube or any provider content unless officially supported and permitted.
- Cache eviction must never silently remove completed audio downloads or user-imported music.


### Audio customization and effects

Confirmed direction: Both (Option C).

- Provide an accessible basic equalizer with presets and simple supported adjustments.
- Offer an advanced sound studio with multi-band EQ, preamp, custom profiles, and optional supported effects such as bass boost, reverb, virtualizer, or limiter.
- Detect or otherwise accurately represent device, audio-session, and playback-engine capabilities; effects must be source-aware.
- Provide neutral/off, reset, and safe gain controls; prevent or mitigate clipping where feasible.
- Save and switch user profiles where supported.
- Explain when an effect is unavailable, overridden by system/vendor processing, or unsupported by the current playback source.
- Never claim universal/global processing and never process protected streams outside their permitted playback path.


### Smart listening and playback features

Confirmed direction: Both (Option C).

- Provide a sleep timer with useful stop-after options.
- Support gapless playback for compatible audio paths.
- Offer crossfade, smart shuffle, and loudness normalization when supported by the active playback engine/source.
- Offer playback-speed adjustment only where the source and playback path permit it.
- Provide listening statistics such as listening time, top tracks/artists, and trends based on available history.
- Respect provider-managed queue/playback restrictions and clearly identify unavailable features.
- Keep statistics local by default and exclude private listening sessions from normal statistics by default.
- Require clear opt-in before sharing listening history or using external services for statistical/personalization processing.
- Preserve safe gain behavior and user control over optional playback processing.


## Personalization and AI-assisted discovery

Confirmed direction: Both (Option C).

- Provide basic recommendations by default using favorites, recent/frequent listening, playback history, and available track/artist metadata.
- Offer optional advanced AI-assisted features such as mood-aware discovery, smart/generated mixes, taste analysis, artist exploration, and natural-language music discovery where technically feasible.
- Make advanced AI personalization independently optional and disableable; core library and playback must remain useful without it.
- Prefer on-device/local-first processing. Do not transmit listening history or personal library information to external AI/cloud services without clear, informed user opt-in and disclosure of what is sent and why.
- Distinguish inferred moods, taste signals, and generated recommendations from verified provider metadata; allow users to correct or ignore inferred signals where practical.
- Recommendations must preserve source identity and must not imply that a track is playable, available in a catalog, or downloadable unless the source permits it.
