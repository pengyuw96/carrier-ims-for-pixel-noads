# Carrier IMS · NoAds

适用于 Google Pixel 的非官方去广告版，基于 [ryfineZ/carrier-ims-for-pixel 3.9.1](https://github.com/ryfineZ/carrier-ims-for-pixel/tree/4312b5a9244a20444cccf5c4a5f763f6fd9d2ab5) 修改。感谢上游维护者和 [Mystery00/TurboIMS](https://github.com/Mystery00/TurboIMS) 的贡献。本项目独立维护和签名，与上游没有隶属关系。

[下载最新版 APK](https://github.com/pengyuw96/carrier-ims-for-pixel-noads/releases/latest) · [Apache 2.0 许可证](LICENSE)

## 安装和使用

适用于 Android 13 及以上的 ARM64 设备，主要面向 Pixel。安装 APK 后，按需启动 [Shizuku](https://shizuku.rikka.app/) 并单独授权。包名为 `io.github.vvb2060.ims.mod.noads`，可与原版共存，原版应用设置不会自动迁移。

保留 VoLTE、VoWiFi、VoNR、5G 显示、APN、备份和网络诊断功能。实际效果取决于设备、系统和运营商。修改前请备份配置并记录原始 APN。两个版本会修改同一套系统网络设置，请避免交替写入。部分更改可能持续生效，卸载前请按需恢复运营商默认值。

## 本版改动与隐私

- 删除广告请求、首页弹窗、商务合作及赞助支付相关逻辑。
- 删除自动检查更新、应用内下载安装及请求安装 APK 的权限。上游版本按钮仅在浏览器中打开原项目发布页。
- 仍保留联网权限。Shizuku 就绪后会检查联网验证地址。手动诊断网络出口会访问 ipapi.co、Google、TikTok 等站点，这些服务可以看到公网 IP。
- 应用可读取 SIM 信息并修改系统运营商配置。分享诊断日志前请检查敏感内容。应用内的 Issue 入口指向上游，改版相关问题请在[此仓库](https://github.com/pengyuw96/carrier-ims-for-pixel-noads/issues)反馈。

## 构建

使用 JDK 21、Android SDK 36 和 Build Tools 35.0.0。在本地配置自己的签名密钥。按照 signing.gradle 的要求设置 SIGN_KEY_STORE_FILE（绝对路径）、SIGN_KEY_STORE_PASSWORD、SIGN_KEY_ALIAS 和 SIGN_KEY_PASSWORD。如果存在 local.properties，请将这四项写入该文件，勿提交密钥或密码。

执行 `./gradlew :app:testReleaseUnitTest :app:assembleRelease`。Windows 下使用 gradlew.bat。APK 位于 app/build/outputs/apk/release/。自行签名的 APK 无法覆盖使用其他签名的同包名版本。

## 验证范围

首版通过 8 项单元测试、签名与对齐检查。尚未在 Pixel 真机上验证通话、数据连接和不同系统版本的兼容性。请自行评估授予 Shizuku 权限的风险。
