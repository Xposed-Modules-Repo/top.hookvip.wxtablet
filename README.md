<div align="center">
<h1>WeChatTablet</h1>

<a href="https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/stargazers"><img alt="GitHub stars" src="https://img.shields.io/github/stars/Xposed-Modules-Repo/top.hookvip.wxtablet?label=stars"></a>
<a href="https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/releases"><img alt="GitHub all releases" src="https://img.shields.io/github/downloads/Xposed-Modules-Repo/top.hookvip.wxtablet/total?label=Downloads"></a>
<a href="https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/releases/latest"><img alt="GitHub lastest release" src="https://img.shields.io/github/v/release/Xposed-Modules-Repo/top.hookvip.wxtablet"></a>

<a href="https://t.me/HookVipCl"><img alt="Telegram Channel" src="https://img.shields.io/badge/Telegram-频道-blue.svg?logo=telegram"></a>
<a href="https://t.me/HookVipChat"><img alt="Telegram Channel" src="https://img.shields.io/badge/Telegram-群组-blue.svg?logo=telegram"></a>

<p>在 Android 微信中启用平板模式的 Xposed 模块，支持国内版和 Google Play 版。</p>

<a href="README.en.md">English</a> · <a href="https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/releases/latest">下载最新版本</a>

</div>

## 模块功能

- 启用微信平板模式，在较新版本中显示平板登录按钮。
- 缓存适配结果，减少启动时重复调用 DexKit 的次数。
- 保留聊天页长按发送语音的原版布局。
- 支持微信 Tinker 热更新，升级或降级微信后会重新匹配适配信息。

## 安装与使用

需要 Android 8.1（API 27）及以上的 ARM 或 ARM64 设备，以及支持 Xposed API 93 及以上的框架。

1. 从 [Releases](https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/releases/latest) 下载并安装以 `-release.apk` 结尾的文件。
2. 在框架管理器中启用 WeChatTablet，将作用域设为微信（`com.tencent.mm`）。
3. 强行停止微信后重新打开。在登录界面查看平板登录选项。已登录用户无需为检查模块而退出账号。

## 适配范围

目标范围为微信 `8.0.40` 及以上版本。国内版和 Google Play 版的同一版本号可能对应不同构建。以下版本有测试记录。

- `8.0.40` `8.0.45` `8.0.49` `8.0.50` `8.0.53`
- `8.0.56` `8.0.57` `8.0.58` `8.0.60` `8.0.61`
- `8.0.62` `8.0.64` `8.0.66` `8.0.69` `8.0.70`
- `8.0.72` `8.0.74` `8.0.76` `8.0.77` `8.0.78`
- `8.0.79` `8.0.80` `8.0.81`

## 从源码构建

安装 JDK 21、Android SDK Platform 36 和 Build Tools 35.0.0。设置 `ANDROID_HOME` 指向 SDK 目录，或在项目根目录的 `local.properties` 中设置 `sdk.dir`。首次构建需要联网下载 Gradle 及依赖。

在项目根目录使用 Gradle Wrapper 构建调试版。

| 环境 | 命令 |
| --- | --- |
| Windows PowerShell | `.\gradlew.bat :app:assembleDebug` |
| Linux / macOS | `sh ./gradlew :app:assembleDebug` |

生成的 APK 位于 `app/build/outputs/apk/debug/`，文件名为 `WeChatTablet-<版本号>-debug.apk`。

## 维护与反馈

主要维护者为 [@lovejiuwu](https://github.com/lovejiuwu)。遇到兼容性问题时，请在 [Issues](https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/issues/new/choose) 中提供微信版本、安装渠道、模块和框架版本以及复现步骤。提交补丁前请阅读[贡献指南](CONTRIBUTING.md)。

## 致谢

| Name        | Link                                                      |
|-------------|-----------------------------------------------------------|
| YukiHookAPI | [YukiHookAPI](https://github.com/HighCapable/YukiHookAPI) |
| DexKit      | [DexKit](https://github.com/LuckyPray/DexKit)             |
| FastKV      | [FastKV](https://github.com/BillyWei01/FastKV)            |

## 许可证

WeChatTablet 采用 [MIT 许可证](LICENSE)。
