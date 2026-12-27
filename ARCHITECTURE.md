# MUSE — Proposed Architecture

**Status:** Proposal only. No code has been written and no technology choices are locked until implementation planning is approved.

## Design principles

- Android-native experience with the widest practical OS-version and device compatibility.
- Spotify-inspired interaction patterns are a visual reference only; MUSE must have its own brand identity and must not reuse Spotify assets or branding.
- Theme preference defaults to the Android system setting, with a user override for System, Dark, or Light.
- Design for free personal use without a mandatory MUSE subscription; keep third-party provider costs and permissions explicit.
- Establish the exact minimum Android version through a pre-implementation compatibility audit; use version-aware APIs and fallbacks where practical.
- Local-first library and metadata.
- Clear separation between discovery, provider playback, local playback, and downloads.
- Provider-specific rules enforced at the integration boundary.
- Testable components and explicit state transitions.
- No unnecessary backend for a personal local library.

## Proposed technology stack

| Concern | Candidate |
|---|---|
| Language | Kotlin |
| UI | Jetpack Compose + Material 3 |
| App structure | MVVM with repository pattern |
| Local database | Room / SQLite |
| Preferences | DataStore |
| Local and licensed audio | AndroidX Media3 / ExoPlayer |
| YouTube discovery | YouTube Data API, subject to current API terms and quota |
| YouTube playback | Official permitted YouTube player integration |
| Images | Coil |
| Dependency injection | Hilt |
| Async/state | Kotlin Coroutines and Flow |

These are candidate technologies, not implementation commitments.

## Proposed layers

### Presentation
Compose screens, navigation, view models, player UI, download UI, and library UI.

### Domain
Use cases for search, matching, playlist management, favorites, queue management, download orchestration, storage policy, tags, folders, smart playlist rules, and library filtering.

### Data
Repositories coordinating Room, DataStore, Android media/file access, and provider integrations.

### Source integrations
Each source adapter exposes only the capabilities it is permitted to provide:
- Search/discovery.
- Metadata and artwork.
- Playback handoff or playback session.
- Download/offline capability, only if explicitly supported.
- Attribution and source status.

### Playback
A shared MUSE playback state and UI facade routes actions to the appropriate engine. It must not imply that every source supports every control.

### Download manager
A queue and state machine for permitted downloads, with retries, progress, duplicate checks, and storage policy enforcement.

## Proposed local data model

Candidate Room entities:
- Track / MediaItem: metadata, source identifier, duration, artwork reference, version information.
- Source: provider identifier and capability metadata.
- Playlist.
- PlaylistItem: ordered membership and source reference.
- Favorite.
- PlaybackHistory.
- Download: source, destination URI, status, progress, quality, size, and error.
- UserTag and TrackTag: user-defined labels and track associations.
- Folder: user-created library organization, with a defined track/folder membership model.
- SmartPlaylist: saved user-defined rules and sort/limit settings.
- SmartCollection metadata or query definitions for recently/frequently played and mood/genre groupings.

The exact schema and query strategy must be designed and tested before implementation. Inferred mood/genre labels should carry provenance and confidence where practical, and users should be able to edit or ignore them.

Avoid storing provider credentials in the database or repository.

## Proposed screens

- Home: hybrid personalized discovery plus recently played, Continue Listening, and quick library/favorites/playlist access.
- Search.
- Library, including an entry point to Settings.
- Downloads: dedicated queue and download-management destination.
- Now Playing.

The Library experience should expose traditional sections and provide entry points for smart collections, folders, tags, smart playlists, and filters without overwhelming the primary browsing flow. Settings and storage preferences are reached from within Library.

Confirmed bottom navigation: **Home | Search | Library | Downloads**. A persistent mini-player may appear when appropriate without becoming a navigation destination.

## Key architectural constraint

Do not build a generic downloader that attempts to extract media from arbitrary URLs. Each source adapter must explicitly declare and enforce its allowed capabilities. YouTube audio extraction and restriction bypass are out of scope.


## Mini-player presentation

The presentation layer should host a shared expandable mini-player above the bottom navigation while playback is active. It reflects shared playback state, displays only metadata available from the current source, and exposes only source-supported controls. Tapping it or swiping up navigates to the full Now Playing screen. The mini-player is a persistent playback surface, not a navigation destination.


## Now Playing presentation

The full Now Playing destination should compose prominent artwork, an artwork-derived dynamic color treatment where practical, accessible playback controls, and expandable Lyrics and Queue sections. Lyrics and queue data must come through permitted source capabilities. The presentation layer should handle unavailable lyrics explicitly, preserve contrast and accessibility, and render only controls supported by the active playback adapter.


