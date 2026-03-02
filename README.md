# SocialConnect - 安卓简易社交应用

[![Platform](https://img.shields.io/badge/platform-Android-blue.svg)](https://developer.android.com/)
[![API](https://img.shields.io/badge/API-24%2B-brightgreen.svg)](https://android-arsenal.com/api?level=24)
[![License](https://img.shields.io/badge/license-MIT-blue.svg)](LICENSE)

一个简单易用的安卓社交应用，支持通讯录管理和即时聊天功能。

## 功能特性

- 📱 **通讯录管理**
  - 查看联系人列表
  - 添加新联系人
  - 搜索联系人
  - 显示最近消息和未读计数

- 💬 **即时聊天**
  - 一对一文字聊天
  - 消息时间戳
  - 自动回复模拟
  - 聊天历史记录

- 🎨 **Material Design 3**
  - 现代化 UI 设计
  - 流畅的动画效果
  - 响应式布局

## 技术栈

- **语言**: Java
- **架构**: MVVM (Model-View-ViewModel)
- **数据库**: Room (SQLite)
- **UI 组件**:
  - Material Components
  - RecyclerView
  - CardView
  - LiveData
  - ViewModel

## 项目结构

```
SocialConnect/
├── app/
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/com/socialconnect/
│   │   │   │   ├── activity/          # Activity 类
│   │   │   │   ├── adapter/           # RecyclerView 适配器
│   │   │   │   ├── dao/               # 数据访问对象
│   │   │   │   ├── database/          # 数据库配置
│   │   │   │   ├── model/             # 数据模型
│   │   │   │   ├── repository/        # 数据仓库
│   │   │   │   ├── viewmodel/         # ViewModel 类
│   │   │   │   └── SocialConnectApp.java
│   │   │   ├── res/                   # 资源文件
│   │   │   └── AndroidManifest.xml
│   │   ├── test/                      # 单元测试
│   │   └── androidTest/               # 仪器测试
│   └── build.gradle
├── build.gradle
├── settings.gradle
└── README.md
```

## 快速开始

### 环境要求

- Android Studio Hedgehog (2023.1.1) 或更高版本
- JDK 8 或更高版本
- Android SDK API 34

### 安装步骤

1. 克隆项目
```bash
git clone https://github.com/yourusername/SocialConnect.git
```

2. 在 Android Studio 中打开项目

3. 同步 Gradle 文件

4. 运行应用
   - 连接到 Android 设备或启动模拟器
   - 点击 Run 按钮

## 使用说明

### 添加联系人
1. 点击主界面右下角的「+」按钮
2. 输入联系人姓名和手机号
3. 点击「保存」

### 发送消息
1. 在联系人列表中点击任意联系人
2. 在消息输入框中输入内容
3. 点击发送按钮或按回车键

## 截图

| 主界面 | 聊天界面 | 添加联系人 |
|:------:|:--------:|:----------:|
| ![主界面](screenshots/main.png) | ![聊天](screenshots/chat.png) | ![添加](screenshots/add.png) |

## 许可证

本项目采用 MIT 许可证。详见 [LICENSE](LICENSE) 文件。

## 贡献

欢迎提交 Issue 和 Pull Request！

## 联系方式

如有问题或建议，请通过 GitHub Issues 联系。
