# Build, install and test

## Build on GitHub
1. Upload these files to the repository, including the `.github` folder.
2. Open the **Actions** tab, then **Build APK**.
3. When the run is green, download **muse-apk** and unzip it.
4. Copy `app-debug.apk` to the phone and open it. Allow the install when Android asks.

If the run is red, open the failed step and copy the first lines starting with `e:`.

**Updating:** each GitHub build may be signed with a different debug key, so Android can
refuse to update. Use **Back up** in the app, uninstall, install, then **Restore**.

## Test checklist
- [ ] Songs appear after allowing access
- [ ] Playback continues with the screen locked
- [ ] Lock screen and headset buttons work
- [ ] A call pauses the music
- [ ] Unplugging headphones pauses the music
- [ ] Queue reorder and remove work
- [ ] Queue returns after closing and reopening the app
- [ ] Sleep timer pauses playback
- [ ] Back up, reinstall, restore
