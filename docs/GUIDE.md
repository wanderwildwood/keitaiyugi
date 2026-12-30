# 携帯遊戯 keitaiyugi — Handheld Games

Game Boy games on the [Mudita Kompakt](https://mudita.com/products/kompakt/), drawn for its
E Ink screen rather than in spite of it.

*Keitai yūgi* is 携帯遊戯 — portable play. Which is what a Game Boy was, and what this phone
can be on a quiet afternoon.

| | |
|---|---|
| ![First start: choose a directory of Game Boy files](../screenshots/1-setup.png) | ![The settings list](../screenshots/2-settings.png) |
| ![About: Privacy, Terms and Licenses](../screenshots/4-about.png) | |

No game is bundled in the app and no commercial game appears in this repository. The
screenshots show the app before a directory of Game Boy files is chosen; freely licensed
homebrew is at the [Homebrew Hub](https://hh.gbdev.io).

A fork of **[Lemuroid](https://github.com/Swordfish90/Lemuroid)** by Filippo Scognamiglio,
cut down to one console and reskinned for a screen with two colors. Emulation is
[Gambatte](https://docs.libretro.com/library/gambatte/) through
[LibretroDroid](https://github.com/Swordfish90/LibretroDroid). None of the hard part is mine.

## Why this screen at all

The Kompakt's panel is 480 pixels wide. A Game Boy is 160. That is exactly **3x** — the
picture fills the width with no resampling and no stretching, and leaves room underneath for
the controls. The fit is a coincidence, but it is a good one.

What it asks for in return is patience with motion. A room in Zelda holds still while a
sprite crosses it, so only a small rectangle of the screen changes and the panel only has to
repaint that. Mario scrolls, and although that changes fewer pixels than you would think —
about a tenth, since flat ground shifted sideways is still flat ground — those changes land
everywhere, so the rectangle that must be repainted is nearly the whole screen. Measured on a synthetic
Game Boy frame it is 0.9% against 93%, from the same sprite moving at the same speed. That
measurement was made by a separate test harness, not by this app.

So: puzzle, turn-based and fixed-camera games play well. Zelda plays well, which is the
surprising one. Mario does not.

## What is different from Lemuroid

- **One console.** Twenty bundled cores become one, and four ABIs become one — the Kompakt is
  arm64-v8a. Upstream's debug APK is 212 MB; the signed release here is about 8 MB.
- **Gray, not green.** Upstream renders the Game Boy's own green LCD. This panel has no color
  to show it in, so the tint arrives only as contrast lost between the four shades that are
  the whole picture. The palette is a true gray ramp.
- **Frames are blended.** Which sounds backwards on a screen that already smears, and is the
  opposite of what reasoning suggested — but blending gives the panel a smaller change to
  render between frames, so it has less to smear, and the ghosting is markedly better. Tried
  on the hardware, not argued from first principles.
- **Mudita's design system.** Every screen goes through [MMD](https://github.com/mudita/MMD),
  so it looks like the apps the phone shipped with: flat and high contrast, light unless Dark
  mode is on in Settings. Upstream's colors taken from the wallpaper are gone; they cost more
  than they give here.
- **Paged lists.** Scrolling on E Ink is limited by the panel, not the processor, so the only
  thing that helps is producing fewer frames. The lists use MMD's, which page rather than
  glide.
- **Gray cover art.** Converted properly rather than left for the panel to do badly. From the
  internet the app fetches only a game's cover picture, from libretro's public thumbnail server
  (thumbnails.libretro.com, over https); the request carries the game's title and the console,
  and nothing else.
- **No system chooser.** There is one system; the tab opens the games.

## Games

**No games are included and none ever will be.** The app reads Game Boy files you provide:
point it at a directory in Settings.

**A game box.** If there is a [Batocera](https://batocera.org) box on your home network, give
its address in Settings. The app copies its Game Boy and Game Boy Color games and their
cheats, and keeps battery saves in step both ways: before a game opens, after it closes, and
on Sync now. It uses the file share Batocera offers out of the box, so nothing is set up on the
box. Cheats appear in the game menu. Save states are not shared, only in-game saves, and
whatever a sync replaces is kept (on the box, under `saves-sync-backup`). The first sync
remembers which box it found; a different machine at that address later is left alone, as if
the box were away. If you replace the box, save its address in Settings again.

If you have none, the [Homebrew Hub](https://hh.gbdev.io) is an archive of Game Boy games
written in the last few years and given away by the people who wrote them. Plenty of it is
puzzle and turn-based work that suits this screen better than most commercial releases do.

## Where this is up to

It plays, on a real Kompakt.
Forked from Lemuroid at `53752bf2`.

## Getting it, and keeping it

Download <https://github.com/wanderwildwood/keitaiyugi/releases/latest/download/keitaiyugi.apk>
and sideload it. That address always points at the newest release, and every release
publishes a `.sha256` beside the APK if you would rather check than trust.

For updates without doing this by hand, add this repository to
[Obtainium](https://github.com/ImranR98/Obtainium):

    https://github.com/wanderwildwood/keitaiyugi

Questions, ideas, or just saying hello: the wander the dev Discord, <https://discord.gg/UMW8yJg7dQ>

## Privacy

Privacy: what the app stores and what it sends is set out in [PRIVACY.md](../PRIVACY.md).

## License

GPL-3.0-only, © wander wildwood, inheriting Lemuroid's GPL-3.0. See [COPYING](../COPYING).

Most of this app is other people's work. **[THIRD-PARTY.md](../THIRD-PARTY.md)** names all
of it, with licenses and sources — including the one license question worth knowing about
before you redistribute: the Game Boy core is GPL-2.0 without an "or later" clause.
