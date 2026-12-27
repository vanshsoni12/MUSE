# MUSE — Player Design

**Status:** Product direction confirmed; detailed UI remains a proposal.

## Confirmed direction

MUSE will present one consistent player experience while using the correct playback mechanism for each source.

- YouTube: official permitted player integration.
- Local/imported audio: native Android audio playback.
- Downloaded/licensed audio: native playback when the file and license permit it.
- Other streaming providers: only their permitted playback integrations.

## Shared player experience

Where supported, the interface may include:
- Artwork.
- Track title and artist/source.
- Playback progress.
- Queue.
- Favorites.
- Shuffle and repeat.
- Next/previous controls.
- Clear source indication.

The interface must reflect actual source capabilities. It must not show controls that imply unsupported behavior.

## Background behavior

- Local files and permitted downloaded/licensed tracks can use Android background media playback.
- Notification and lock-screen controls should be provided for supported native playback.
- Bluetooth and wired headset controls should be handled where supported.
- Streaming providers determine whether their playback can continue in the background.
- YouTube playback must remain within the official player's permitted behavior; no hidden audio-only playback or circumvention.

## Android playback engineering proposal

For native audio, evaluate AndroidX Media3, a media session, audio focus, notification integration, and lifecycle-safe playback service design.

## Quality and reliability

- Show source quality accurately when known.
- Do not upsample and label it lossless.
- Handle audio focus, calls, route changes, and interruptions.
- Avoid unnecessary battery drain.


## Mini-player

**Decision:** Expandable mini-player bar (Option C).

When playback is active while the user browses other screens, show a compact bar above bottom navigation. It should display essential track information and source-supported basic controls. Swiping up or tapping the bar opens the full Now Playing screen. Keep the mini-player consistent across the app, while ensuring its controls and status reflect the active source's actual capabilities.


## Now Playing screen layout

**Decision:** Option C — Hybrid.

The full Now Playing screen should combine large album artwork, a dynamic color treatment derived from the artwork where practical, clean and legible playback controls, and expandable Lyrics and Queue sections. Lyrics should appear only when available and permitted; otherwise the section should communicate that they are unavailable rather than fabricate or scrape restricted content. Queue and playback controls must reflect the active source's actual capabilities. Keep accessibility, reduced-motion preferences, and readable contrast in mind.


## Lyrics experience

**Decision:** Option C — Both synchronized lyrics and an optional karaoke-style presentation.

- Use synchronized line-by-line lyrics as the default when timestamped lyrics are available from a permitted source.
- Offer karaoke-style highlighting and automatic scrolling when the provider supplies sufficiently granular timing (such as word-level timing) and permits that display.
- If only plain, unsynchronized lyrics are available, show them as plain lyrics; do not imply synchronization.
- Make unavailable lyrics clear rather than fabricating, scraping restricted content, or bypassing provider rules.
- Synchronization precision and available controls depend on the lyrics provider's data and capabilities.


## Queue experience

**Decision:** Option C — Both simple and advanced queue experiences.

- Keep the default queue view straightforward, showing the current track and upcoming tracks.
- Provide an expanded/advanced queue for supported actions: reorder upcoming tracks, remove tracks, add tracks, and save the current queue as a playlist.
- Reflect the active source's actual queue-management capabilities; do not expose actions the source does not support.
- Preserve clear feedback when a source restricts queue editing or playlist saving.


## Spotify-benchmarked playback enhancements

The MUSE player backlog is extended with the following source-aware features:
- Sleep timer (stop after a duration or after the current track).
- Gapless local playback for compatible files/decoders.
- Configurable crossfade for compatible native playback.
- Optional loudness normalization where trustworthy loudness metadata or supported analysis exists.
- Smart shuffle as an optional mode alongside ordinary shuffle.
- Queue persistence/restore for local playback.
- Optional playback speed for spoken-word content and local files where supported.
- Advanced track/artist context panels, credits, and SongDNA-style relationships only from reliable, permitted metadata sources.

Automix/beat-matched transitions, provider streaming controls, and audio/video switching are source- and engine-dependent. Never show a control as available if the active playback path cannot honor it. See [Spotify Feature Benchmark](SPOTIFY_FEATURE_BENCHMARK.md).


## Audio visualizer

**Decision:** Option C — both basic and advanced visualization.

- Provide a lightweight waveform and spectrum-bar visualizer for everyday playback.
- Offer an optional advanced visualizer studio with animated particles, waves, circular visualizations, and customizable styles where technically supported.
- Keep visualizer rendering optional, battery-conscious, and respectful of reduced-motion preferences.
- Visualize only audio data that the active playback path and Android device make legitimately available. Do not imply that MUSE can inspect or process protected provider streams; YouTube and other provider playback remain subject to their official integration capabilities.
- Provide a static/low-power fallback and allow the visualizer to be disabled.


## Audio customization

The player offers a simple equalizer entry point with presets and supported basic adjustments. An optional advanced sound studio provides multi-band EQ, preamp, custom profiles, and additional effects only when supported by the active device, audio session, and playback engine. Show capability/availability clearly, provide neutral/off and reset controls, and avoid suggesting that effects work across every source. Use safe gain defaults and respect system/vendor audio processing.


## Smart listening controls

Expose common conveniences such as sleep timer and supported playback controls in a simple, uncluttered way. Advanced controls may include crossfade, smart shuffle, loudness normalization, and playback speed, but only when the current source/engine supports them. Show unavailable controls honestly rather than presenting nonfunctional toggles. Listening statistics are available as a separate library/insights experience and use local history by default; private sessions are excluded by default.

## Device connectivity

The player should support ordinary Android audio routes and Bluetooth/wired headset controls where the active playback path exposes them. Show connection and route state clearly, and handle device changes or disconnects without losing local queue state where feasible. Advanced destinations such as Android Auto, casting, smart speakers, and external receivers are conditional integrations: expose them only when the device, source, official API, and app eligibility support the requested action. Remote handoff or multi-device controls must not be presented as universal features. Respect source restrictions and Android media-session/audio-focus behavior.
