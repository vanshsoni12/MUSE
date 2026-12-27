# MUSE — Product Decisions

This document records decisions explicitly made during product discussion. New proposals must not be treated as confirmed until the user chooses them.

## Confirmed decisions

### D-001 — Platform
**Decision:** Android.

### D-002 — Purpose
**Decision:** Personal use.

### D-003 — Discovery source
**Decision:** YouTube.

**Constraint:** YouTube is a discovery and official-player source, not permission to extract or download its audio.

### D-004 — Download scope
**Decision:** The user wants all available offline-download options, within the permissions and capabilities of each source.

This includes permitted provider downloads and user-imported/local audio. It does not authorize bypassing provider restrictions.

### D-005 — Smart matching
**Decision:** When a YouTube-discovered song is found, MUSE should look for an equivalent in other authorized music sources and the local library.

Matching should consider title, artist, album, duration, and version. A wrong remix/live/acoustic version should not be treated as an exact match.

### D-006 — Download behavior
**Decision:** Hybrid.
- Automatically download high-confidence matches when the source explicitly permits it.
- Ask the user about uncertain matches or versions.
- Skip unavailable or unauthorized content and explain why.

### D-007 — Player experience
**Decision:** Option C — hybrid unified experience.
- One consistent MUSE player interface.
- Correct playback engine for each source.
- Official permitted YouTube player for YouTube content.
- Native Android playback for local, imported, and properly licensed downloaded audio.
- Other streaming integrations only as their provider permits.

### D-008 — Background playback
**Decision:** Option 3 — source-dependent smart behavior.
- Local files and permitted downloaded/licensed music may continue in the background.
- Other streaming sources operate only as their provider permits.
- YouTube playback remains subject to official player restrictions.
- No hidden audio-only playback or circumvention.

### D-009 — Audio quality
**Decision:** Adaptive.
- Consider source quality, network, storage, and user preference.
- Prefer higher quality when source, network, and storage allow.
- Use efficient quality when conditions are limited.
- Offer manual override where the source supports it.
- Never upsample or falsely label low-quality audio as lossless.

Proposed settings: Adaptive (default), Storage Saver, Balanced, High Quality, and Lossless (only when actually available).

### D-010 — Storage management
**Decision:** Option C — Advanced.
- Monitor storage and library size.
- Download limits and storage warnings.
- Duplicate detection.
- Safe cleanup of temporary or incomplete files.
- Download details including file size, quality, source, and status.
- Protect completed downloads.
- Manual cleanup.
- Never silently delete completed downloads, imported music, playlists, or favorites; ask first.

### D-011 — Library organization
**Decision:** Option C — Advanced.

MUSE will include:
- Traditional library sections: Songs, Albums, Artists, Playlists, and Favorites.
- Automatic smart collections, including mood, genre, recently played, and frequently played where metadata and listening history make them available.
- Custom folders.
- User-defined tags.
- Smart playlists with user-configurable rules.
- Powerful filtering and sorting.

Automatic mood/genre classification must be presented as inferred metadata when it is not supplied reliably by a source. Users should be able to correct or ignore classifications. Smart playlists should not silently remove or delete their underlying tracks.

## Further decisions and open items

### D-012 — Android compatibility
**Decision:** MUSE should support the widest practical range of Android versions and devices, rather than choosing a narrow modern-only baseline.

The exact minimum Android version remains a technical validation item. Before implementation, audit the required Android APIs, libraries, media features, and security support; choose the oldest feasible version and provide version-aware fallbacks where possible. Do not promise compatibility with literally every Android release or device.

### D-013 — Visual direction, theme, and free personal-use model
**Decision:** Spotify-inspired visual and interaction direction, with MUSE intended to be free for the user's personal use.

**Theme:** Adaptive. Follow the Android system light/dark theme by default, with a manual setting to choose System, Dark, or Light.

The design may take inspiration from familiar music-app patterns such as a dark premium interface, personalized Home, prominent search, rich playlists and artwork, library navigation, and a polished Now Playing screen. MUSE must retain its own identity and must not copy Spotify branding, assets, or proprietary UI artwork.

**Cost boundary:** No mandatory MUSE subscription or paid MUSE account is intended. This does not guarantee that third-party music services, API access, licensed content, or offline features are free. Source-specific terms and permissions still apply.

### D-014 — Home screen layout
**Decision:** Hybrid Home combining personalized discovery with quick access to the user's own music.

The Home should include recently played, Continue Listening, personalized recommendations/collections where data is available, discovery and playlist surfaces, plus prominent shortcuts to the user's library, favorites, and playlists. Recommendations must not overwhelm or hide the user's own collection.

