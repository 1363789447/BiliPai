<div align="center">

<img src="docs/images/233娘.jpeg" height="120" alt="BiliPai Personal" />

# BiliPai Personal

**An independently maintained personal fork of BiliPai — a native, clean and extensible BiliBili client for Android**

[简体中文](README.md) · [English](README_EN.md)

<img src="https://img.shields.io/badge/Source-0.15.1--personal.1%20%28694%29-007AFF?style=flat-square" alt="Source 0.15.1-personal.1 (694)" />
<img src="https://img.shields.io/badge/Android-8.0%2B-34C759?style=flat-square" alt="Android 8.0+" />
<img src="https://img.shields.io/badge/License-GPLv3-FF3B30?style=flat-square" alt="GPLv3" />

[Build](#build) · [Fork notes](FORK_NOTES.md) · [Issues](https://github.com/1363789447/BiliPai/issues)

</div>

> This project is a modified, independently maintained fork of [jay3-yy/BiliPai](https://github.com/jay3-yy/BiliPai) (GNU GPLv3), maintained by **1363789447**. It has left the upstream fork network: it does not sync upstream commits, and it no longer uses the update checker, plugin marketplace or Telegram channels controlled by the original author. Copyright and attribution for the original work remain with the original author and contributors. See [FORK_NOTES.md](FORK_NOTES.md) for the change summary; the upstream history is preserved in [CHANGELOG.md](CHANGELOG.md).

## Differences from upstream

- The display name is now **BiliPai Personal** (BiliPai 个人版); the application ID is `io.github.u1363789447.bilipai` (TV: `io.github.u1363789447.bilipai.tv`). It can be installed alongside the original app, but app data is not shared.
- In-app update checks, release links, about-page links and the source URL in the user agreement now point to [1363789447/BiliPai](https://github.com/1363789447/BiliPai).
- The original author's online plugin marketplace and default registry are gone. Only bundled sample extensions and `registry.json` sources that you add yourself remain.
- Telegram channel/group entries were removed from Settings and onboarding.
- Sample skin catalogue URLs now point to this repository.
- Attribution, the contributor list and the optional donation entry to the original author are kept for GPLv3 compliance and basic courtesy. They do not affect app functionality.

## Features

| Feature | Details |
| --- | --- |
| Playback | DASH, quality selection, danmaku, gestures, speed controls, resume, background play and picture-in-picture |
| Audio mode | Immersive and vinyl layouts, lyrics, queues, sleep timer, system media controls and Android Auto |
| Widgets | Now-playing title, playback controls, audio resumption, Watch later and Search shortcuts |
| Subtitles and notes | Local subtitle import/export, styling and timing; private notes, timestamps and AI-summary drafts |
| Bangumi and live | Following, adaptive episode grids, large-screen layouts; live categories and danmaku |
| Feeds and messages | Followed creators, comments, replies, image previews and direct messages |
| Search and downloads | Video, creator and bangumi search; resumable downloads and local playback |
| Appearance | Material 3, Miuix, optional Liquid Glass, dynamic colors, configurable home grid and large-screen layouts |
| Extensions | Built-in samples, local and custom-registry plugins, DLNA / Google Cast and WebDAV backup |

Some quality tiers require login or account privileges. See the [system media guide (Chinese)](docs/wiki/SYSTEM_MEDIA.md) for widgets and Android Auto.

## Preview

<div align="center">

**Liquid Glass throughout the app**

Screenshots show Liquid Glass in a few parts of the app and come from the upstream project.

<img src="docs/images/screenshot-glass-1.png" height="400" alt="BiliPai Personal home" />
<img src="docs/images/screenshot-glass-2.png" height="400" alt="BiliPai Personal appearance settings" />
<img src="docs/images/screenshot-glass-3.png" height="400" alt="BiliPai Personal video detail" />
<img src="docs/images/screenshot-glass-4.png" height="400" alt="BiliPai Personal search" />

</div>

## Download and installation

This fork does not use the upstream Telegram release channel. Only install packages from this repository's [Releases](https://github.com/1363789447/BiliPai/releases), or build it yourself using the instructions below. The in-app update checker only queries Releases in this repository.

- Android 8.0+
- Sign in with a TV QR code, password, SMS code or imported cookies
- Allow installation from the source used to open the APK
- When installed alongside the original, login information, settings and caches are separate

## Plugins

Built-in plugins include sponsor skipping, ad filtering, Anime4K, danmaku, eye care and casting. Extension formats include:

- JSON / `.bp` rules: import by URL for content filtering and danmaku processing.
- `.bpx.js` / `.bpx.json` extensions (BPX v2): run in an isolated QuickJS process (no login cookies, exact domain allowlist, automatic circuit breaker) with fine-grained permissions across multiple host slots; P1 capabilities add declarative panels (`form`, `list`, `imageCard`, multi-level pages), `channel.feed`, `search.source` and `player.control`, plus a debug panel with execution/log views; installable via signed registries, local files, local `.zip` sticker packs or pasted source / preview links.
- `.bilipai.js` plugins: add content sources inside a QuickJS sandbox.
- `.bpskin` skin packs: import backgrounds, colours and selected motion assets without executing code.

**The default online plugin marketplace has been removed.** Plugin Center now only contains bundled sample extensions and `registry.json` sources that you add yourself. This fork never automatically queries or receives updates from the upstream plugin marketplace. Subscription content is cached locally so it stays viewable offline and after restarts (every source goes through the same TOFU key pinning and signature checks). Review source code and permissions before importing third-party extensions. In-repo references: [extension development guide](docs-site/reference/spec.md), [cookbook](plugins/bpx-cookbook/), [community registry template](plugins/community-registry/README.md) and [legacy JS plugin generator](plugins/tools/create-plugin.js).

## Recent changes

This fork has been synced to upstream `0.15.1` (693); the personal version is `0.15.1-personal.1` (694) and keeps all decoupling and renaming changes.

- Upstream 0.14.6: BPX v2 P1/P2 plugin capabilities and registry caching; danmaku density, intro/related reading positions and comment layout switching; search box clear-button alignment; annual report invite as a bottom bar.
- Upstream 0.14.7–0.15.1: built-in AI settings assistant and offline settings lookup, dual-engine comment filtering with on-demand downloads, official haptic track playback, global free-drag back gesture, unified liquid-glass contour and materials, live-area keyword blocking, dark wallpaper with blur/dim sliders, playback mute control, 4:3 covers via aid `cover43`, danmaku window object release fixes and more.

See [CHANGELOG.md](CHANGELOG.md) for the full history and [FORK_NOTES.md](FORK_NOTES.md) for fork-specific changes and maintenance notes.

## Build

Requires JDK 21 and Android SDK Platforms 37.0 and 37.2.

```bash
git clone https://github.com/1363789447/BiliPai.git
cd BiliPai
./gradlew :app:assembleDev
```

Miuix dependencies require GitHub Packages access. Set `gpr.user` and `gpr.key` in your local `~/.gradle/gradle.properties`, or use `GITHUB_ACTOR` and `GITHUB_TOKEN`. APKs are exported to `app/build/outputs/bilipai/dev/`. `app/google-services.json` is optional; Firebase is skipped when absent.

Release signing uses your own keystore. To build an installable release APK with the `Personal Build` workflow, configure `RELEASE_KEYSTORE_BASE64`, `RELEASE_STORE_PASSWORD`, `RELEASE_KEY_ALIAS` and `RELEASE_KEY_PASSWORD` in this repository's Secrets. `FCM` is optional. See [FORK_NOTES.md](FORK_NOTES.md) for the steps. The upstream `Build` workflow's automatic trigger is disabled here because its PerfGuard check already fails on the untouched upstream commit.

## Contributing

This is a personal fork. Please report issues in the [Issues](https://github.com/1363789447/BiliPai/issues) of this repository. Upstream contributors and history live at [jay3-yy/BiliPai](https://github.com/jay3-yy/BiliPai).

## Acknowledgements

- [Kotlin](https://kotlinlang.org/) — language and coroutines
- [Jetpack Compose](https://developer.android.com/jetpack/compose) — declarative UI framework
- [AndroidX Media3](https://github.com/androidx/media) — Media3 / ExoPlayer playback engine
- [FFmpeg](https://ffmpeg.org/) — audio decoding
- [Room](https://developer.android.com/training/data-storage/room) / [DataStore](https://developer.android.com/topic/libraries/architecture/datastore) — local data and preferences
- [Retrofit](https://github.com/square/retrofit) / [OkHttp](https://github.com/square/okhttp) — networking
- [Coil](https://github.com/coil-kt/coil) — image loading
- [Lottie](https://github.com/airbnb/lottie-android) — vector animation
- [MaterialKolor](https://github.com/jordond/MaterialKolor) — dynamic theme colors
- [Compose Rich Editor](https://github.com/MohamedRejeb/Compose-Rich-Editor) — rich text editing
- [DanmakuRenderEngine](https://github.com/bytedance/DanmakuRenderEngine) — danmaku rendering engine
- [BiliBili-API-collect](https://github.com/SocialSisterYi/bilibili-API-collect) — BiliBili API reference
- [大肥鱼消除计划](https://github.com/liyupi/dafeiyu-cleaner) — AI bot detection rules for comment sections
- [BiliFlashDrop](https://github.com/BilibiliSponsorBlock/plugin) — community sponsor-skip data and API, continuing the original [BiliBiliSponsorBlock](https://github.com/hanydd/BilibiliSponsorBlock) project
- [Miuix](https://github.com/compose-miuix-ui/miuix) — UI component library
- [Haze](https://github.com/chrisbanes/haze) — blur effects
- [PiliPlus](https://github.com/bggRGjQaUbCoE/PiliPlus) — overall app interaction reference
- [Bili Pilot](https://github.com/siwei-yuan/bili-pilot) — CDN routing reference
- [ITGSA SharedViewKit](https://gitee.com/itgsa_sharedviewkit/SharedViewDemo) — system-level video-card transition SDK and integration reference
- Xiaomi HyperOS system motion — motion parameter reference
- [jay3-yy/BiliPai](https://github.com/jay3-yy/BiliPai) and its contributors — the foundation of this project

See [third-party notices](THIRD_PARTY_NOTICES.md) for all other dependencies and sources.

## License and disclaimer

Licensed under [GPLv3](LICENSE). When distributing, provide the corresponding source code and retain copyright notices as required by the license. This fork's modifications are released under the same GPLv3 licence; see [FORK_NOTES.md](FORK_NOTES.md).

This is an unofficial client and is not affiliated with BiliBili. Content belongs to its respective rights holders. Follow applicable laws and platform rules. Login information is stored locally; usage statistics can be managed in Settings.

<div align="center">

<sub>Source version 0.15.1-personal.1 (694) · BiliPai Personal · Based on [jay3-yy/BiliPai](https://github.com/jay3-yy/BiliPai) · Maintained by [1363789447](https://github.com/1363789447)</sub>

</div>
