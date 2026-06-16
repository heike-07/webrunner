# WebRunner

一款轻量级 Android 客户端，通过 WebView 将任意 Web 应用包装为原生 App。支持访问公网 Web 站点（如百度）、内网 Web 系统、本地开发服务等，方便在移动设备上访问和使用 Web 服务。

**作者**：heike07 / qwen3.7  
**版本**：1.0  
**协议**：MIT License

---

## 🎯 解决的痛点

### 为什么需要 WebRunner？

在企业开发和日常使用中，经常遇到以下场景：

1. **现有 Web 系统需要移动端入口**
   - 企业内部已有成熟的 Web 管理系统（ERP、CRM、OA等）
   - 需要快速提供 Android App 入口，而非重新开发原生应用
   - 希望员工像使用普通 App 一样访问系统

2. **Web 应用需要 App 化体验**
   - 浏览器访问缺少 App 的便捷性（需要记住网址、手动打开浏览器）
   - 需要独立的 App 图标和启动入口
   - 希望有更好的网络状态提示和错误处理

3. **快速验证 MVP**
   - 前端团队已开发好 Web 应用
   - 需要快速打包为 Android App 进行测试或演示
   - 不想投入 Android 原生开发资源

4. **特殊网络环境访问**
   - 需要访问内网 Web 服务（如 `http://192.168.1.100:8080`）
   - 需要访问公网 Web 站点（如 `https://www.baidu.com`）
   - 需要统一的 WebView 容器处理网络问题

**WebRunner 正是为解决这些痛点而设计** — 它就像一个"Web 应用壳"，可以将任何 Web 页面（无论是本地服务、内网系统还是公网站点）包装成 Android 原生 App，提供 App 级别的用户体验。

---

## ✨ 功能特性

- 📱 **WebView 套壳** — 将 Web 应用无缝包装为 Android 原生 App
- 🔄 **下拉刷新** — SwipeRefreshLayout 下拉刷新页面
- ⚡ **进度条** — 页面加载进度实时显示
- 🔙 **返回导航** — 硬件返回键支持页面后退
- 🌐 **服务器配置** — 可自定义服务器地址，适配不同网络环境
- 📶 **网络检测** — 无网络时显示错误页面，支持一键重试
- 🎨 **Material Design** — 现代化 UI 主题
- 📦 **轻量级** — APK 仅 4.3MB，无冗余依赖

---

## 📋 前置条件

### 1. Android SDK

