# MUSE — Planning Changelog

## 2026-12-27

- Created the public GitHub project notebook.
- Recorded Android and personal-use scope.
- Recorded YouTube as a discovery source, with official-player and policy boundaries.
- Recorded hybrid, permission-aware download behavior.
- Recorded unified player experience with source-specific playback engines.
- Recorded source-dependent background playback.
- Recorded adaptive audio quality.
- Recorded advanced storage-management requirements and protected-content rules.
- Added proposed architecture and staged roadmap.
- Confirmed advanced library organization (Option C): traditional sections, smart collections, custom folders, tags, smart playlists, and powerful filtering.
- Closed the library-organization open question and updated requirements and architecture notes.
- Confirmed that implementation has not started.
- Confirmed broad Android compatibility as a product goal: target the widest practical OS-version/device range; exact minimum awaits dependency, API, and security compatibility validation.
- Confirmed Spotify-inspired (but distinct) visual direction and free personal-use intent; no mandatory MUSE subscription/account, while third-party provider costs and restrictions remain applicable.
- Confirmed adaptive theme: follow Android system appearance by default, with manual System/Dark/Light override.
- Confirmed hybrid Home screen: discovery and personalized recommendations alongside prominent access to the user's own library, favorites, and playlists.
- Confirmed bottom navigation Option C: Home, Search, Library, Downloads; Settings will be accessed from within Library. Updated product decisions, open questions, requirements, and architecture.

- Confirmed mini-player Option C: a compact expandable bar above bottom navigation while playback is active; swipe up or tap to open full Now Playing. Updated player design, product decisions, open questions, requirements, and architecture.

- Confirmed Now Playing layout Option C (Hybrid): large artwork, artwork-inspired dynamic colors, clean controls, and expandable Lyrics and Queue sections, with source-permission and accessibility constraints. Updated player design, product decisions, open questions, requirements, and architecture.

- Confirmed lyrics experience Option C (Both): synchronized line-by-line lyrics by default when permitted timestamps are available, plus optional karaoke-style highlighting/auto-scroll when provider timing supports it. Plain lyrics remain unsynchronized; no fabrication or restriction bypass. Updated player design, product decisions, open questions, requirements, and architecture.

- Confirmed queue experience Option C (Both): simple current/upcoming queue by default and expanded queue management (reorder, remove, add, save as playlist) where supported. Updated player design, product decisions, open questions, requirements, and architecture.

- Confirmed playlist experience Option C (Both): simple playlist creation/editing plus advanced covers, descriptions, sorting, folders, and smart playlists. Collaboration is conditional on a suitable backend/provider and privacy/synchronization design. Updated product decisions, open questions, requirements, and architecture.

- Confirmed search experience Option C (Both): simple search for songs/artists/albums/playlists with optional advanced filters, history, suggestions, and typo tolerance where practical. Search results retain source identity and provider capability limits. Updated product decisions, open questions, requirements, and architecture.

- Confirmed music recommendations Option C (Both): basic activity/similarity recommendations plus optional AI-assisted personalization and discovery. Local-first processing is preferred; external sharing of listening history requires clear user choice and disclosure. Updated product decisions, open questions, requirements, and architecture.

- Confirmed equalizer/audio effects Option C (Both): simple presets and controls plus an advanced, capability-aware audio section with multi-band EQ, preamp, custom profiles, and supported effects. Documented source/device/Android limitations and safe gain behavior. Updated product decisions, open questions, requirements, and architecture.

- Researched Spotify's publicly documented product features and added a MUSE-specific feature benchmark/backlog covering playback polish, discovery, AI-assisted playlists/DJ, social listening, artist/track knowledge, listening insights, optional media types, and device integration. Added staged priorities and explicit provider, licensing, privacy, and YouTube/DRM boundaries. Updated README, requirements, player design, product decisions, and open questions. Planning only; no code started.

- Confirmed audio visualizer Option C (Both): lightweight waveform/spectrum bars plus an optional advanced customizable visualizer studio. Added battery, reduced-motion, fallback, and source-capability constraints to player design, product decisions, open questions, requirements, and architecture. Planning only; no code started.

- Confirmed notifications Option C (Both): essential download/status notifications plus optional artist-release, discovery, listening-reminder, and library-update alerts. Added category controls, global disable, quiet-hours/scheduling, Android permission, anti-spam, and privacy requirements across product decisions, open questions, requirements, and architecture. Planning only; no code started.

- Confirmed privacy/security Option C (Both): baseline privacy settings plus optional app lock, biometric/device-credential authentication, private listening mode, hidden playlists/collections, and appropriately scoped local-data encryption. Added local-first data handling, explicit opt-in for external sharing, Android Keystore guidance, secret-handling rules, and realistic security limitations to product decisions, open questions, requirements, and architecture. Planning only; no code started.

- Confirmed backup/restore Option C (Both): manual local export/import plus optional scheduled cloud backup/synchronization. Added selectable backup scope, secure handling of personal backup data, restore previews/conflict protection, and transparent opt-in cloud-provider limits/costs to product decisions, open questions, requirements, architecture, and storage management. Planning only; no implementation started.

- Confirmed offline experience Option C (Both): offline playback of eligible local/imported and completed downloaded audio, plus advanced offline browsing/search using cached library data. Added provider-availability labels, queued network operations, and protections against silent deletion of completed audio to product decisions, open questions, requirements, architecture, and storage management. Planning only; no implementation started.

- Confirmed audio customization Option C (Both): accessible basic equalizer/presets plus an optional advanced sound studio. Added source/device-aware effect support, safe gain and reset behavior, and honest capability messaging to product decisions, open questions, requirements, architecture, and player design. Planning only; no implementation started.

- Confirmed smart listening Option C (Both): sleep timer and compatible gapless playback, plus supported crossfade, smart shuffle, loudness normalization, playback speed, and local listening statistics. Added source-aware capability handling and private-session/statistics privacy defaults to product decisions, open questions, requirements, architecture, and player design. Planning only; no implementation started.

- Confirmed device connectivity Option C (Both): standard Android audio routing and Bluetooth/wired headset controls, plus conditional Android Auto, casting, smart-speaker, and external-receiver integrations where official APIs, app eligibility, provider permissions, and device support allow. Remote handoff/multi-device control remains conditional on a genuine supported receiver/session architecture. Updated product decisions, open questions, requirements, architecture, player design, and README. Planning only; no implementation started.

- Confirmed music discovery Option C (Both): simple default search plus advanced multi-source exploration across YouTube discovery, the local library, and other authorized providers where official interfaces and terms permit. Added conditional filters, new-release/related-music discovery, source attribution and capability labels, local-first privacy, and explicit YouTube no-extraction boundaries. Updated product decisions, open questions, requirements, architecture, and README. Planning only; no implementation started.

- Confirmed personalization Option C (Both): basic recommendations by default plus optional advanced AI-assisted personalization (mood-aware discovery, smart mixes, taste analysis, and natural-language music discovery) where feasible. Added local-first defaults, explicit opt-in for external processing of personal listening/library data, inferred-signal transparency, and source-availability safeguards to product decisions, open questions, requirements, architecture, and README. Planning only; no implementation started.

- Approved and wrote v1 local-player code (builds in GitHub Actions; not yet device-tested). Added V1_SCOPE.md and BUILD.md; resolved backup status contradiction and duplicate audio-effects section.
