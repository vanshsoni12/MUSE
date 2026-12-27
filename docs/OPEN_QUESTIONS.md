# MUSE — Open Questions

Only unresolved decisions belong here. Do not treat proposals as confirmed requirements.

## Resolved decisions

### OQ-001 — Library organization
**Status:** Resolved — user selected C (Advanced).

MUSE will include traditional library sections, automatic smart collections, custom folders, user-defined tags, smart playlists, and powerful filtering. See D-011 in [Product Decisions](../PRODUCT_DECISIONS.md).

## OQ-002 — Minimum Android version

**Status:** Direction resolved; exact technical floor pending validation.

The user wants the widest practical Android compatibility. Before implementation, validate the oldest feasible Android version against required APIs, dependencies, media capabilities, and security support. Use version-aware fallbacks where practical; do not claim support for literally every Android release or device. See D-012 in [Product Decisions](../PRODUCT_DECISIONS.md).

## OQ-003 — Visual direction

**Status:** Direction resolved; detailed design system pending.

User wants a Spotify-inspired music-app experience, while keeping MUSE's own identity. MUSE is intended to be free for personal use, with no mandatory MUSE subscription or paid MUSE account. Third-party services, APIs, and licensed content may still have their own costs and restrictions. Theme behavior is resolved: follow the Android system by default, with a manual System/Dark/Light override. Detailed colors, typography, artwork treatment, and density remain to be designed. See D-013 in [Product Decisions](../PRODUCT_DECISIONS.md).

## OQ-004 — Home screen layout

**Status:** Resolved — Hybrid.

Combine personalized discovery and recommendations with recently played, Continue Listening, and prominent shortcuts to the user's own library, favorites, and playlists. Keep recommendations from overwhelming the user's collection. See D-014 in [Product Decisions](../PRODUCT_DECISIONS.md).

## OQ-005 — Supported authorized download providers

**Status:** Not decided.

Identify providers that explicitly permit the intended offline-download integration. Do not promise downloads until their current terms and technical capabilities have been verified.

## OQ-006 — YouTube integration approach

**Status:** Needs technical and policy verification before implementation.

Confirm the currently supported official player integration, API access, quota, and platform requirements.

## OQ-007 — Storage defaults

**Status:** Not decided.

Set default download limits, warning thresholds, and storage-location behavior.

## OQ-008 — Backup and restore

**Status:** Not decided.

Decide whether playlists, tags, preferences, and library metadata should have an export/import option. Any backup must preserve the user's control over personal data.

## OQ-009 — App name and branding

**Status:** Working name.

MUSE is the project name for now. Final package identity, icon, and branding can be decided later.

## OQ-010 — Bottom navigation

**Status:** Resolved — Option C.

Bottom navigation destinations: Home, Search, Library, and Downloads. Settings will be accessed from within Library rather than as a bottom-navigation destination. See D-020 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-011 — Mini-player behavior

**Status:** Resolved — Option C.

Show an expandable mini-player bar above bottom navigation while playback is active. Swiping up or tapping it opens the full Now Playing screen. Display and controls must reflect the active source's actual capabilities. See D-021 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-012 — Now Playing screen layout

**Status:** Resolved — Option C (Hybrid).

Use large artwork, artwork-inspired dynamic colors, clean controls, and expandable Lyrics and Queue sections. Show lyrics only when available and permitted; reflect source-specific capabilities and preserve accessibility/readability. See D-022 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-013 — Lyrics presentation

**Status:** Resolved — Option C (Both).

Use synchronized line-by-line lyrics by default when permitted timestamps are available, with optional karaoke-style highlighting/auto-scrolling when the provider supplies sufficiently granular timing. Plain lyrics must not be presented as synchronized. Availability and precision depend on provider capabilities; no fabrication or restriction bypass. See D-023 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-014 — Queue experience

**Status:** Resolved — Option C (Both).

Provide a simple default queue and an advanced expanded view with reorder, remove, add, and save-as-playlist actions where supported. The active source's queue capabilities and restrictions determine which controls are available. See D-024 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-015 — Playlist experience

**Status:** Resolved — Option C (Both).

Support simple playlist creation/editing and advanced customization/organization, including covers, descriptions, sorting, folders, and smart playlists. Collaborative playlists remain conditional on a suitable backend/provider, synchronization, privacy, and permissions; they are not assumed to work offline. See D-025 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-016 — Search experience

**Status:** Resolved — Option C (Both).

Provide simple default search for songs, artists, albums, and playlists, with optional advanced filters, history, suggestions, typo tolerance, and metadata-based filters where available. Source integrations must expose only permitted search and playback/download capabilities. See D-026 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-017 — Music recommendations

**Status:** Resolved — Option C (Both).

Provide basic recommendations and optional personalized/AI-assisted discovery. Prefer local-first processing of library and listening history; external sharing requires clear user choice and disclosure. Inferred labels must be distinguishable from source metadata and recommendations must respect source availability/permissions. See D-027 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-018 — Equalizer and audio effects

**Status:** Resolved — Option C (Both).

Provide simple controls/presets plus an advanced audio section with multi-band EQ, preamp, custom profiles, and supported effects. Availability depends on the playback source, Android version, device, and audio engine; do not claim unsupported system-wide processing. Use safe gain behavior and provide a neutral/off option. See D-028 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-019 — Spotify-benchmarked feature prioritization

