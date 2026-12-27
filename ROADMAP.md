# MUSE — Proposed Roadmap

**Status:** Planning proposal. This is not authorization to begin implementation.

## Phase 0 — Requirements and constraints
- Finalize library organization.
- Confirm supported sources and their permitted capabilities.
- Define minimum Android version and device targets.
- Review API terms, quotas, privacy, and credential handling.
- Agree on visual direction and core user journeys.

**Exit condition:** User explicitly approves implementation scope.

## Phase 1 — App foundation
- Create Android project and navigation.
- Establish theme and design system.
- Add local persistence and preferences.
- Add basic settings and error handling.

## Phase 2 — Local library
- Import audio through Android file access.
- Read supported metadata.
- Browse and search local tracks.
- Create playlists and favorites.
- Persist library state offline.

## Phase 3 — Playback
- Integrate native local playback.
- Add queue and Now Playing screen.
- Add media notification, system controls, audio focus, and interruption handling.
- Validate background playback and battery behavior.

## Phase 4 — Discovery
- Add permitted YouTube search/metadata integration.
- Integrate the official permitted YouTube player.
- Save YouTube references in playlists.
- Add matching against local and authorized sources.

## Phase 5 — Downloads
- Integrate only sources that explicitly permit offline downloads.
- Build queue, progress, pause/resume, retry, and reporting.
- Add duplicate detection and storage protections.
- Test interrupted and failed downloads.

## Phase 6 — Storage and polish
- Add advanced storage dashboard.
- Add manual cleanup and safe temporary-file cleanup.
- Improve accessibility, performance, and empty/error states.
- Test on target Android devices.

## Phase 7 — Release readiness
- Privacy and permission review.
- Provider policy review.
- Functional and regression testing.
- Signed APK / release packaging, only when requested.

## Gate

No phase should begin merely because it appears in this roadmap. The user must explicitly say to start implementation.

## Current approval

[V1 scope](V1_SCOPE.md) is approved. Lyrics, visualizer, tags, smart playlists and cloud backup are not yet scheduled.