## Lyrics integration

Lyrics should be handled through a provider-capability boundary, separate from playback engines. A lyrics source may expose plain text, line-level timestamps, or finer-grained word timing, subject to its permissions and terms. The domain/presentation model should represent the available synchronization granularity explicitly so the UI can select plain lyrics, synchronized line-by-line display, or karaoke-style highlighting/auto-scroll only when supported. Do not infer timestamps, fabricate missing lyrics, or bypass provider restrictions. Keep provider attribution and availability state where required.


## Queue capabilities

Represent queue-management capabilities explicitly in the playback/source adapter contract. The shared queue presentation can offer a simple current/upcoming view across sources, while advanced mutations (reorder, remove, add, save as playlist) are enabled only when supported. Keep MUSE-managed local queue state distinct from provider-managed queues where their semantics differ; do not imply that a local queue edit changes a provider queue unless the integration confirms it.


## Playlist capabilities

Keep personal playlist metadata and membership in the local data layer for offline access. Model custom covers, descriptions, sort order, folders, and smart-playlist rules separately from underlying audio files. Playlist deletion removes playlist organization/membership, not the referenced media files. Collaborative playlists are out of scope for the initial local-first design unless a suitable authorized backend/provider and synchronization, identity, conflict-resolution, and privacy model are explicitly selected.


## Search architecture

Use a unified search interface over source-specific search adapters. Each adapter declares supported query types, filters, pagination, quotas, and result capabilities. Normalize results for presentation while preserving source identity, attribution, and provider-specific identifiers. Search history and local-library indexing can remain on-device. Suggestions and typo tolerance may combine local indexing with provider-supported search, but must not imply availability or playback rights that a result does not have.


## Recommendation and personalization architecture

Keep basic recommendation inputs (local favorites, play history, recency, frequency, and available metadata) on-device by default. Design optional AI-assisted discovery behind a separable interface so it can use local heuristics/models where feasible and can be disabled independently. Any cloud-assisted processing that would transmit listening history or personal library information requires explicit user choice and clear disclosure. Store provenance for inferred mood/genre signals where practical, and ensure recommendation results retain source identity and actual availability/capability information.


## Audio effects architecture

Keep audio processing behind a capability-aware audio-effects layer associated with the active playback engine/session. The layer should report which effects and parameters are supported by the current source, device, and Android version. Persist user presets and custom profiles locally, but do not assume an effect can be applied to every provider's playback path or system-wide. Validate gain staging, clipping behavior, audio-session lifecycle, and effect cleanup when playback changes or ends. Provide a reliable bypass/neutral state.


## Audio visualizer architecture

Treat visualization as an optional presentation feature backed by a capability-aware visualization-data interface. Native/local playback may expose suitable audio-session or analysis data where supported; provider integrations expose only what their official playback path permits. Keep visualization work off critical playback paths, throttle rendering to control battery use, and support basic waveform/spectrum presentation plus optional advanced visual modes. Provide disable, low-power/static fallback, and reduced-motion handling. Never attempt to extract or inspect protected provider streams.


## Notification architecture

Use Android notification channels and a notification coordinator that receives typed events from download, library, discovery, and artist-following features. Keep notification categories independently configurable and support global disable plus quiet-hours/scheduling policy where practical. Notifications must be generated only from verified app/source events, avoid duplicate delivery, and respect Android runtime permission and channel settings. Keep personal listening data local unless the user explicitly opts into an external service that needs it.


## Privacy and security architecture

Keep privacy-sensitive library and listening-history data on-device by default. Define explicit data boundaries for optional cloud/AI integrations and require a clear opt-in before transmitting personal listening data. Use Android Keystore-backed key management for encryption keys where appropriate; assess what data requires encryption at rest and avoid custom cryptography. Implement app lock through supported device authentication APIs with a secure credential fallback, and design private listening as a distinct session policy excluded from normal history and personalization by default. Model hidden playlists as UI visibility controls, not as encrypted secrets. Avoid logging sensitive metadata, never embed credentials in the app or repository, and document realistic security limits for compromised devices.


## Backup, restore, and sync architecture

Separate backup serialization from storage destinations. Define a versioned backup manifest and export/import pipeline for library metadata, playlists, tags, folders, favorites, settings, and optionally listening history and eligible local audio files. Support local destinations first; treat cloud backup/sync as an optional adapter behind a provider interface, not a dependency of core app operation. Track backup metadata (version, timestamp, selected scope, destination and integrity status). Protect personal backup content with established encryption and Android Keystore-backed key handling where appropriate; do not invent cryptographic primitives or embed secrets. Restore should validate the manifest, preview conflicts, support safe merge/replace choices, and preserve existing user files unless the user explicitly confirms a destructive action. Cloud synchronization requires explicit opt-in, clear account/provider boundaries, conflict handling, and disclosure of provider limits and costs.


