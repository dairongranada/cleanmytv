# DaironTV Gaming Edition

This local fork snapshot is configured as a lightweight Android TV home screen for the Challenger R3 target.

## Home screen

- The app dock is YouTube TV, Spotify TV, and Xuper TV, in that order.
- The top `Juegos` button is wired to a separate catalogue of installed apps whose Android application category is `CATEGORY_GAME`.
- The game-card code reads an app's Android banner when it declares one, and falls back to its app icon when it does not.
- The `Biblioteca de aplicaciones` pill after the Home rows still opens the full launchable-app catalogue. Apps can be opened with OK, or added to Home from their card menu.
- The home grid is configured for five columns. One row below the dock remains visible, and the existing launcher library uses D-pad focus navigation.
- The background is near black with a low-intensity blue/purple sky tint. The focus rim is electric blue, while the app artwork supplies restrained color in the cinematic dock shelf.
- Reduced motion is enabled for the R3's 1.5 GB RAM target. The launcher keeps its existing native views, asynchronous catalogue loading, and no-blur artwork path.

## Apps kept off the Home screen

Netflix, Prime Video, Kick, and common gallery package IDs are listed in `hidden_apps`. This only hides their tiles from this launcher; it does not uninstall or disable any app. The settings, package manager, TV input services, and other system apps remain under Android's control.

## Package IDs and artwork limits

The dock uses `com.google.android.youtube.tv`, `com.spotify.tv.android`, and prefers `com.xuper.tvapp`. If that package is absent, the launcher resolves the Xuper slot from an installed app labelled `Xuper TV` or `Xuper`, so a sideloaded Downloader build can still occupy the dock.

The Games catalogue relies on each game declaring Android's game category. Apps that do not declare it remain available in the full app library. Cover art comes from the installed app's own banner metadata; no game images or network artwork are bundled.

## Build and verification status

The source changes are local to this extracted project copy. XML configuration files parsed successfully. The debug APK was built with Java 17, Gradle 8.9, and Android SDK Platform 34 / Build-Tools 34.0.0. Gradle's `testDebugUnitTest` passed all 389 tests (0 failures, 0 errors, 0 skipped). The generated APK passed `apksigner` verification using APK Signature Scheme v2.

The APK is `launcher/app/build/outputs/apk/debug/app-debug.apk`; the deliverable copy is in the workspace `outputs` folder. The Python static suite was not run because Python is unavailable in the current environment. D-pad navigation and installation have not been verified on a Challenger R3 TV. Nothing was pushed to GitHub, and no system apps were changed.
