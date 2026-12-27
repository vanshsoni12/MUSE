# MUSE — Legal and Source Limits

This document defines product guardrails. It is a planning summary, not legal advice. Provider terms and applicable law must be checked again before implementation or release.

## YouTube

- YouTube may be used for search, discovery, metadata, references, and playback through official permitted integrations.
- YouTube Data API access does not grant a right to download or extract audio.
- Do not implement unofficial stream extraction, audio/video separation, MP3 conversion from YouTube streams, hidden audio-only playback, ad blocking, or bypasses of player restrictions.
- YouTube playback and offline access must follow official product capabilities and terms.

## Other music sources

A source may be used for offline downloads only when its API, license, product terms, and the user's rights explicitly permit that behavior.

Do not assume that a playable stream can be downloaded. Do not scrape or reverse-engineer a provider to obtain media.

## Local and user-imported audio

MUSE may organize and play files the user selects through Android's supported file access, subject to the user's rights and applicable law. Importing a file does not grant rights to redistribute it.

## Privacy and credentials

- The GitHub repository is public.
- Never commit API keys, access tokens, passwords, private URLs, or personal data.
- Prefer local storage for personal library information.
- Request only Android permissions needed for a clear user-facing feature.
- Explain external provider data flows before enabling integrations.

## Revalidation

Before implementation, re-check current provider documentation, API availability, quota, terms, Android platform requirements, and applicable law. If a provider does not permit a desired feature, omit it or redesign the feature rather than bypassing the restriction.
