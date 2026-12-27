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

## Still undecided

### D-011 — Library organization
**Status:** Open. No option has been selected.

Options are documented in [Open Questions](docs/OPEN_QUESTIONS.md).

## Change control

When a decision changes, update this document and the related requirement/architecture documents. Preserve the reason for a change when known.
