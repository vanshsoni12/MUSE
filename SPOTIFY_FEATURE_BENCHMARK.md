# MUSE — Spotify Feature Benchmark

**Purpose:** Use Spotify's publicly documented product features as a feature-discovery benchmark for MUSE. This is a capability roadmap, not a claim that MUSE has Spotify's catalog, licensing, infrastructure, or provider integrations.

**Product rule:** Recreate useful user experiences with MUSE's own design and implementation. Do not copy Spotify branding/assets or access Spotify Premium features, catalog streams, DRM-protected content, or private APIs. Every external source must be used through authorized interfaces and within its own playback, download, and display rules.

## 1. Core listening and playback

MUSE target capabilities:
- Unified Now Playing screen, mini-player, queue, favorites, shuffle/repeat where supported.
- Gapless playback for compatible local files.
- Configurable crossfade for compatible local playback, with duration control.
- Optional smart transitions / Automix-style transitions only where audio analysis, source permissions, and engine capabilities support them.
- Loudness normalization / replay-gain-style volume consistency where metadata and processing path allow it.
- Smart shuffle that mixes the user's collection with eligible recommendations without repeating too aggressively; always provide ordinary shuffle.
- Sleep timer with stop-after-duration and stop-after-current-track options.
- Playback history and recently played.
- Audio quality controls (adaptive, saver, balanced, high, and genuine lossless only where supplied).
- Existing approved EQ/effects plan: simple presets plus advanced capability-aware controls.
- Optional playback speed for spoken-word content and local files where supported.
- Clear per-source controls; no fake controls for restricted sources.

## 2. Music discovery and personalization

MUSE target capabilities:
- Personalized mixes by artist, genre, decade, mood, and listening context.
- Discover Weekly-style discovery playlist, refreshed on a predictable schedule.
- Release Radar-style new-release feed for followed artists, where reliable release metadata is available.
- Daylist-style playlist that changes with time/day and listening patterns.
- On Repeat / Repeat Rewind-style collections for current and historical favorites.
- Artist radio / song radio / similar-track discovery where source metadata can support it.
- Prompted playlists: user describes a mood, activity, era, genre, or listening goal; MUSE builds a playlist from playable/authorized library entries and eligible source references.
- Optional AI DJ: text requests first; voice interaction only with explicit microphone permission. It can explain recommendations and steer a session, but should not pretend unavailable tracks can play.
- User controls to tune recommendations, exclude artists/tracks, reset or pause listening-history influence, and mark recommendations as not relevant.
- Local-first personalization by default. External AI or recommendation services require explicit opt-in and clear data disclosure.

## 3. Playlists and curation

MUSE target capabilities:
- Existing basic and advanced playlist requirements: create/edit/delete, custom covers, descriptions, sorting, folders, smart playlists.
- Collaborative playlists, subject to a secure sync service and explicit sharing controls.
- Blend-style shared taste playlist that combines participants' preferences, only when they opt in and have a supported way to share taste data.
- Jam-style synchronized listening room with invite link/QR, shared queue, participant attribution, and host controls; requires a backend or reliable peer/session architecture and must be a later milestone.
- Playlist transitions and manual ordering.
- Optional Smart Reorder by BPM/key only when trustworthy audio metadata/analysis is available.
- Share playlist/track links and rich share cards; do not expose private library details by default.
- Preserve user ownership: deleting a playlist never deletes underlying audio files.

## 4. Social and community

Potential MUSE features:
- Follow artists and optionally friends, with clear privacy controls.
- Share tracks/playlists through Android sharesheet and MUSE links.
- Collaborative playlists and Jam sessions as described above.
- Optional in-app activity/messages only if the user later wants a social account/backend; not part of the initial local-first core.
- Optional group listening stats / party mode, with participant consent.
- No public profile or listening-history sharing by default.

## 5. Artist, track and music knowledge

MUSE target capabilities:
- Artist pages with biography, top tracks, albums, singles, related artists, and followed status where source metadata is available.
- New-release notifications for followed artists, with user-controlled frequency.
- Track credits: writers, producers, performers, labels, and contributors when licensed/available metadata exists.
- SongDNA-style exploration of samples, covers, interpolations, collaborators, and musical connections only when sourced from a reliable, permitted metadata provider.
- About-the-song cards with short factual context from licensed/reliable sources, citations/attribution in the UI, and no invented stories.
- Lyrics and synchronized/karaoke presentation remain governed by the existing lyrics requirements and provider permissions.

