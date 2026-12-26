# Release notes rules for agents

When a change affects something a listener can see or use, describe that change in the current release's first-launch notes. Do this in the same change as the feature; never leave the previous release's notes presented as current.

## Required update steps

1. Increase `versionCode` and `versionName` in `app/build.gradle.kts` for a release. `versionCode` must always increase.
2. Add a new entry under that exact `versionCode` in `UPDATE_NOTES_BY_VERSION` in `app/src/main/java/com/ar/music/app/ui/ARMusicApp.kt`.
3. Write notes only for changes in this release. Do not copy older release items forward. Use a short title, a clear place or action to try it, and an action label. If an item has a jump action, add its route in the overlay's `onJumpTo` handler.
4. Keep older version entries unchanged so the notes always match the installed version. The app stores `lastSeenReleaseNotesVersionCode` and shows the current version's notes once after upgrade; closing the panel marks that version seen. The Settings and Profile shortcuts reopen notes for the current version.
5. Update the README's feature summary when the changed behavior is described there.

Before finishing, check that the release version key matches Gradle's `versionCode`, every note describes a real current change, and no old release items appear in the new entry.
