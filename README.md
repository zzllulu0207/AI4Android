# 安卓单词笔记本项目说明

## 1. 项目整体结构说明

本项目是一个标准的Android Studio项目结构，文件组织如下：

```
WordNotebook/
├── app/                                    # 应用模块目录
│   ├── build.gradle.kts                   # 应用模块的Gradle配置文件
│   ├── src/
│   │   └── main/
│   │       ├── AndroidManifest.xml        # Android清单文件，声明应用权限和Activity
│   │       ├── java/com/example/wordnotebook/
│   │       │   ├── MainActivity.kt        # 主Activity，核心业务逻辑
│   │       │   ├── Word.kt                # 单词数据模型类
│   │       │   ├── WordDatabaseHelper.kt  # SQLite数据库辅助类
│   │       │   └── WordAdapter.kt         # RecyclerView适配器
│   │       └── res/                       # 资源文件目录
│   │           ├── layout/
│   │           │   ├── activity_main.xml  # 主界面布局文件
│   │           │   └── item_word.xml      # 单词列表项布局文件
│   │           ├── values/
│   │           │   ├── strings.xml        # 字符串资源
│   │           │   ├── colors.xml         # 颜色资源
│   │           │   └── themes.xml         # 主题样式
│   │           └── drawable/
│   │               ├── item_word_background.xml  # 列表项背景
│   │               └── status_background.xml     # 状态标签背景
├── build.gradle.kts                       # 项目级Gradle配置文件
├── settings.gradle.kts                    # 项目设置文件
└── gradle.properties                      # Gradle属性配置

```

### 关键文件说明：

- **AndroidManifest.xml**: 定义应用包名、Activity、权限等基础配置
- **MainActivity.kt**: 主界面Activity，包含所有业务逻辑（添加单词、删除、更新状态等）
- **Word.kt**: 数据模型，定义单词的数据结构（id、word、status）
- **WordDatabaseHelper.kt**: 数据库操作类，封装SQLite的增删改查操作
- **WordAdapter.kt**: RecyclerView适配器，负责单词列表的显示
- **activity_main.xml**: 主界面布局，包含输入框、按钮、列表等控件
- **item_word.xml**: 单词列表项布局，每个单词的显示样式

---

## 2. 完整的布局文件（XML）代码

### 2.1 activity_main.xml（主界面布局）

布局文件位置：`app/src/main/res/layout/activity_main.xml`

已在上方代码中完整提供，采用LinearLayout垂直布局，包含：
- 标题TextView
- 输入框（TextInputLayout + TextInputEditText）
- 两个按钮（添加单词、清空全部）
- 分割线
- RecyclerView（单词列表）
- 空数据提示TextView

### 2.2 item_word.xml（单词列表项布局）

布局文件位置：`app/src/main/res/layout/item_word.xml`

已在上方代码中完整提供，采用LinearLayout布局，每个单词项包含：
- 单词文本和状态标签（第一行）
- 状态按钮和删除按钮（第二行）

---

## 3. 完整的Activity/Fragment核心逻辑代码（Kotlin）

### 主要Kotlin文件：

1. **MainActivity.kt** - 主Activity，核心业务逻辑
2. **Word.kt** - 数据模型类
3. **WordDatabaseHelper.kt** - 数据库操作类
4. **WordAdapter.kt** - RecyclerView适配器

所有Kotlin代码已在上述代码块中完整提供，包含详细的中文注释。

### 核心功能实现说明：

- **添加单词**: `handleAddWords()` 方法从输入文本中提取所有英文单词
- **查看列表**: `loadWords()` 方法从数据库加载单词并显示
- **更新状态**: `handleUpdateStatus()` 方法更新单词的四种状态（生词→记发音→记词义→掌握→循环）
- **删除单词**: `handleDeleteWord()` 方法删除单个单词
- **清空全部**: `handleClearAll()` 方法清空所有记录

---

## 4. 必要的资源配置

### 4.1 strings.xml（字符串资源）

文件位置：`app/src/main/res/values/strings.xml`

包含所有界面显示的文本字符串。

### 4.2 colors.xml（颜色资源）

文件位置：`app/src/main/res/values/colors.xml`

定义了应用的主题颜色、文本颜色、背景颜色等。

### 4.3 themes.xml（主题样式）

文件位置：`app/src/main/res/values/themes.xml`

定义了应用的主题样式，继承Material Components主题。

---

## 5. Android Studio中「创建项目→粘贴代码→运行APP」的详细步骤

### 步骤1：创建新项目

1. 打开Android Studio
2. 点击 `File` → `New` → `New Project`
3. 选择 `Empty Activity` 模板
4. 填写项目信息：
   - **Name**: `WordNotebook`
   - **Package name**: `com.example.wordnotebook`
   - **Save location**: 选择你的项目保存路径
   - **Language**: 选择 `Kotlin`
   - **Minimum SDK**: 选择 `API 26: Android 8.0 (Oreo)`
   - **Build configuration language**: 选择 `Kotlin DSL (build.gradle.kts)`
