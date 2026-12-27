# MUSE

**A personal Android music library and player.**

MUSE is a planned Android app inspired by the convenience of modern music discovery and library apps. It aims to bring supported music sources, local audio, playlists, and offline-capable music into one consistent experience.

> **Project status: Planning only.** No application code or device changes have been started. Product decisions and open questions are tracked in this repository.

## Product direction

- Android-first, for personal use.
- YouTube is a discovery source, using permitted official integrations.
- Local and user-imported audio is a first-class part of the library.
- Downloads are supported only from sources that explicitly permit them.
- One unified player interface, with the correct playback engine for each source.
- Adaptive audio quality and advanced storage controls.
- Bluetooth/Android audio routing plus planned, capability-gated Android Auto, casting, and supported receiver integrations.
- Simple music search with planned advanced discovery across YouTube, local music, and other authorized sources.
- Basic recommendations by default, with optional local-first AI-assisted personalization and discovery.
- No mandatory MUSE account or MUSE subscription is planned.

## Important source boundary

YouTube search and metadata access do not grant permission to extract audio or create MP3 downloads. MUSE will not use unofficial YouTube stream extraction, audio/video separation, hidden background playback, ad blocking, or restriction bypasses. YouTube content will use the official player and remain subject to YouTube's playback and offline-access rules.

## Planning documents

- [Project status](PROJECT_STATUS.md)
- [Requirements](REQUIREMENTS.md)
- [Spotify feature benchmark](SPOTIFY_FEATURE_BENCHMARK.md)
- [Product decisions](PRODUCT_DECISIONS.md)
- [Architecture proposal](ARCHITECTURE.md)
- [Roadmap](ROADMAP.md)
- [Download system](DOWNLOAD_SYSTEM.md)
- [Player design](PLAYER_DESIGN.md)
- [Storage management](STORAGE_MANAGEMENT.md)
- [Legal and source limits](LEGAL_AND_SOURCE_LIMITS.md)
- [Open questions](docs/OPEN_QUESTIONS.md)
- [Changelog](docs/CHANGELOG.md)

## Working agreement

1. Keep this repository as the source of truth for MUSE decisions.
2. Record confirmed decisions; label unconfirmed ideas as proposals.
3. Update the relevant document whenever a requirement changes.
4. Do not begin implementation, install tools, or modify devices until the user explicitly approves implementation.
5. Never silently delete completed downloads, imported music, playlists, or favorites.


## Feature benchmark

MUSE uses a researched Spotify feature benchmark to guide its own feature roadmap. The benchmark separates core playback/discovery features from advanced social and provider-dependent expansions; it does not imply Spotify catalog access or permission to copy restricted functionality. See [Spotify Feature Benchmark](SPOTIFY_FEATURE_BENCHMARK.md).