安装 [Android Studio](https://developer.android.com/studio) 或单独安装 Android SDK：

```bash
# Android Studio 安装后，SDK 默认位置：
# Windows: C:\Users\<用户名>\AppData\Local\Android\Sdk
# macOS: ~/Library/Android/sdk
# Linux: ~/Android/Sdk
```

确保安装以下组件：
- **Android SDK Platform 34**
- **Android SDK Build-Tools 34**
- **Android SDK Platform-Tools**

### 2. JDK 17+

```bash
# 检查 Java 版本
java -version

# 推荐安装 JDK 17 或 21
# Windows: 从 https://adoptium.net/ 下载
# macOS: brew install openjdk@17
# Linux: sudo apt install openjdk-17-jdk
```

### 3. Gradle 8.13+

项目已包含 Gradle Wrapper，无需单独安装：

```bash
# 验证 Gradle
./gradlew --version
```

### 4. Web 服务（后端）

WebRunner 支持访问**任何 Web 服务**，包括但不限于：

- **公网 Web 站点**：如 `https://www.baidu.com`、`https://www.google.com`
- **本地 Web 服务**：如 `http://localhost:8080`、`http://127.0.0.1:3000`
- **内网 Web 系统**：如 `http://192.168.1.100:8080`（企业内网系统）
- **自建后端服务**：Flask、Spring Boot、Express、Django 等

**示例：使用 Flask 搭建本地服务（可选）**

如果你没有现成的 Web 服务，可以用 Flask 快速搭建一个测试服务：

```bash
# 安装 Flask
pip install flask

# 示例 Flask 应用 (app.py)
from flask import Flask
app = Flask(__name__)

@app.route('/')
def hello():
    return '<h1>Hello from Web!</h1>'

if __name__ == '__main__':
    # 允许外部访问（真机调试必须）
    app.run(host='0.0.0.0', port=5000, debug=True)
```

**示例：直接访问公网站点**

如果你只想测试访问公网站点，无需搭建任何服务，直接在 App 中配置：
```
https://www.baidu.com
```

---

## 🚀 快速开始

### 1. 克隆项目

```bash
git clone <repository-url>
cd webrunner
```

### 2. 配置 SDK 路径

编辑 `local.properties`（Android Studio 会自动生成）：

```properties
sdk.dir=C\:\\Users\\<用户名>\\AppData\\Local\\Android\\Sdk
```

### 3. 同步依赖

```bash
./gradlew build
```

### 4. 编译 Debug 版

```bash
./gradlew assembleDebug
```

APK 输出位置：`app/build/outputs/apk/debug/app-debug.apk`

### 5. 编译 Release 版

项目已配置签名，直接打包：

```bash
./gradlew assembleRelease
```

APK 输出位置：`app/build/outputs/apk/release/app-release.apk`

> ⚠️ **注意**：生产环境请替换 `app/release-key.jks` 为自有密钥，并修改 `app/build.gradle` 中的签名配置。

---

## 📱 使用方法

### 场景一：Android 模拟器调试

1. 启动 Android 模拟器（Android Studio → Tools → Device Manager）
2. 在电脑上启动 Web 服务（以 Flask 为例）：
   ```bash
   python app.py
   ```
3. 安装并运行 App：
   ```bash
   ./gradlew installDebug
   ```
4. App 默认访问 `http://10.0.2.2:5000`（模拟器中 `10.0.2.2` 映射到宿主机 `localhost`）

> 💡 **提示**：如果要访问公网站点，可以在 App 中直接配置 `https://www.baidu.com`

### 场景二：真机调试

1. 确保手机和电脑在同一局域网
2. 启动 Web 服务（**必须监听 0.0.0.0**）：
   ```python
   # Flask 示例
   app.run(host='0.0.0.0', port=5000)
   
   # Spring Boot 示例（application.properties）
   # server.address=0.0.0.0
   # server.port=8080
   ```
3. 查看电脑 IP：
   ```bash
   # Windows
   ipconfig
   
   # macOS/Linux
   ifconfig | grep inet
   ```
4. 将 APK 安装到手机：
   ```bash
   adb install app/build/outputs/apk/debug/app-debug.apk
   ```
5. 打开 App → 右上角菜单 → **服务器设置** → 输入 `http://<电脑IP>:5000`

> 💡 **提示**：如果要访问内网其他设备上的 Web 系统，直接输入该设备的 IP 和端口即可

### 场景三：使用预编译 APK

直接下载 [Releases](https://github.com/heike-07/webrunner/releases) 中的 APK，安装后按场景二配置服务器地址。

### 场景四：访问公网 Web 站点

如果你想将公网站点（如百度）包装为 App：

1. 安装 APK 到手机
2. 打开 App → 右上角菜单 → **服务器设置**
3. 输入 `https://www.baidu.com`
4. 保存后即可像使用普通 App 一样访问百度

> ⚠️ **注意**：部分网站可能因安全策略（如 CSP、X-Frame-Options）限制在 WebView 中加载

---

## 🔍 调试指南

### 1. 前端调试（WebView 调试）

WebRunner 已启用 WebView 调试模式，支持使用 Chrome DevTools 调试 Web 页面。

**步骤：**

1. **确保手机开启 USB 调试**
   - 手机 → 设置 → 关于手机 → 连续点击"版本号"7次 → 开启开发者模式
   - 设置 → 开发者选项 → 开启"USB 调试"

2. **连接手机到电脑**
   ```bash
   # 验证连接
   adb devices
   # 应该能看到你的设备
   ```

3. **在 Chrome 中打开调试页面**
   - 打开 Chrome 浏览器
   - 地址栏输入：`chrome://inspect/#devices`
   - 勾选"Discover USB devices"

4. **开始调试**
   - 在手机上打开 WebRunner App
   - Chrome 中会显示你的设备和当前加载的页面
   - 点击"inspect"即可打开 DevTools

**可以调试的内容：**
- Elements：查看和修改 DOM 结构
- Console：执行 JavaScript 代码，查看日志
- Network：查看网络请求
- Sources：断点调试 JavaScript
- Performance：性能分析
- Application：查看存储、缓存等

> 💡 **提示**：调试模式下可以在 Console 中执行 `document.title` 等命令测试页面

### 2. 页面显示调试

**常见问题及解决：**

#### 2.1 页面加载失败

**检查步骤：**
1. 确认 Web 服务已启动并可访问
   ```bash
   # 在电脑浏览器中测试
   curl http://<服务器IP>:<端口>
   ```

2. 检查手机网络
   - 确保手机和服务器在同一网络
   - 尝试用手机浏览器直接访问该地址

3. 查看 Logcat 日志
   ```bash
   # Android Studio 中查看 Logcat
   # 或命令行：
   adb logcat | grep -E "(WebView|WebRunner|chromium)"
   ```

#### 2.2 页面样式异常

**可能原因：**
- CSS 未完全加载
- 视口设置问题
- WebView 兼容性问题

**解决方法：**
```html
<!-- 确保 HTML 中包含 viewport 设置 -->
<meta name="viewport" content="width=device-width, initial-scale=1.0, maximum-scale=1.0, user-scalable=no">
```

#### 2.3 JavaScript 错误

**调试方法：**
1. 使用 Chrome DevTools（见上文）
2. 在页面中添加调试代码：
   ```javascript
   // 在 HTML 中添加
   <script>
     window.onerror = function(msg, url, line, col, error) {
       alert('Error: ' + msg + '\n' + url + ':' + line);
       return false;
     };
   </script>
   ```

### 3. 真机调试详细流程

#### 3.1 准备工作

**电脑端：**
```bash
# 1. 安装 ADB
# Windows: 下载 platform-tools
# macOS: brew install android-platform-tools
# Linux: sudo apt install adb

# 2. 验证安装
adb version

# 3. 启动 Web 服务（以 Flask 为例）
python app.py
```

**手机端：**
1. 开启开发者模式和 USB 调试（见上文）
2. 用 USB 线连接电脑
3. 允许 USB 调试授权（手机上会弹出对话框）

#### 3.2 安装和运行

```bash
# 方式一：命令行安装
adb install app/build/outputs/apk/debug/app-debug.apk

# 方式二：覆盖安装
adb install -r app/build/outputs/apk/debug/app-debug.apk

# 方式三：Android Studio 直接运行
# 点击 Run 按钮或按 Shift+F10
```

#### 3.3 配置服务器地址

1. 打开 App
2. 点击右上角菜单（⋮）→ **服务器设置**
3. 输入服务器地址：
   - 本地服务：`http://10.0.2.2:5000`（模拟器）或 `http://<电脑IP>:5000`（真机）
   - 内网服务：`http://192.168.x.x:8080`
   - 公网服务：`https://www.baidu.com`
4. 点击"保存"

#### 3.4 实时查看日志

**Android Studio Logcat：**
```bash
# 过滤 WebRunner 相关日志
adb logcat | grep -i webrunner

# 查看 WebView 相关日志
adb logcat | grep -E "(WebView|chromium|console)"

# 查看网络错误
adb logcat | grep -E "(ERR_|net::)"
```

**常见日志含义：**
- `WebView 加载完成` — 页面正常加载
- `net::ERR_CONNECTION_REFUSED` — 连接被拒绝，检查服务是否启动
- `net::ERR_NAME_NOT_RESOLVED` — DNS 解析失败，检查地址是否正确
- `net::ERR_TIMED_OUT` — 连接超时，检查网络或服务状态

#### 3.5 断点调试 App 代码

如果需要调试 Android 原生代码：

1. **Android Studio 打开项目**
2. **设置断点**：在 `MainActivity.java` 或 `ServerConfigActivity.java` 中点击行号左侧
3. **Debug 模式运行**：点击 Debug 按钮（🐞）或按 Shift+F9
4. **触发断点**：在手机上操作 App，触发相应代码
5. **查看变量**：在 Android Studio 中查看变量值、调用栈等

---

## 🛠️ 技术架构

### 项目结构

```
webrunner/
├── app/
│   ├── build.gradle                    # App 模块构建配置
│   ├── release-key.jks                 # 签名密钥（请替换）
│   ├── proguard-rules.pro              # ProGuard 混淆规则
│   └── src/main/
│       ├── AndroidManifest.xml         # 应用清单
│       ├── java/com/webrunner/
│       │   ├── MainActivity.java       # 主界面（WebView 容器）
│       │   └── ServerConfigActivity.java # 服务器设置页
│       └── res/
│           ├── layout/                 # 布局文件
│           │   ├── activity_main.xml
│           │   └── activity_server_config.xml
│           ├── menu/
│           │   └── main_menu.xml       # 右上角菜单
│           ├── drawable/               # 矢量图标
│           ├── values/                 # 字符串、颜色、主题
│           │   ├── strings.xml
│           │   ├── colors.xml
│           │   └── themes.xml
│           └── mipmap-*/               # 启动图标（适配多分辨率）
├── build.gradle                        # 项目级构建配置
├── settings.gradle                     # 项目设置
├── gradle.properties                   # Gradle 全局属性
├── gradlew                             # Gradle Wrapper 脚本
└── README.md                           # 本文件
```

### 核心技术栈

| 组件 | 技术 | 版本 |
|------|------|------|
| 语言 | Java | 8+ |
| 构建工具 | Gradle | 8.13 |
| Android SDK | compileSdk | 34 (Android 14) |
| 最低支持 | minSdk | 24 (Android 7.0) |
| WebView | Android WebView | 系统自带 |
| UI 框架 | Material Components | 1.9.0 |
| 下拉刷新 | SwipeRefreshLayout | 1.1.0 |
| 布局 | ConstraintLayout | 2.1.4 |
| 兼容库 | AndroidX AppCompat | 1.6.1 |

### 关键代码说明

**MainActivity.java** — WebView 容器
- 启用 JavaScript、DOM Storage、数据库存储
- 支持缩放、混合内容（HTTP/HTTPS）
- 自定义 UserAgent 追加 `WebRunner/1.0`
- 下拉刷新、进度条、错误页面处理

**ServerConfigActivity.java** — 服务器配置
- SharedPreferences 持久化服务器地址
- 输入校验（必须以 http:// 或 https:// 开头）
- 自动去除末尾斜杠

---

## ⚙️ 自定义配置

### 修改默认服务器地址

编辑 `app/src/main/java/com/webrunner/MainActivity.java`：

```java
// 可以是任何 Web 地址：
// - 本地服务：http://localhost:8080
// - 内网系统：http://192.168.1.100:8080
// - 公网站点：https://www.baidu.com
private static final String DEFAULT_URL = "https://www.baidu.com";
```

### 修改应用名称

编辑 `app/src/main/res/values/strings.xml`：

```xml
<string name="app_name">你的应用名</string>
```

### 修改主题颜色

编辑 `app/src/main/res/values/colors.xml`：

```xml
<color name="primary">#FF2196F3</color>       <!-- 主色调 -->
<color name="primary_dark">#FF1976D2</color>  <!-- 深色主色 -->
<color name="accent">#FFFF9800</color>        <!-- 强调色 -->
```

修改后执行 `./gradlew clean assembleRelease` 重新打包。

---

## 🔐 签名配置

项目已包含测试密钥，**生产环境请替换**：

1. 生成新密钥：
   ```bash
   keytool -genkeypair -v \
     -keystore app/my-release-key.jks \
     -keyalg RSA -keysize 2048 -validity 10000 \
     -alias my-key \
     -storepass <密码> -keypass <密码> \
     -dname "CN=YourName, OU=Dev, O=Org, L=City, ST=State, C=CN"
   ```

2. 修改 `app/build.gradle`：
   ```groovy
   signingConfigs {
       release {
           storeFile file('my-release-key.jks')
           storePassword '<密码>'
           keyAlias 'my-key'
           keyPassword '<密码>'
       }
   }
   ```

---

## 🐛 常见问题

### 1. Web 服务无法连接

**原因**：本地服务默认只监听 `127.0.0.1`  
**解决**：修改服务启动配置，监听 `0.0.0.0`

```python
# Flask 示例
app.run(host='0.0.0.0', port=5000)

# 其他框架请查阅对应文档
```

### 2. 防火墙拦截

**解决**：Windows 防火墙 → 允许应用通过 → 添加对应程序或开放端口
- Python/Flask：添加 Python 或开放 5000 端口
- Node.js/Express：添加 Node.js 或开放 3000 端口
- Java/Spring：添加 Java 或开放 8080 端口

### 3. HTTP 请求被阻止（Cleartext Traffic）

**原因**：Android 9+ 默认禁止 HTTP  
**解决**：已在 `AndroidManifest.xml` 中配置 `android:usesCleartextTraffic="true"`

### 4. Gradle 同步失败

**解决**：
- 检查网络连接（需访问 google() 和 mavenCentral()）
- 配置国内镜像（编辑 `build.gradle` 添加阿里云镜像）
- 删除 `.gradle` 和 `build` 目录后重试

---

## 📦 打包发布

### Debug 包（调试用）

```bash
./gradlew assembleDebug
# 输出：app/build/outputs/apk/debug/app-debug.apk
# 使用 debug 密钥签名，无需配置
```

### Release 包（发布用）

```bash
./gradlew assembleRelease
# 输出：app/build/outputs/apk/release/app-release.apk
# 使用 release-key.jks 签名
```

### 安装到设备

```bash
# 安装到已连接的设备/模拟器
adb install app/build/outputs/apk/release/app-release.apk

# 覆盖安装
adb install -r app/build/outputs/apk/release/app-release.apk
```

---

## 📝 更新日志

### v1.0 (2026-06-16)
- ✅ 初始版本发布
- ✅ 通用 Web 应用壳 — 支持任意 Web 页面（公网/内网/本地服务）
- ✅ 服务器地址配置
- ✅ 下拉刷新、进度条、错误处理
- ✅ Material Design 主题
- ✅ Release 签名打包

---

## 🤝 贡献

欢迎提交 Issue 和 Pull Request！

---

## 📄 许可证

MIT License © 2026 heike07 / qwen3.7

---

## 🔗 相关链接

- [Android 官方文档](https://developer.android.com/guide)
- [Gradle 构建工具](https://gradle.org/)
- [Material Design 组件](https://github.com/material-components/material-components-android)