5. 点击 `Finish` 创建项目

### 步骤2：替换和添加文件

#### 2.1 替换build.gradle文件

1. 打开 `app/build.gradle.kts`，用本项目提供的 `app/build.gradle.kts` 内容替换
2. 在项目根目录的 `build.gradle.kts`，确认或替换为项目提供的版本

#### 2.2 添加Kotlin源代码文件

在 `app/src/main/java/com/example/wordnotebook/` 目录下创建以下文件：

- `Word.kt` - 复制提供的内容
- `WordDatabaseHelper.kt` - 复制提供的内容
- `WordAdapter.kt` - 复制提供的内容

然后打开 `MainActivity.kt`，用本项目提供的 `MainActivity.kt` 内容完全替换。

#### 2.3 替换布局文件

1. 打开 `app/src/main/res/layout/activity_main.xml`，用本项目内容替换
2. 创建新文件 `app/src/main/res/layout/item_word.xml`，复制提供的内容

#### 2.4 添加drawable资源

在 `app/src/main/res/drawable/` 目录下创建：

- `item_word_background.xml`
- `status_background.xml`

#### 2.5 替换资源文件

1. 打开 `app/src/main/res/values/strings.xml`，用本项目内容替换
2. 打开 `app/src/main/res/values/colors.xml`，用本项目内容替换或合并
3. 打开 `app/src/main/res/values/themes.xml`，确保主题名称为 `Theme.WordNotebook`

#### 2.6 更新AndroidManifest.xml

打开 `app/src/main/AndroidManifest.xml`，确保内容与本项目提供的版本一致（特别是Activity的configChanges属性，用于支持横竖屏切换）。

### 步骤3：同步Gradle

1. 点击Android Studio顶部工具栏的 `Sync Now` 或 `File` → `Sync Project with Gradle Files`
2. 等待Gradle同步完成（下载依赖）

### 步骤4：运行应用

1. 连接Android手机（开启USB调试）或启动AVD模拟器
2. 点击工具栏的绿色运行按钮 ▶️ 或按 `Shift + F10`
3. 选择目标设备（手机或模拟器）
4. 等待应用编译和安装完成
5. 应用会自动启动

### 步骤5：验证功能

- ✅ 输入英文文字，点击"添加单词"按钮，验证单词提取功能
- ✅ 查看单词列表是否正常显示
- ✅ 点击"设为XX"按钮，验证状态更新功能（生词→记发音→记词义→掌握）
- ✅ 点击"删除"按钮，验证删除功能
- ✅ 点击"清空全部"按钮，验证清空功能
- ✅ 测试横竖屏切换是否正常

---

## 6. 功能使用说明与注意事项

### 功能使用说明：

1. **添加单词**：
   - 在输入框中输入一段英文文字（可包含多行、标点符号等）
   - 点击"添加单词"按钮
   - 系统会自动提取所有英文单词（去除重复，转小写）
   - 新单词会添加到列表顶部

2. **查看单词列表**：
   - 所有单词按添加时间倒序显示（最新在前）
   - 每个单词显示当前状态（生词/记发音/记词义/掌握）
   - 如果列表为空，会显示空数据提示

3. **更新单词状态**：
   - 点击单词项的"设为XX"按钮
   - 状态按顺序循环：生词 → 记发音 → 记词义 → 掌握 → 生词（循环）
   - 状态标签颜色会同步更新

4. **删除单词**：
   - 点击单词项的"删除"按钮
   - 弹出确认对话框，确认后删除
   - 删除后列表自动刷新

5. **清空全部记录**：
   - 点击顶部的"清空全部"按钮
   - 弹出确认对话框（防止误操作）
   - 确认后清空所有单词记录

### 注意事项：

⚠️ **防重复点击**：所有按钮都有500毫秒的防重复点击保护，避免误操作导致的问题。

⚠️ **输入验证**：输入框为空时点击"添加单词"会提示用户输入内容。

⚠️ **异常处理**：所有数据库操作和关键逻辑都有try-catch异常捕获，避免APP闪退。

⚠️ **横竖屏兼容**：AndroidManifest中已配置`configChanges`，横竖屏切换时Activity不会重建，数据不会丢失。

⚠️ **数据持久化**：使用SQLite数据库存储，应用关闭后数据不会丢失。

⚠️ **版本兼容性**：最小SDK为26（Android 8.0），目标SDK为34（Android 14），已兼容Android 8.0至15的所有版本。

---

## 项目特点总结

✅ **纯Kotlin开发**，代码简洁规范  
✅ **XML布局**，界面美观整洁  
✅ **SQLite本地存储**，数据持久化  
✅ **完善的异常处理**，避免闪退  
✅ **防重复点击**，提升用户体验  
✅ **详细的中文注释**，易于维护  
✅ **横竖屏兼容**，适配性强  

---

**项目已就绪，可直接编译运行！如有问题，请检查Android Studio版本和Gradle配置。**
