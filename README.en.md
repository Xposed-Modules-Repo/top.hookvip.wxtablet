<div align="center">
<h1>WeChatTablet</h1>

<a href="https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/stargazers"><img alt="GitHub stars" src="https://img.shields.io/github/stars/Xposed-Modules-Repo/top.hookvip.wxtablet?label=stars"></a>
<a href="https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/releases"><img alt="GitHub all releases" src="https://img.shields.io/github/downloads/Xposed-Modules-Repo/top.hookvip.wxtablet/total?label=Downloads"></a>
<a href="https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/releases/latest"><img alt="GitHub lastest release" src="https://img.shields.io/github/v/release/Xposed-Modules-Repo/top.hookvip.wxtablet"></a>

<a href="https://t.me/HookVipCl"><img alt="Telegram Channel" src="https://img.shields.io/badge/Telegram-频道-blue.svg?logo=telegram"></a>
<a href="https://t.me/HookVipChat"><img alt="Telegram Channel" src="https://img.shields.io/badge/Telegram-群组-blue.svg?logo=telegram"></a>

<p>An Xposed module that enables tablet mode in WeChat for Android, including the Chinese and Google Play builds.</p>

<a href="README.md">简体中文</a> · <a href="https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/releases/latest">Download the latest release</a>

</div>

## Features

- Enables tablet mode and shows the tablet login option on newer WeChat versions.
- Caches compatibility data to reduce repeated DexKit searches at startup.
- Keeps the original press-and-hold voice message layout in chats.
- Handles Tinker hot updates and checks compatibility when the WeChat version changes.

## Installation

Use an ARM or ARM64 device running Android 8.1 (API 27) or later and a framework that supports Xposed API 93 or later.

1. Download and install the file ending in `-release.apk` from [Releases](https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/releases/latest).
2. Enable WeChatTablet in your framework manager and select WeChat (`com.tencent.mm`) as its scope.
3. Force stop WeChat and reopen it. The tablet option appears on the login screen. If you are already signed in, you can stay signed in.

## Compatibility

WeChatTablet targets WeChat `8.0.40` and later. Chinese and Google Play builds can differ even when they share a version number. The following versions have been tested.

- `8.0.40` `8.0.45` `8.0.49` `8.0.50` `8.0.53`
- `8.0.56` `8.0.57` `8.0.58` `8.0.60` `8.0.61`
- `8.0.62` `8.0.64` `8.0.66` `8.0.69` `8.0.70`
- `8.0.72` `8.0.74` `8.0.76` `8.0.77` `8.0.78`
- `8.0.79` `8.0.80` `8.0.81`

## Build from source

Install JDK 21, Android SDK Platform 36 and Build Tools 35.0.0. Set `ANDROID_HOME` to the SDK directory or set `sdk.dir` in `local.properties` at the repository root. The first build needs internet access to download Gradle and dependencies.

Run the Gradle Wrapper from the repository root.

| Environment | Command |
| --- | --- |
| Windows PowerShell | `.\gradlew.bat :app:assembleDebug` |
| Linux / macOS | `sh ./gradlew :app:assembleDebug` |

The debug APK is written to `app/build/outputs/apk/debug/WeChatTablet-<version>-debug.apk`.

## Maintenance and feedback

[@lovejiuwu](https://github.com/lovejiuwu) is the primary maintainer. When [reporting a problem](https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/issues/new/choose), include your WeChat version and distribution, module and framework versions, and steps to reproduce. See the [contribution guide](CONTRIBUTING.md) for patch submissions.

## Acknowledgments

| Name        | Link                                                      |
|-------------|-----------------------------------------------------------|
| YukiHookAPI | [YukiHookAPI](https://github.com/HighCapable/YukiHookAPI) |
| DexKit      | [DexKit](https://github.com/LuckyPray/DexKit)             |
| FastKV      | [FastKV](https://github.com/BillyWei01/FastKV)            |

## License

WeChatTablet is licensed under the [MIT License](LICENSE).
