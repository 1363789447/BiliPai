# BiliPai 个人版 · 分支说明

本仓库是 [jay3-yy/BiliPai](https://github.com/jay3-yy/BiliPai) 的独立个人维护分支，维护者为 [1363789447](https://github.com/1363789447)。上游作者及贡献者保留了原作品的版权与署名；本分支的修改同样按 **GNU GPLv3** 发布，许可证见 [LICENSE](LICENSE)。

- 分支起点：上游 `main` 的 `e99326dd15bbffca47899d513a8682747a76859e`（0.14.5 / 686，2026-12-19）
- 当前个人版版本：`0.15.1-personal.1`（694），已同步上游 `2f6f85de9002241717951d2e9a894ff775eac366`（0.15.1 / 693，2026-12-23）
- 本地验证与发布均以本仓库为准；不会自动跟随上游更新，需要手动同步。

## 同步记录

| 个人版版本 | 上游基线 | 说明 |
| --- | --- | --- |
| `0.14.5-personal.1`（687） | `e99326d`（0.14.5 / 686） | 首个个人维护版：脱钩、更名、独立包名、独立构建流程 |
| `0.15.1-personal.1`（694） | `2f6f85d`（0.15.1 / 693） | 手动合并上游 0.14.6–0.15.1 的 51 个提交，保留全部脱钩改动 |

同步上游的方法：`git fetch upstream main && git merge upstream/main`，解决冲突后按需递增 `versionCode` 与 `versionName`，并检查没有把上游插件市场地址、官方公钥指纹或 Telegram 入口带回来。

合并上游时容易冲突的文件：`CHANGELOG.md`、`README.md`、`README_EN.md`、`app/build.gradle.kts`（版本号）、`BpxRegistryManager.kt`（上游会重新加回官方源默认值与公钥指纹）、`BpxInstallAuditSheet.kt`（信任标签文案）、`MiuixAboutContent.kt`（关于页的 Telegram/Twitter 入口）。

## 做了什么

1. **仓库脱钩**：本仓库不再是 GitHub fork 网络中的子仓库（Settings → Leave fork network），不会也不能再与上游自动同步。
2. **应用更名与独立包名**
   - 显示名：`BiliPai 个人版`（英文 `BiliPai Personal`，繁体 `BiliPai 個人版`）。
   - 手机/手表基座：`io.github.u1363789447.bilipai`；debug/dev 构建仍自动追加 `.debug` / `.dev`。
   - TV：`io.github.u1363789447.bilipai.tv`。
   - 与原版使用不同包名，可以并存安装；数据、登录状态与缓存互不共享。
3. **更新检查指向本仓库**
   - 客户端查询 `https://api.github.com/repos/1363789447/BiliPai/releases`。
   - 「前往下载」、测试版列表、镜像加速白名单与校验逻辑只接受本仓库的 Release 资源。
   - 不再检查、下载或安装上游作者的 Release。
4. **移除上游在线插件市场**
   - 删除了写死的 `jay3-yy.github.io/BiliPai-Plugins/registry.json`、官方公钥指纹与「官方源」特例。
   - 插件中心默认没有任何在线订阅源；仅保留随包内置示例扩展和用户自行添加的 `registry.json` 订阅源（仍执行 TOFU 公钥钉扎与签名校验）。
   - 上游 0.14.6 新增的订阅源缓存与状态流已保留；默认订阅源列表仍为空，缓存只针对用户自己添加的订阅源。
5. **移除 Telegram 与上游发布入口**
   - 设置页、使用须知/引导页、搜索入口中的 Telegram 频道/交流群已删除；发布声明与更新来源只指向本仓库。
   - 免责声明、用户协议、关于页和引导页中的仓库地址都改为 `https://github.com/1363789447/BiliPai`。
6. **示例皮肤资源改为本仓库地址**：`rovniced-skin-catalog.json` 中的 raw 地址指向本仓库。
7. **其它**
   - SponsorBlock 的 `Origin` 标识与本仓库保持一致。
   - `.github/workflows/Build.yml` 的 `appId` 更新为个人版包名；FCM 配置改为可选，没有 `FCM` Secret 时也能构建；仍支持发布签名。
   - 新增 `.github/workflows/PersonalBuild.yml`：不依赖上游的 `Build` 工作流与质量门禁，使用自己的签名密钥构建 APK，并在推送 `v*` 标签时发布到本仓库 Releases。
   - 上游的 `Build` 工作流在未改动的上游提交上就有 PerfGuard 失败（OversizedComposableDetectorTest、design-system 测试编译、29 条 lint 体积超限），因此已禁用其 push 自动触发；推荐使用 `Personal Build`。
   - 保留了上游署名、贡献者名单、历史 CHANGELOG、文档以及打赏/支持作者入口（自愿入口，不参与应用功能）。

## 仓库内仍会出现 `jay3-yy` 的地方

以下均为**署名或历史记录**，不是运行依赖：

- `LICENSE`、`THIRD_PARTY_NOTICES.md`、`CHANGELOG.md`、`docs/` 等历史文档；
- 关于页的开发者/贡献者名单与头像链接（GPLv3 下的合理署名）；
- 插件示例的作者元数据、内置示例的作者信息；
- 打赏入口与上游项目的链接。

应用运行时不再请求上游作者控制的更新接口、插件市场或 Telegram。

## 发布自己的更新

应用内更新器读取本仓库的 GitHub Releases。发布前步骤：

1. 修改 `app/build.gradle.kts` 的 `versionCode`（必须比设备上已安装版本的 `versionCode` 大）和 `versionName`，并在 `CHANGELOG.md` 写对应标题的发布说明。
2. 配置你自己的发布签名（只需一次，见下）。
3. 在 Actions 中手动运行 `Personal Build`（只构建并上传 Actions artifact，不创建 Release），或推送一个 `v*` 标签让 `Personal Build` 自动创建 GitHub Release 并上传 APK、`build-metadata.json`、`checksums.txt`。
4. 到本仓库 Releases 检查产物。已经安装了旧版本的手机会在「设置 → 检查更新」中发现它（前提是 `versionCode` 增大）。

### 发布签名（请自己保存 keystore）

在本地生成自己的 keystore（JDK 21 自带 `keytool`）：

```bash
keytool -genkeypair -v -keystore bilipai-personal-release.jks -alias bilipai -keyalg RSA -keysize 4096 -validity 10000
```

然后在 GitHub 仓库 Settings → Secrets and variables → Actions 配置：

| Secret | 含义 |
| --- | --- |
| `RELEASE_KEYSTORE_BASE64` | keystore 文件的 Base64 文本（单行） |
| `RELEASE_STORE_PASSWORD` | keystore 密码 |
| `RELEASE_KEY_ALIAS` | 上面生成时用的 alias，例如 `bilipai` |
| `RELEASE_KEY_PASSWORD` | 该 key 的密码（PKCS12 通常与 store 密码相同） |
| `FCM`（可选） | `google-services.json` 的 Base64；不配置则跳过 Firebase |

**务必把 keystore 与密码离线备份**：一旦丢失，后续新版本无法覆盖安装旧版本，只能卸载重装（会丢数据）。不要把它们提交到仓库。

## 边界与注意事项

- 本分支只解除了**对原作者仓库/服务的依赖**。B 站自身的 API、图片 CDN、第三方服务（SponsorBlock、音乐/歌词源、壁纸归档、RuoYi 等）不属于原作者，仍会被应用按功能需要访问；它们未来是否可用不由本分支决定。
- TV 与 Wear 版本同样改用独立包名；TV 的更新检查也已指向本仓库。Wear 仅改包名与显示名。
- 没有 Firebase 配置的新构建不会启用 FCM 推送，可使用应用内的 UnifiedPush 通道；这与原版未配置 google-services.json 时的行为相同。
- 已安装原版官方签名包的用户无法用自签名包直接覆盖；请先备份（设置里支持 WebDAV 备份），再自行决定是否卸载原版并安装个人版。
- 本分支不代表原作者；请勿把它当作上游官方发布。上游历史与版权信息请保留。

## 上游项目的版权

BiliPai 的原作者与贡献者名单见 [README.md](README.md) 的致谢、上游仓库的 git 历史以及 `app/src/main/java/com/android/purebilibili/feature/settings/ui/SettingsSections.kt` 中的 `AboutDevelopers`。本仓库的修改不改变这些原作者的权利。