### D-015 — Supported authorized download providers
**Status:** Not decided.

### D-016 — YouTube integration approach
**Status:** Needs technical and policy verification before implementation.

### D-017 — Storage defaults
**Status:** Not decided.

### D-018 — Backup and restore
**Status:** Superseded by D-033.

### D-019 — App name and branding
**Status:** Working name. MUSE is the project name for now.

### D-020 — Bottom navigation
**Decision:** Option C — Home | Search | Library | Downloads.

Settings will be accessed from within the Library experience rather than occupying a bottom-navigation destination. The navigation should keep the primary music destinations immediately reachable while giving downloads a dedicated, visible destination.

## Change control

When a decision changes, update this document and the related requirement/architecture documents. Preserve the reason for a change when known.


### D-021 — Mini-player behavior
**Decision:** Option C — expandable mini-player bar.

When audio is playing and the user navigates elsewhere in MUSE, show a compact persistent mini-player above the bottom navigation. It should expose essential at-a-glance track information and basic playback controls where the active source supports them. Swiping up (and an accessible tap interaction) opens the full Now Playing screen. The mini-player must respect source-specific playback capabilities and must not imply unsupported controls.


### D-022 — Now Playing screen layout
**Decision:** Option C — Hybrid.

The full Now Playing screen combines large artwork, dynamic colors inspired by the artwork, clean playback controls, and expandable Lyrics and Queue sections. Lyrics are shown only when available and permitted; unavailable lyrics must not be fabricated or obtained through restricted means. Queue and playback controls reflect the active source's actual capabilities. The design should preserve readable contrast, accessibility, and reduced-motion preferences.


### D-023 — Lyrics experience
**Decision:** Option C — Both.
- Synchronized line-by-line lyrics are the default when permitted timestamped lyrics are available.
- Optional karaoke-style highlighting and auto-scrolling are available when the provider supplies sufficiently granular timing and permits the presentation.
- Plain lyrics remain plain when timestamps are unavailable.
- Never fabricate lyrics or bypass source restrictions; availability and synchronization precision depend on the provider.


### D-024 — Queue experience
**Decision:** Option C — Both.
- The default queue is simple and easy to scan, showing the current and upcoming tracks.
- An advanced/expanded queue provides reorder, remove, add, and save-as-playlist actions where supported.
- Queue controls and playlist actions must reflect the active source's capabilities and restrictions.


### D-025 — Playlist experience
**Decision:** Option C — Both.
- Keep core playlist creation and editing simple: create, rename, delete, add tracks, and remove tracks.
- Provide advanced organization and customization: custom covers, descriptions, sorting, folders, and smart playlists.
- Treat collaborative playlists as an optional capability only if a suitable provider/backend, synchronization model, privacy controls, and applicable permissions are established. Do not imply collaboration works offline or without supporting infrastructure.
- Playlist operations must preserve user control and must not silently delete underlying audio files.


### D-026 — Search experience
**Decision:** Option C — Both.
- Keep the default search experience simple and fast for songs, artists, albums, and playlists.
- Provide advanced search tools when needed: filters, search history, suggestions, typo tolerance, and filters by source, genre, duration, and other metadata when available.
- Search across sources only where their APIs and terms permit; distinguish results by source and availability.
- Do not imply that a search result is playable or downloadable unless the source actually supports that capability.


### D-027 — Music recommendations
**Decision:** Option C — Both.
- Provide straightforward recommendations such as recently played, frequently played, and similar tracks/artists where metadata supports them.
- Add optional personalized/AI-assisted discovery, such as listening-pattern insights, mood-aware discovery, artist exploration, and generated mixes where technically feasible.
- Prefer on-device/local-first personalization using the user's library and listening history; do not send listening history to external services without clear user choice and disclosure.
- Make inferred moods, genres, and recommendations explainable where practical, editable/ignorable, and clearly distinguishable from source-provided metadata.
- Recommendations must not fabricate catalog availability, playback rights, or download permissions.


### D-028 — Equalizer and audio effects
**Decision:** Option C — Both.
- Provide simple sound controls and presets for everyday use.
- Provide an advanced audio section with a multi-band equalizer, preamp, custom profiles, and additional effects such as bass enhancement, reverb, virtualizer, and limiter where supported.
- Expose only effects supported by the active playback path, Android version, device, and audio engine; do not imply global processing if the app cannot apply it to that source.
- Avoid clipping and unsafe gain defaults; make processing state and limitations clear.
- Preserve a neutral/off option and allow users to save and restore their own profiles.


### D-029 — Spotify feature benchmark
**Decision:** Use Spotify's publicly documented feature set as a product benchmark and add equivalent MUSE experiences to the planning backlog, subject to MUSE's personal-use/local-first goals, technical feasibility, source permissions, and privacy boundaries.