**Status:** Feature families accepted into the planning backlog; detailed release ordering and technical feasibility remain to be validated.

The benchmark is recorded in [Spotify Feature Benchmark](../SPOTIFY_FEATURE_BENCHMARK.md). Core candidates include sleep timer, gapless/crossfade for compatible local playback, normalization, smart shuffle, richer personalized discovery, artist follow/new-release alerts, prompted playlists, and listening insights. Backend-, catalog-, licensing-, or receiver-dependent items (AI DJ voice, Blend, Jam, social messaging, SongDNA data, music videos, podcasts/audiobooks, and remote device control) remain later/optional. No implementation has been authorized.


## OQ-020 — Audio visualizer

**Status:** Resolved — user selected C (Both).

MUSE will provide a lightweight waveform/spectrum-bar visualizer by default and an optional advanced visualizer studio with customizable animated styles where supported. Rendering must be optional, battery-conscious, and respect reduced-motion preferences. Audio-data access is source/engine/device-dependent; no protected-stream inspection or unsupported provider behavior. See D-030 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-021 — Notifications

**Status:** Resolved — user selected C (Both).

MUSE will provide essential notifications and optional advanced notifications. Categories should be individually configurable, with quiet hours/scheduling where practical and a global disable option. Notifications must be useful, non-spammy, privacy-conscious, and respect Android notification permissions and source capabilities. See D-031 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-022 — Privacy and security

**Status:** Resolved — user selected C (Both).

MUSE will provide baseline privacy settings and optional advanced controls: app lock, biometric authentication with secure fallback, private listening mode, hidden playlists/collections, and appropriately designed encryption for sensitive local data. Private sessions must not affect normal history or personalization by default. Hidden items are not equivalent to encrypted storage. Use Android Keystore-backed key management where appropriate, minimize data collection, keep personal data local by default, and require clear opt-in before external sharing/processing of listening history. Security claims must reflect realistic device and threat limitations. See D-032 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-023 — Backup and restore

**Status:** Resolved — user selected C (Both).

MUSE will support manual local backup/export and restore/import, plus optional scheduled cloud backup/synchronization when a provider/backend is available. Cloud services are not mandatory. Users can choose backup scope, including library metadata, playlists, tags, folders, favorites, settings, history, and optionally eligible local audio files. Backups containing personal data must be protected appropriately. Restore must preview conflicts and avoid silent overwrites or deletion. Third-party storage costs, quotas, and privacy terms may apply. See D-033 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-024 — Offline experience

**Status:** Resolved — user selected C (Both).

MUSE will support offline playback of eligible local/imported and completed downloaded audio, plus advanced offline library browsing using cached metadata and permitted artwork, playlists, favorites, folders, tags, history, and local search. Online-only content must be clearly identified as unavailable offline. Queued downloads and cloud sync wait for connectivity and resume according to user settings. Cache cleanup must not silently delete completed audio or imported files. YouTube and other provider restrictions remain in force. See D-034 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-025 — Audio customization and effects

**Status:** Resolved — user selected C (Both).

MUSE will provide simple equalizer presets and accessible adjustments, plus an optional advanced sound studio with multi-band EQ, preamp, custom profiles, and additional effects only where the device, audio session, and playback engine support them. Include neutral/off and reset controls, safe gain handling, and clear source/device capability messaging. Do not claim effects apply to every playback source. See D-035 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-026 — Smart listening experience

**Status:** Resolved — user selected C (Both).

MUSE will include sleep timer and gapless playback for compatible paths, plus supported advanced features such as crossfade, smart shuffle, loudness normalization, playback speed, and listening statistics. Availability depends on playback source/engine and must be communicated accurately. Statistics use local listening history by default; private listening is excluded by default. External processing/sharing requires explicit opt-in. See D-036 in [Product Decisions](../PRODUCT_DECISIONS.md).

## OQ-027 — Device connectivity and external playback

**Status:** Resolved — user selected C (Both).

MUSE will support basic Android audio routing and Bluetooth/wired headset media controls, and investigate advanced integrations such as Android Auto, casting, supported smart speakers, and external receivers where official APIs, app eligibility, provider permissions, and device capabilities allow. Remote multi-device control/handoff remains conditional on a real supported receiver/session architecture. All integrations must respect source restrictions and clearly expose capability limits. See D-037 in [Product Decisions](../PRODUCT_DECISIONS.md).

## OQ-028 — Music discovery experience

**Status:** Resolved — user selected C (Both).

MUSE will provide simple search and discovery by default, plus advanced multi-source exploration across YouTube discovery, the local library, and other authorized providers where their official interfaces and terms allow. Filters, new-release discovery, related music, and metadata-rich exploration are conditional on reliable data and provider capabilities. Every result must retain source identity and actual playback/download availability. YouTube discovery does not grant audio extraction or download rights. See D-038 in [Product Decisions](../PRODUCT_DECISIONS.md).


## OQ-029 — Personalization depth
**Status:** Resolved — user selected C (Both).

Provide basic recommendations by default using favorites, recent/frequent listening, history, and available metadata. Offer optional advanced AI-assisted personalization such as mood-aware discovery, smart mixes, taste analysis, and natural-language music discovery where feasible. Keep processing local-first where practical; external processing of listening history or personal library data requires explicit informed opt-in. Inferred signals must be distinguishable from verified metadata and recommendations must respect source availability and permissions. See D-039 in [Product Decisions](../PRODUCT_DECISIONS.md).
