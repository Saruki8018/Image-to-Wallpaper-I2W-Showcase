# Image to Wallpaper

An Android app that combines several images into one wallpaper, entirely on the device.

> This is a **showcase repository**: it holds a description and a representative piece of the code. The full source lives in a private repository.

<p>
  <img src="docs/main.png" width="200" alt="Start screen">
  <img src="docs/collage.png" width="200" alt="Auto layout of different images">
  <img src="docs/editor.png" width="200" alt="Editing a single image">
</p>
<p>
  <img src="docs/repeat.png" width="200" alt="Vertical repeat">
  <img src="docs/mirror.png" width="200" alt="Mirrored repeat">
  <img src="docs/grid.png" width="200" alt="Grid repeat">
  <img src="docs/grid-mirror.png" width="200" alt="Mirrored grid">
</p>

## Features

- Combine images: stack them vertically or horizontally, or let auto layout fill the space; crop, tile and soften seams.
- Set the result as the lock screen wallpaper, the home screen wallpaper, or both.
- Change the wallpaper automatically on a schedule or on each unlock, with a quick-change button in the notification.
- Animated wallpaper: GIF, short video and Lottie layers placed between image layers.
- English and Vietnamese interface.
- No Internet permission and no storage read permission.

## Tech stack

Kotlin, Jetpack Compose, Material 3, WallpaperService, Lottie. Tested on an OPPO Reno6 Z (Android 13).

## A hard case: knowing which wallpaper is on screen

Android does not let an ordinary app read the current wallpaper back (`getDrawable` throws `SecurityException`). On the test device, `getWallpaperInfo()` also returned `null` for the app's own live wallpaper.

The solution: record the ID returned by `setBitmap`, then compare it with `getWallpaperId` for each screen. If they match, the app shows the image it set; if not, it reports a wallpaper set from elsewhere.

## Code excerpt

| File | Contents |
|---|---|
| `ShuffleBag.kt` | "Bag" shuffle: every image is shown once before any repeats, and no image repeats across the boundary between two rounds |
| `ShuffleBagTest.kt` | Unit tests for the edge cases |

Requires JDK 17 or newer:

```bash
./gradlew test
```

## How it was built

The project was developed with AI assistance. I owned the requirements, testing and design decisions.