The benchmark includes playback polish (sleep timer, gapless, crossfade, normalization, smart shuffle), deeper discovery (daily/weekly mixes, new-release tracking, prompted playlists, optional AI DJ), advanced curation and social listening (collaborative playlists, Blend-style mixes, Jam-style sessions), artist/track knowledge (credits, SongDNA-style connections and song context), listening statistics/annual recap, and optional video/podcast/audiobook expansions. Features requiring a backend, licensed catalog, provider API, or supported receiver are later/conditional milestones—not assumed available in the first release. See [Spotify Feature Benchmark](SPOTIFY_FEATURE_BENCHMARK.md).

**Boundaries:** No copying Spotify branding/assets, no unauthorized catalog access or DRM circumvention, no unofficial YouTube extraction or hidden playback, no fabricated metadata/lyrics/credits, and no external sharing of personal listening data without explicit opt-in. MUSE remains free for personal-use core functionality; third-party costs/limits may still apply.


### D-030 — Audio visualizer
**Decision:** Option C — Both.
- Provide a basic waveform and spectrum-bar visualizer for lightweight everyday use.
- Provide an optional advanced visualizer studio with animated particles, waves, circular visualizations, and customizable styles where technically supported.
- Keep visualizer rendering optional and battery-conscious; respect Android reduced-motion/accessibility preferences and provide a static/disabled fallback.
- Visualizer input depends on the active playback engine, source permissions, and device capabilities. Do not imply access to protected streams or unsupported provider audio.


### D-031 — Notifications
**Decision:** Option C — Both essential and advanced notifications, with user control.
- Essential notifications include permitted download progress/completion/failure and relevant app/service status.
- Optional advanced notifications may include followed-artist release alerts, personalized discovery suggestions, listening reminders, and other useful library updates where data and permissions allow.
- Provide per-category controls, quiet hours or notification scheduling where practical, and a global disable option.
- Avoid spam, duplicate alerts, misleading availability claims, and unnecessary collection or transmission of listening data. Notifications must respect Android notification permission and channel behavior.


### D-032 — Privacy and security
**Decision:** Option C — practical baseline protection plus advanced, user-configurable privacy controls.
- Provide clear privacy settings and an optional app lock; support biometric authentication where available, with secure device-credential fallback.
- Offer private listening mode that does not add sessions to ordinary listening history or use them for personalization, unless the user explicitly chooses otherwise.
- Allow users to hide selected playlists/collections from ordinary app surfaces; hiding is a presentation/privacy convenience, not encryption or protection against device-level access.
- Evaluate encryption for sensitive local data and database-at-rest protection. Use Android Keystore-backed key management where appropriate; never hard-code encryption keys or store secrets in the public repository.
- Minimize data collection, keep library/history local by default, explain any external data transfer, and require explicit opt-in for cloud-assisted processing that sends personal listening data.
- Provide clear controls for history management and app-lock behavior. Do not claim the app lock protects files against a rooted/compromised device or forensic access.


### D-033 — Backup and restore
**Decision:** Option C — both manual local backup/restore and optional cloud backup/synchronization.
- Provide user-initiated backup export and restore/import for the MUSE library and supported app data.
- Offer optional scheduled cloud backup and synchronization only when a supported provider/backend is configured; it must not be required to use MUSE.
- Make backup scope clear: playlists, metadata, tags, folders, favorites, settings and listening history where selected. Audio files are included only when the user chooses and the destination has sufficient space and source/file permissions allow it.
- Provide backup status, last successful backup, destination, size, progress, and actionable failure messages.
- Protect backups containing personal data with encryption and secure key handling; never embed credentials or encryption keys in the app or public repository.
- Restore must preview contents and conflicts, avoid silently overwriting newer data, and never silently delete existing downloads or imported audio. Offer merge/replace choices where safe and explain limitations.
- Cloud sync is opt-in, transparent, and independently disableable. Explain that third-party storage/provider costs, quotas, and privacy terms may apply.


### D-034 — Offline experience
**Decision:** Option C — basic offline playback plus an advanced offline library experience.
- Allow playback of local/imported audio and completed downloads that remain available and are permitted for offline use.
- Provide an offline-first library with cached metadata, artwork where permitted, playlists, favorites, folders, tags, and listening history.
- Support browsing and filtering the locally available library without a network connection. Offline search should search cached/local data and clearly distinguish unavailable online results.
- Keep queued downloads and cloud sync in a waiting state while offline; resume only when connectivity and user settings allow.
- Clearly mark online-only tracks, unavailable content, stale metadata, and items whose provider requires a connection or periodic validation.
- Do not imply that YouTube or other online-only streams can be played offline unless the provider's official service explicitly permits it.
- Avoid destructive cache cleanup: cached metadata/artwork may be evicted according to user settings, but never silently delete completed audio downloads or imported music.