## Offline-first architecture

Treat the local library as the primary offline data source. Keep normalized metadata, playlist/favorite/tag/folder relationships, and user settings locally available through the repository layer; cache artwork only where permitted. Search should combine local indexed results with online provider results when connected, and clearly label result availability/source. Model availability separately from metadata so a cached track reference is not mistaken for an offline audio file. Playback eligibility must be derived from the local file/download state and provider permissions. Queue network-dependent download and sync operations while offline and resume them under user-configurable conditions. Cache eviction policies must distinguish regenerable metadata/artwork from completed audio and imported files, which are protected from silent deletion. Provider-specific validation and online-only limitations must remain explicit.


## Audio effects architecture

Implement audio customization behind a capability-aware abstraction associated with the active playback engine/audio session. Keep the basic equalizer and preset UI independent from specific vendor effects. The advanced studio may expose multi-band EQ, preamp, and supported platform effects, but must query or validate capabilities and report unsupported controls honestly. Avoid creating duplicate/conflicting effect chains when the device or vendor already applies processing. Include a neutral/off state, reset behavior, conservative gain handling, and clipping mitigation where feasible. Persist profiles as user preferences, while applying them only to compatible playback sessions. Keep protected provider playback within its permitted integration and do not inspect or reprocess protected streams.


## Smart playback and listening statistics

Model playback capabilities per active source/engine rather than assuming every control is universal. Implement sleep timer as an app-level playback policy with lifecycle-safe behavior. Gapless playback, crossfade, playback speed, loudness normalization, and smart shuffle should be enabled only on compatible playback paths; provider-controlled playback must retain provider restrictions. Listening statistics should derive from locally stored playback events with privacy-session markers so private sessions are excluded from normal history/statistics by default. Keep analytics local-first and require explicit opt-in for external processing or synchronization. Avoid collecting more playback data than needed and expose understandable statistics controls.

## Device connectivity and external playback architecture

Keep Android audio routing and headset/media-button handling in the native playback/service layer, with route and command capabilities surfaced to the shared player state. Use supported Android media-session and audio-routing APIs, and handle focus changes, device disconnection, and route transitions explicitly. Evaluate Android Auto only against current Android for Cars templates, media-app eligibility, and UX restrictions. Put casting and smart-speaker integrations behind separate adapters that use documented provider SDKs or authorized protocols; each adapter must declare discovery, playback, queue, and control capabilities. Do not assume that a device can be controlled merely because it is reachable on the network. Remote handoff/multi-device control requires a genuine supported receiver/session model, secure pairing, and clear user consent. Never intercept protected audio or circumvent source restrictions.

## Discovery and multi-source exploration architecture

Implement discovery as a federated layer over independent source adapters and the local-library index. Each adapter declares supported entity types, query syntax, filters, pagination, quotas, metadata fields, attribution requirements, and result capabilities. Normalize results for a consistent MUSE interface while retaining provider IDs, source provenance, freshness, and explicit playback/offline/download eligibility. Search should degrade gracefully when a provider is unavailable or rate-limited, and local-library search should remain available offline. Advanced filters, related-content exploration, and new-release feeds must be driven only by reliable metadata and permitted provider endpoints. Keep personalization local-first where practical; external processing of personal listening/library data requires explicit opt-in. A YouTube discovery result remains a reference for the official player and must never be treated as permission to extract or download its audio.


## Personalization and optional AI architecture

Keep the baseline recommendation engine local-first, using user-approved favorites, recent/frequent playback events, listening history, and available metadata. Represent recommendation inputs and inferred signals with provenance so source-provided metadata is not confused with model-generated mood, taste, or similarity estimates. Provide controls to correct, ignore, clear, or disable inferred personalization where practical.

Place advanced AI-assisted discovery behind a separable, optional service interface. Candidate capabilities include mood-aware discovery, smart/generated mixes, taste analysis, artist exploration, and natural-language music discovery. Prefer on-device models or local heuristics when feasible. Any cloud-assisted operation that sends listening history or personal library information must require explicit informed opt-in, disclose the data involved and purpose, and remain disableable without impairing core local library/playback features.

Recommendation outputs must retain source provenance and be checked against current provider capabilities and availability. A recommendation is not evidence of catalog access, playback rights, or download permission. Keep private listening sessions excluded from ordinary recommendation inputs by default, consistent with the privacy model.
