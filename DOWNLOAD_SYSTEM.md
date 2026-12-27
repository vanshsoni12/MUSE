# MUSE — Download System

**Status:** Requirements and design notes only.

## Product behavior

MUSE uses a hybrid download approach:
1. Automatically download high-confidence matches only when the source explicitly permits downloading.
2. Ask before proceeding when a match or version is uncertain.
3. Skip unavailable or unauthorized items and explain the reason.

The phrase “all downloads” means all legitimate offline options that the source and user rights allow. It does not mean bypassing a provider's technical or contractual restrictions.

## Source capability model

A source adapter should explicitly report whether it supports:
- Search and metadata.
- Playback.
- Background playback.
- Offline download.
- Quality selection.
- Stable identifiers and attribution.

A capability must default to unavailable unless the integration can verify that it is supported and permitted.

## Matching rules

Compare:
- Track title.
- Artist.
- Album, when available.
- Duration.
- Version and edition: original, remix, live, acoustic, radio edit, etc.
- Source reliability and metadata completeness.

Possible outcomes:
- Exact/high-confidence match.
- Probable match — ask user.
- Multiple candidates — ask user.
- No match — report unavailable.
- Match exists but download is not permitted — do not download.

## Download states

Suggested states:
- Queued.
- Checking permission/capability.
- Matching.
- Awaiting user confirmation.
- Downloading.
- Paused.
- Completed.
- Already available.
- Failed.
- Unavailable.
- Not permitted.
- Cancelled.

## Queue features

- Single-track and playlist queueing where allowed.
- Progress and estimated size when available.
- Pause/resume where supported.
- Retry for recoverable failures.
- Clear error messages.
- Download history.
- Playlist summary of completed, already available, uncertain, unavailable, and not-permitted items.

## Quality

Offer quality choices only when the source exposes legitimate alternatives. Adaptive is the default. Display actual source quality/format where known; do not invent bitrates or claim lossless quality without evidence.

## Protection

- Never silently delete completed downloads.
- Never silently delete imported audio.
- Never silently delete playlists or favorites.
- Ask before deleting protected content.
- Automatic cleanup may remove only safe temporary or incomplete files under clearly defined rules.
- Provide manual cleanup controls and show what will be removed before confirmation.

## YouTube boundary

YouTube may be used for discovery, metadata, references, and official permitted playback. YouTube Data API access does not grant audio extraction or MP3 download rights. Do not implement unofficial extraction, audio/video separation, hidden background playback, ad blocking, or restriction bypass. Official offline features remain under YouTube's own terms and availability.
