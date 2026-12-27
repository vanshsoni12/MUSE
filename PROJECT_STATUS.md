# MUSE — Project Status

**Status:** YouTube search and embedded-player integration added on v1-app; build/runtime verification pending  
**Implementation:** v1 only, see [V1 scope](V1_SCOPE.md)  
**Last updated:** 2026-12-27

## Confirmed project scope

- Platform: Android
- Purpose: Personal use
- Main discovery source: YouTube
- Download approach: Hybrid, subject to source permissions
- Player experience: One unified interface with source-appropriate playback engines
- Background behavior: Source-dependent and compliant with provider rules
- Audio quality: Adaptive
- Storage management: Advanced, with explicit protection against silent deletion

## Repository

- GitHub: https://github.com/vanshsoni12/MUSE
- Visibility: Public
- Default branch: main

This repository is public. Do not add passwords, API keys, access tokens, private personal data, or other secrets. Treat all committed planning documents as publicly readable.

## Current phase

Install the APK, run the checklist in [BUILD.md](BUILD.md), and fix what fails. Only [V1 scope](V1_SCOPE.md) is approved for code.

## Completed planning work

- Established Android and personal-use scope.
- Selected YouTube as a discovery source.
- Defined a permissions-aware hybrid download concept.
- Chosen a unified player experience with source-specific engines.
- Defined source-dependent background playback.
- Selected adaptive audio quality.
- Selected advanced storage-management goals.
- Created this public GitHub repository as the project notebook.

## Next item

Build with a local YouTube API key and verify search plus embedded playback in the Android Studio Emulator. No physical-device testing is authorized.