## 6. Listening insights and yearly recap

MUSE target capabilities:
- Weekly listening snapshot: top artists, tracks, genres, listening time, and changes over time.
- Personal listening dashboard with date ranges and filters.
- Year-in-review / Wrapped-style recap with shareable story cards, top tracks/artists, listening milestones, and personalized highlights.
- All statistics computed from available MUSE playback history; clearly state when history is incomplete (for example, imported files played outside MUSE).
- Local-only by default; user can delete or export listening history and opt out of tracking.

## 7. Music videos, podcasts and audiobooks

Optional, source-dependent expansion:
- Music video view and audio/video switching only when the source offers an authorized player and the relevant content rights.
- Podcasts with episode pages, subscriptions/follows, playback speed, progress sync, and permitted downloads if a suitable provider is available.
- Audiobooks only through a licensed/authorized catalog or user-owned DRM-free files; bookmarking, chapters, speed, and sleep timer where supported.
- These media types are optional expansions, not prerequisites for the first music-focused release. Do not scrape catalogs or bypass DRM/provider restrictions.

## 8. Device and listening-session features

Potential capabilities:
- Android media notification, lock-screen, Bluetooth/headset controls and audio-route selection for native playback.
- Cast to supported devices using official Android/provider casting protocols where available.
- A Spotify Connect-like device picker and remote-control experience only if MUSE has a lawful, technically supported receiver/session protocol. Do not claim arbitrary devices can be controlled.
- Local network playback handoff may be explored later with clear device pairing, authentication, and network permissions.
- Private listening session / pause history controls.
- Queue persistence and restore after app restart for local playback.

## 9. Search and library quality-of-life

Retain and extend existing MUSE requirements:
- Unified search across local library and authorized source search endpoints.
- Search suggestions/history, typo tolerance, source filters and metadata filters.
- Artist/album/playlist/track pages and related discovery.
- Library filters for downloaded, local, favorite, recently added, most played, never played, and source.
- Bulk selection and batch playlist/tag/folder actions.
- Duplicate detection and metadata correction.
- Import/export of playlists and library metadata where formats and rights permit.

## 10. Feature priority

### Core release candidates
- Playback polish: sleep timer, gapless local playback, crossfade for compatible local playback, normalization where supported.
- Better discovery: artist/song radio, daily mix/daylist-style collections, weekly discovery and new-release tracking.
- Artist pages, follow artists, release alerts, richer metadata/credits where available.
- Listening stats and personal history controls.
- Prompted playlists built from the user's authorized sources and local library.

### Advanced milestones
- AI DJ with text requests and optional voice.
- Smart shuffle and smart playlist refinement.
- Blend-style shared taste playlists and collaborative playlists.
- Song knowledge graph / SongDNA-style exploration.
- Weekly snapshots and annual recap.
- Cast/device handoff where officially supported.

### Later / optional expansions
- Jam-style synchronized group listening.
- In-app messaging/social feed.
- Music videos.
- Podcasts and audiobooks.
- Spotify Connect-like remote control, subject to a real receiver/session architecture.

Priority can change after technical and legal validation. This benchmark does not authorize implementation.

## 11. Non-negotiable boundaries

- No unofficial YouTube audio extraction, audio/video separation, hidden audio-only playback, ad blocking, or restriction circumvention.
- No DRM bypass or unauthorized copying/downloads from any provider.
- No scraping or republishing restricted lyrics, credits, artwork, biographies, or catalogs.
- No false promise of lossless quality, source availability, background playback, or cross-device control.
- No mandatory MUSE subscription/account for the personal-use core.
- Third-party services, licensed catalogs, API quotas, and provider offline features may still have costs or restrictions.
- Ask before sharing listening history, location, profile information, or library data externally.
- Keep the initial product local-first and music-focused; treat social/backend-heavy features as optional later milestones.

## Reference research

This inventory was informed by Spotify's official support and newsroom descriptions of its features, including personalized playlists and daylist, DJ and prompted playlists, Jam, lossless audio, track transitions, music videos, SongDNA, About the Song, listening stats, and Wrapped-style experiences. Feature availability varies by country, plan, platform, and track.
