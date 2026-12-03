# 超迷足球 Android 独立测试版（原型 0.1.0）

这是一个原创、离线运行的足球经营游戏原型，不连接原版《超迷足球》或其服务器，不读取/修改原版账号，也不包含原版付费内容。

## 构建 APK
1. 在电脑安装 Android Studio（建议支持 Android Gradle Plugin 8.7.3 的版本）和 JDK 17。
2. 解压项目，Android Studio 选择 Open，打开本目录。
3. 等待 Gradle Sync 完成。
4. 选择 Build > Build Bundle(s) / APK(s) > Build APK(s)。
5. APK 通常生成在 `app/build/outputs/apk/debug/app-debug.apk`。

## 当前原型
- 独立首页与球队面板
- 本地金币、钻石存储
- 免费礼包、随机球员招募
- 球员强化：详情面板、等级、潜力、六项属性及金币消耗；强化后本地保存
- 简单比赛模拟和胜场记录
- WebView 本地加载，无网络权限

## 说明
当前交付的是可在 Android Studio 构建的源代码项目，不是已编译 APK。构建需要 Android SDK/Gradle 环境。
