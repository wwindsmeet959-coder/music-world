# AR Music — Decompiled & Rebuildable

Decompiled Android app **AR Music** (`com.ar.music.app`, version 1.0.0), pulled from the installed APK and prepared to rebuild an installable APK with GitHub Actions.

## Contents

| Path | Description |
| --- | --- |
| `apktool/` | Full apktool decode: `AndroidManifest.xml`, `res/`, `assets/`, `lib/`, complete `smali/` bytecode (6,570 classes), `apktool.yml`. Used to rebuild the APK. |
| `jadx/` | Java source decompiled with jadx: `sources/` (app code in `com/ar/music` — 114 files, fully decompiled) and `resources/`. |
| `AR-Music-1.0.0-original.apk` | Original signed APK pulled from the device for reference. |
| `.github/workflows/build-apk.yml` | CI workflow: rebuilds the APK with apktool, zipaligns it, signs it with a debug key, and uploads the artifact. |

## Building locally

Requirements: JDK 17+, Android SDK build-tools (`zipalign`, `apksigner`), and [apktool 2.11.1](https://github.com/iBotPeaches/Apktool/releases/tag/v2.11.1).

```sh
# 1. Rebuild unsigned APK from the decoded project
java -jar apktool_2.11.1.jar b apktool -o AR-Music-unsigned.apk

# 2. Align
zipalign -f -p 4 AR-Music-unsigned.apk AR-Music-aligned.apk

# 3. Sign with a debug key
keytool -genkeypair -keystore debug.keystore -storepass android \
  -alias androiddebugkey -keypass android -keyalg RSA -keysize 2048 \
  -validity 10000 -dname "CN=Android Debug,O=Android,C=US"
apksigner sign --ks debug.keystore --ks-pass pass:android --key-pass pass:android \
  --out AR-Music-debug.apk AR-Music-aligned.apk
```

## Downloading the CI-built APK

Every push to `main` (or a manual **Build APK** workflow run) produces the `AR-Music-debug-apk` artifact from the Actions run summary page.

## Notes

- The app's own `com.ar.music` code is fully decompiled. jadx reported errors only in obfuscated third-party library code; the complete bytecode for every class remains in `apktool/smali/`.
- The APK is signed with a temporary CI debug key, so installing it next to the original store/app build may require uninstalling the original first if signatures differ.
