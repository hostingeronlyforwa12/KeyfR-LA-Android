# KeyfR-LA — Android source

**Repository:** `OpenMotion-Android`  
**Android app:** `KeyfR-LA`  
**Namespace / application ID:** `app.keyfr.la`

KeyfR-LA is an Android-only development source tree derived from the upstream AbsentMotion project. The Android application is in `android/`; shared Kotlin, assets, resources and native engine code required by Android are in `shared/` and `third_party/`.

## Android build environment

The current Gradle configuration uses Android SDK 37, NDK `30.0.16248370`, CMake `3.31.6`, and Java 21 in CI. The primary FOSS variant has minSdk 33; compatibility variants are configured separately. Build from the repository root with the included Gradle wrapper.

## GitHub Actions

`.github/workflows/build.yml` is the Android build and verification workflow. It runs on pushes to `main`, pull requests, version tags (`v*`), and manual dispatch. It checks out Git submodules recursively and produces APK artifacts when the build succeeds.

## Git submodules

The source declares `third_party/whisper.cpp`, `third_party/ncnn`, and `third_party/FFamp` in `.gitmodules`. GitHub Actions checks these out recursively. A ZIP archive does not carry an initialized Git submodule checkout; after cloning, initialize them with `git submodule update --init --recursive`.

## Branding

The user-facing name is **KeyfR-LA**. The launcher, adaptive, monochrome and in-app marks use the purple KeyfR-LA K/film identity. The internal Kotlin namespace and Android application ID are `app.keyfr.la`.

## Scope

This repository package contains the Android application and the shared/native components required to build it. Separate iOS, Windows, macOS, Linux, desktop-PC and website source trees/workflows are intentionally excluded.

## Build status

This is a development source archive, not a release APK. A successful build on the destination GitHub repository has not yet been verified. Treat the first GitHub Actions run as the build verification step.

## Licensing

The upstream `LICENSE`, `NOTICE`, and `THIRD_PARTY_NOTICES.md` files are retained. Preserve these files and comply with Apache License 2.0 and all third-party license terms when redistributing source or builds.
