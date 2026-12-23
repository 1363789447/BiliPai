<div align="center">

<img src="docs/images/233娘.jpeg" height="96" alt="BiliPai 个人版" />

# BiliPai 个人版

**BiliPai 的独立个人维护分支 —— 原生、纯净、可扩展的第三方 BiliBili Android 客户端**

[简体中文](README.md) · [English](README_EN.md)

<img src="https://img.shields.io/badge/Source-0.15.1--personal.1%20%28694%29-007AFF?style=flat-square" alt="Source 0.15.1-personal.1 (694)" />
<img src="https://img.shields.io/badge/Android-8.0%2B-34C759?style=flat-square" alt="Android 8.0+" />
<img src="https://img.shields.io/badge/License-GPLv3-FF3B30?style=flat-square" alt="GPLv3" />

[构建](#构建) · [改动说明](FORK_NOTES.md) · [问题反馈](https://github.com/1363789447/BiliPai/issues)

</div>

> 本项目基于 [jay3-yy/BiliPai](https://github.com/jay3-yy/BiliPai)（GNU GPLv3）修改，是由 **1363789447** 独立维护的个人分支。它已与上游 fork 网络脱钩：不自动同步上游提交，也不再使用上游作者控制的更新检查、插件市场或 Telegram 渠道。原项目的版权与署名归原作者及贡献者所有。改动摘要见 [FORK_NOTES.md](FORK_NOTES.md)，上游历史更新日志保留在 [CHANGELOG.md](CHANGELOG.md)。

## 相对于上游的改动

- 应用显示名改为「BiliPai 个人版」；applicationId 改为 `io.github.u1363789447.bilipai`（TV 版为 `io.github.u1363789447.bilipai.tv`），可与原版并存安装，但应用数据不互通。
- 应用内更新检查、发布下载页、关于页链接与用户协议中的仓库地址只指向 [1363789447/BiliPai](https://github.com/1363789447/BiliPai)。
- 不再内置 jay3-yy 的官方插件市场与默认订阅源；只保留随包内置的示例扩展，以及用户自行添加的 `registry.json` 订阅源。
- 移除了设置页与引导页的 Telegram 频道/群组入口。
- 示例皮肤目录中的资源地址改指向本仓库。
- 按 GPLv3 与基本礼貌，保留了原作者的署名、贡献者名单与打赏入口；这些只是致谢/自愿入口，不影响应用功能。

## 主要功能

| 功能 | 说明 |
| --- | --- |
| 视频播放 | DASH、高清画质、弹幕、手势、倍速、播放记忆、后台播放与画中画 |
| 听视频 | 沉浸式与黑胶模式、歌词、队列、定时关闭、系统媒体控制与 Android Auto |
| 桌面小组件 | 当前标题、播放控制、音频续播，以及稍后再看与搜索快捷入口 |
| 字幕与笔记 | 本地字幕导入导出、样式与时间调整；私有笔记、时间点与 AI 总结草稿 |
| 番剧与直播 | 追番、自适应选集、大屏分栏与横屏布局；直播分区与实时弹幕 |
| 动态与消息 | 关注动态、评论回复、图片预览与私信 |
| 搜索与缓存 | 视频、UP 主与番剧搜索；离线下载、断点续传与本地播放 |
| 外观与布局 | Google Material 3、Miuix、可选液态玻璃与弹性动效、动态取色、首页规则网格与大屏布局 |
| 扩展能力 | 内置示例插件、本地/自定义订阅源扩展、DLNA / Google Cast 投屏、WebDAV 设置备份 |

部分画质需要登录或相应账号权限。外观、播放、弹幕与后台行为可在设置中调整。桌面小组件与车载入口见[系统媒体使用说明](docs/wiki/SYSTEM_MEDIA.md)。

## 界面预览

<div align="center">

**液态玻璃设计，贯穿全局**

截图仅展示部分界面下的液态玻璃效果。

<img src="docs/images/screenshot-glass-1.png" height="400" alt="BiliPai 个人版首页" />
<img src="docs/images/screenshot-glass-2.png" height="400" alt="BiliPai 个人版外观设置" />
<img src="docs/images/screenshot-glass-3.png" height="400" alt="BiliPai 个人版视频详情" />
<img src="docs/images/screenshot-glass-4.png" height="400" alt="BiliPai 个人版搜索" />

</div>

界面随版本、主题和设备尺寸有所不同。截图来自上游项目，仅用于展示界面效果。

## 下载与安装

本分支不使用上游的 Telegram 发布渠道。安装包只应来自本仓库的 [Releases](https://github.com/1363789447/BiliPai/releases)，或按下方[构建](#构建)说明自行编译。应用内「检查更新」也只查询本仓库的 Releases。

- 系统要求：Android 8.0+
- 登录方式：TV 扫码、密码、短信验证码或 Cookie 导入
- 安装 APK 时需允许对应来源安装应用
- 与原版同时安装时，两者的登录信息、设置与缓存互不共享

## 插件

内置插件覆盖空降助手、去广告、Anime4K、弹幕增强、夜间护眼、推荐与投屏等；扩展方式包括：

- JSON / `.bp` 规则：通过 URL 导入，用于内容过滤与弹幕处理等。
- `.bpx.js` / `.bpx.json` 外部扩展（BPX v2）：运行于独立进程 QuickJS 隔离沙盒（无登录 Cookie、精确域名白名单、连续异常自动熔断），支持详情伴侣、快捷菜单、播放器章节/字幕/弹幕轨道、首页透镜、评论净化与输入、内容管线与光学主题等挂载槽；新增声明式面板（`form`、`list`、`imageCard` 与多级页面）、`channel.feed`、`search.source` 与 `player.control` 等 P1 能力，以及执行记录/日志双视图调试面板；支持签名订阅源、本地文件、本地 `.zip` 表情包与粘贴源码/预览链接导入。
- `.bilipai.js` 插件：在 QuickJS 沙盒中扩展内容源，支持直播源、影视目录与网页抓取。
- `.bpskin` 皮肤包：导入背景、颜色与部分动效资源，不执行代码。

**默认在线插件市场已经移除。** 插件中心现在只包含随应用安装的内置示例扩展和用户自行添加的 `registry.json` 订阅源；本分支不会自动访问或接收上游插件市场的更新。订阅源内容会在本地缓存，离线或重启后仍可查看（所有来源都走 TOFU 公钥钉扎与签名校验）。导入第三方扩展前请审查源码与权限声明。仓库内参考：[外部扩展开发指南](docs-site/reference/spec.md)、[示例扩展食谱](plugins/bpx-cookbook/)、[独立社区源模板](plugins/community-registry/README.md) 与 [传统 JS 插件脚手架](plugins/tools/create-plugin.js)。

## 最近更新

本分支已同步上游 `0.15.1`（693），个人版版本为 `0.15.1-personal.1`（694），保留全部脱钩与更名改动。

- 上游 0.14.6：BPX v2 P1/P2 插件能力与订阅源缓存；弹幕密度、简介/相关推荐阅读位置与评论布局切换；搜索框清除按钮对齐；年度报告邀请改为底部轻量浮条。
- 上游 0.14.7–0.15.1：内置 AI 设置助手与离线设置速查、双引擎评论过滤与按需下载、跟随官方振动轨、全局自由拖拽返回、液态玻璃轮廓与材质统一、直播区域关键词屏蔽、深色壁纸与模糊/压暗调节、播放静音控制、4:3 封面按 aid 取 cover43、弹幕窗口对象释放等。

完整记录见 [CHANGELOG.md](CHANGELOG.md)，脱钩改动与维护说明见 [FORK_NOTES.md](FORK_NOTES.md)。

## 构建

构建需要 JDK 21，以及 Android SDK Platform 37.0 和 37.2。

```bash
git clone https://github.com/1363789447/BiliPai.git
cd BiliPai
./gradlew :app:assembleDev
```

Miuix 依赖从 GitHub Packages 获取，需在本机 `~/.gradle/gradle.properties` 配置 `gpr.user`、`gpr.key`（或设置 `GITHUB_ACTOR`、`GITHUB_TOKEN`）。APK 输出至 `app/build/outputs/bilipai/dev/`。`app/google-services.json` 为可选配置，缺失时跳过 Firebase。

个人版发布签名使用你自己的 keystore。若要通过 `Personal Build` 工作流构建并生成可安装的 release 包，请在本仓库 Secrets 中配置 `RELEASE_KEYSTORE_BASE64`、`RELEASE_STORE_PASSWORD`、`RELEASE_KEY_ALIAS`、`RELEASE_KEY_PASSWORD`（`FCM` 为可选项，不配置也能构建）。具体步骤见 [FORK_NOTES.md](FORK_NOTES.md)。上游的 `Build` 工作流因包含上游提交本身已有的 PerfGuard 失败项，已在本仓库禁用其自动触发。

## 参与贡献

这是个人维护分支，欢迎通过本仓库的 [Issues](https://github.com/1363789447/BiliPai/issues) 反馈问题。上游的贡献者与历史记录请见 [jay3-yy/BiliPai](https://github.com/jay3-yy/BiliPai)。

## 致谢

- [Kotlin](https://kotlinlang.org/) — 开发语言与协程
- [Jetpack Compose](https://developer.android.com/jetpack/compose) — 声明式 UI 框架
- [AndroidX Media3](https://github.com/androidx/media) — Media3 / ExoPlayer 播放引擎
- [FFmpeg](https://ffmpeg.org/) — 音频解码
- [Room](https://developer.android.com/training/data-storage/room) / [DataStore](https://developer.android.com/topic/libraries/architecture/datastore) — 本地数据与偏好存储
- [Retrofit](https://github.com/square/retrofit) / [OkHttp](https://github.com/square/okhttp) — 网络请求
- [Coil](https://github.com/coil-kt/coil) — 图片加载
- [Lottie](https://github.com/airbnb/lottie-android) — 矢量动画
- [MaterialKolor](https://github.com/jordond/MaterialKolor) — 动态主题配色
- [Compose Rich Editor](https://github.com/MohamedRejeb/Compose-Rich-Editor) — 富文本编辑
- [DanmakuRenderEngine](https://github.com/bytedance/DanmakuRenderEngine) — 弹幕渲染引擎
- [BiliBili-API-collect](https://github.com/SocialSisterYi/bilibili-API-collect) — B 站 API 文档
- [大肥鱼消除计划](https://github.com/liyupi/dafeiyu-cleaner) — 评论区 AI 挂机账号识别规则
- [BiliFlashDrop](https://github.com/BilibiliSponsorBlock/plugin) — 空降助手社区数据与 API，延续自 [原版 BiliBiliSponsorBlock](https://github.com/hanydd/BilibiliSponsorBlock)
- [Miuix](https://github.com/compose-miuix-ui/miuix) — 界面组件库
- [Haze](https://github.com/chrisbanes/haze) — 毛玻璃效果
- [PiliPlus](https://github.com/bggRGjQaUbCoE/PiliPlus) — 全局应用交互参考
- [Bili Pilot](https://github.com/siwei-yuan/bili-pilot) — CDN 选线参考
- [金标联盟（ITGSA）SharedViewKit](https://gitee.com/itgsa_sharedviewkit/SharedViewDemo) — 视频卡片系统级转场 SDK 与接入参考
- 小米澎湃 OS 系统动效 — 卡片运动参数参考
- [jay3-yy/BiliPai](https://github.com/jay3-yy/BiliPai) 及其贡献者 — 本项目的基础

其余依赖与来源见 [第三方声明](THIRD_PARTY_NOTICES.md)。

## 许可证与声明

本项目采用 [GPLv3](LICENSE)。分发时请遵守许可证，提供对应源代码并保留版权声明。本分支的修改同样以 GPLv3 发布；修改说明见 [FORK_NOTES.md](FORK_NOTES.md)。

本项目为非官方客户端，与 BiliBili 无隶属关系。内容版权归对应权利方所有，使用时请遵守相关法律法规与平台规则。登录信息保存在本地；使用统计可在设置中管理。

<div align="center">

<sub>源码版本 0.15.1-personal.1（694） · BiliPai 个人版 · 基于 [jay3-yy/BiliPai](https://github.com/jay3-yy/BiliPai) · 维护者 [1363789447](https://github.com/1363789447)</sub>

</div>
