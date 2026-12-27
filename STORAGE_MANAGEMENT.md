# MUSE — Storage Management

**Status:** Advanced storage management selected.

## Goals

Make storage use transparent and give the user precise control without risking personal music or library data.

## Planned capabilities

- Overview of total MUSE storage use.
- Breakdown by downloaded music, imported/local references, artwork/cache, and temporary data where measurable.
- Configurable download limits.
- Low-storage warnings.
- Duplicate detection.
- Download details: file size, actual quality/format where known, source, and status.
- Download history.
- Manual cleanup with a review step.
- Safe cleanup of temporary or incomplete files only.

## Content protection rules

The following must never be silently removed:
- Completed downloads.
- Imported music.
- Playlists.
- Favorites.
- User-created organization such as folders, tags, and smart playlists if implemented.

Before removing protected content, MUSE must clearly identify what will be removed and ask for confirmation.

## Duplicate detection

Use available stable identifiers first. Where unavailable, compare metadata such as title, artist, duration, album, and file characteristics. Do not automatically delete a suspected duplicate; show the candidates and let the user decide.

## Storage warnings

Warnings should explain:
- Current MUSE storage use.
- Remaining device storage when available.
- Whether a download may not fit.
- Which safe temporary items could be cleaned.
- That protected content will not be removed automatically.

## Open design details

- Default download size limit.
- Preferred storage location and Android scoped-storage behavior.
- Whether cleanup suggestions should be proactive or only user-requested.
- How to represent files that are moved or deleted outside MUSE.


## Backup and restore

- Provide manual export/import to a user-selected local destination.
- Offer optional scheduled cloud backup/synchronization only when a supported provider is configured; never require cloud access for normal MUSE use.
- Let users select what is backed up: playlists, metadata, tags, folders, favorites, settings, listening history, and optionally eligible local audio files.
- Show backup size, destination, progress, last successful run, and clear failure/retry information.
- Validate backup integrity and format version before restore.
- Preview restore contents and conflicts before applying changes. Prefer safe merge behavior and explicit confirmation for replacement.
- Never silently delete completed downloads, imported audio, or newer library data during restore.
- Encrypt personal backup data appropriately and keep key material out of the repository and logs.
- Explain cloud provider privacy terms, quotas, and possible costs; cloud backup remains opt-in and independently disableable.


## Offline library and cache policy

- Keep core library metadata, playlists, favorites, folders, tags, and settings available offline.
- Cache artwork and supplemental metadata only where source terms permit; expose cache usage and safe cleanup controls.
- Distinguish regenerable cache from completed audio downloads and user-imported files.
- Never silently delete completed downloads or imported audio to make room for cache or other downloads.
- Clearly show which tracks are playable offline, online-only, missing locally, or require provider validation.
- Queue downloads and cloud sync while offline and resume based on user settings and connectivity.