### D-035 — Audio customization and effects
**Extends:** D-028.
**Decision:** Option C — simple sound controls by default, with an optional advanced sound studio.
- Provide a straightforward equalizer experience with useful presets and easy bass/treble or supported adjustment controls.
- Offer an advanced studio with multi-band EQ, preamp, custom profiles, and additional effects (such as bass boost, reverb, virtualizer, or limiter) only when the Android device, audio session, and playback engine support them.
- Keep effects capability-aware and source-aware; never imply that effects apply globally to every provider or playback path.
- Provide a neutral/off option, safe gain handling, clipping protection where feasible, and reset-to-default controls.
- Allow users to save and switch profiles where supported.
- Respect device/vendor audio processing, avoid stacking conflicting effects, and explain when a requested effect is unavailable or controlled by the system.
- Do not process protected streams outside their permitted playback path.


### D-036 — Smart listening experience
**Decision:** Option C — core listening conveniences plus advanced playback intelligence and statistics.
- Include a sleep timer with practical stop-after options; ensure it behaves safely when playback source capabilities differ.
- Support gapless playback for compatible local audio/playback paths.
- Offer crossfade where the active engine/source supports it, with a clear off/default state.
- Provide smart shuffle and queue-aware playback where the source permits queue control; do not imply control over provider-managed playback when unavailable.
- Offer loudness normalization where supported, with user control and safe gain behavior.
- Offer playback-speed controls only for sources and engines that permit speed changes.
- Provide listening statistics such as listening time, top tracks/artists, and trends using local history by default; private listening sessions are excluded by default.
- Keep advanced features optional and discoverable, preserve source restrictions, and accurately label unsupported capabilities.
- Any future personalized/statistical cloud processing requires clear opt-in; do not transmit listening history externally by default.

### D-037 — Device connectivity and external playback
**Decision:** Option C — both basic Android audio connectivity and advanced integrations where officially supported.
- Support standard Android audio routing and Bluetooth/wired headset controls for compatible playback paths, including play/pause, next/previous, and metadata where the device and source expose them.
- Investigate Android Auto/media-browsing integration for eligible local and authorized media, subject to Android for Cars requirements, app-category eligibility, UX restrictions, and technical validation.
- Consider casting and supported smart-speaker/receiver integrations only through documented, authorized protocols or provider SDKs.
- Keep remote multi-device control and handoff conditional on a real supported receiver/session architecture; do not imply generic control of arbitrary devices.
- Respect source playback restrictions, audio focus, route changes, connection loss, privacy, and device capabilities. Clearly indicate unsupported routes or controls.
- Do not implement unauthorized receiver emulation, protected-stream interception, or playback-policy circumvention.

### D-038 — Music discovery experience
**Decision:** Option C — simple discovery by default, with advanced multi-source exploration.
- Provide a fast, approachable default search/discovery experience centered on songs, artists, albums, and playlists.
- Add advanced exploration across YouTube discovery, the user's local library, and other authorized music providers when their official interfaces and terms permit it.
- Support useful filters and discovery surfaces such as source, genre, duration, artist, album, new releases, and related music only when reliable metadata and provider capabilities are available.
- Preserve source identity, attribution, availability, and playback/download permissions on every result; a discovery result is not automatically playable or downloadable.
- Keep recommendations and exploration explainable where practical, local-first where possible, and consistent with the user's privacy choices.
- YouTube remains subject to official player/API rules; discovery does not authorize extraction, offline copying, or restriction bypass.


### D-039 — Personalization experience
**Decision:** Option C — both basic personalization and optional advanced AI-assisted personalization.

- Provide useful basic recommendations by default using favorites, recent/frequent listening, listening history, and available track/artist metadata.
- Offer optional advanced personalization, including mood-aware discovery, smart/generated mixes, taste analysis, artist exploration, and natural-language music discovery where technically feasible.
- Keep personalization local-first and on-device where practical; advanced AI features must be independently optional and disableable.
- Do not transmit listening history or personal library information to external AI/cloud services without clear, informed user opt-in and disclosure.
- Make inferred moods, tastes, and recommendations distinguishable from verified source metadata; provide correction/ignore controls where practical.
- Recommendations must retain source identity and must not imply playback, catalog, or download availability that a provider does not grant.


### D-040 — V1 scope and implementation approval
**Decision:** Build the local-file player described in [V1 scope](V1_SCOPE.md). Other features wait until v1 is stable.
