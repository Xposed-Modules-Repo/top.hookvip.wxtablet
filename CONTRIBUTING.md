# 参与 WeChatTablet · Contributing

## 报告兼容性问题

先搜索[已有问题](https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/issues)。如果同一微信版本已有报告，可以在原帖补充不同渠道或设备上的复现结果。

新建 [Issue](https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/issues/new/choose) 时，请说明从哪一步开始出现异常。若问题出现在升级后，请同时写出上一个可用版本。日志只需截取与问题相关的几行，删除账号、聊天内容、设备标识、令牌和登录二维码。

## 提交修改

1. 从最新的 `master` 创建分支，一次处理一个问题。
2. 按 [README](README.md#从源码构建) 生成调试版 APK。修改兼容逻辑时，在受影响的微信版本上复现问题并验证修复。条件允许时，再检查一个之前可用的版本。
3. 向 `master` 提交 Pull Request，说明改动原因、关联 Issue、验证环境和结果。列出尚未验证的渠道或版本。请将本机配置、签名文件和构建产物留在本地。

## Report a compatibility issue

Search [existing issues](https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/issues) first. If someone has reported the same issue, add any new findings from a different device or distribution to that thread.

When [opening an issue](https://github.com/Xposed-Modules-Repo/top.hookvip.wxtablet/issues/new/choose), identify the first step that fails and the last working version if known. Share only relevant log lines. Remove account details, messages, device identifiers, tokens and login QR codes.

## Submit a patch

1. Branch from the latest `master` and keep each patch focused on one problem.
2. [Build the debug APK](README.en.md#build-from-source). For compatibility fixes, reproduce the problem and verify the fix on the affected WeChat build. If possible, also check a previously working version.
3. Open a pull request against `master`. Explain the change, link any relevant issue and describe what you tested, including any untested versions or distributions. Keep local settings, signing files and build outputs out of the patch.
