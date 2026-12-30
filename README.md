<img src="screenshots/icon-512.png" width="96" alt="">

# Handheld Games

Game Boy games, drawn in gray for an E Ink screen. For the [Mudita Kompakt](https://mudita.com/products/kompakt/) and other E Ink devices with Android 6 or later.

| | | |
|---|---|---|
| ![Choosing a directory](screenshots/1-setup.png) | ![Settings](screenshots/2-settings.png) | ![About](screenshots/4-about.png) |

## Features

- **Your games:** point it at a directory of Game Boy files.
- **Sharp fit:** the picture fills the screen width, with controls below.
- **Gray picture:** a true gray palette and blended frames to reduce ghosting.
- **Game box:** share games, cheats and battery saves with a Batocera box at home.
- **Cover art:** gray covers for your games.
- **Dark mode:** a switch in Settings.

Everything it does, in detail: [the guide](docs/GUIDE.md).

## Good to know

- No games are included. Freely given homebrew is at the [Homebrew Hub](https://hh.gbdev.io).
- Puzzle, turn-based and fixed-camera games play well. Scrolling games such as Mario do not.

## Install

Download [keitaiyugi.apk](https://github.com/wanderwildwood/keitaiyugi/releases/latest/download/keitaiyugi.apk) and open it on the phone. For updates, use [InkWell](https://github.com/kongeskog/inkwell) or [Obtainium](https://github.com/ImranR98/Obtainium).

## Privacy

No account, no ads and no tracking. Cover pictures are fetched from libretro's server using the game's title. A game box, if you set one, is reached over your own network. The full list is in the [privacy policy](PRIVACY.md).

## Building

```
./gradlew assembleRelease
```

Without a signing key of your own in `signing/`, the APK comes out unsigned.

## Credits and license

A fork of [Lemuroid](https://github.com/Swordfish90/Lemuroid) by Filippo Scognamiglio. Emulation is [Gambatte](https://docs.libretro.com/library/gambatte/) through [LibretroDroid](https://github.com/Swordfish90/LibretroDroid), with Mudita's [MMD](https://github.com/mudita/MMD). [THIRD-PARTY.md](THIRD-PARTY.md) names everything, with licenses and sources. Read it before you redistribute: the Game Boy core is GPL-2.0 without an "or later" clause.

[GPL-3.0-only](COPYING), inheriting Lemuroid's GPL-3.0. Questions and ideas: [Discord](https://discord.gg/UMW8yJg7dQ).
