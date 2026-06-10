# Mobile Auto Test Kit

车载及移动设备自动化测试工具包，涵盖测试用例管理、ADB 设备交互、Excel 读取和可视化 HTML 报告生成。

## 功能概览

- **测试用例管理**：通过 Excel（`.xlsx`）编写和维护测试用例
- **ADB 设备检测**：自动探测 ADB 路径，查询连接的 Android 设备
- **崩溃日志采集**：抓取设备 logcat 中的异常/ANR/Crash 日志
- **可视化报告**：生成带样式的 HTML 测试报告，包含设备状态、用例列表和错误日志

## 技术栈

| 组件 | 版本 |
|------|------|
| Java | 1.8 |
| Maven | 3.6+ |
| EasyExcel | 3.3.2 |
| TestNG | 7.7.1 |
| SLF4J | 2.0.9 |

## 项目结构

```
mobile-auto-test-kit/
├── pom.xml
├── testcase.xlsx                              # 测试用例 Excel 文件
├── CreateExcel.java                           # 独立工具：快速生成示例 Excel
├── TestSimple.java                            # 独立工具：快速生成 HTML 报告
├── TestSimple.class                           # 编译产物
├── src/main/java/com/test/
│   ├── CreateExcel.java                       # (工程版) 生成 Excel 用例
│   ├── adbkit/
│   │   └── AdbLogUtil.java                    # ADB 命令封装、设备检测、日志抓取
│   ├── parser/
│   │   └── ExcelCaseParser.java               # EasyExcel 读取用例
│   ├── report/
│   │   └── TestReportGenerator.java           # HTML 测试报告生成
│   ├── runner/
│   │   └── AutoRunner.java                    # 主编排器：串联全部步骤
│   └── utils/
│       └── CommonUtils.java                   # 通用工具（时间格式化、空值判断）
└── target/                                    # Maven 构建输出
```

## 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.6+
- (可选) Android SDK Platform Tools，用于 ADB 设备交互

### 构建

```bash
mvn clean compile
```

### 运行自动化测试流程

```bash
mvn exec:java -Dexec.mainClass="com.test.runner.AutoRunner"
```

程序会依次执行：
1. 检测已连接的 Android 设备
2. 从 `testcase.xlsx` 读取测试用例
3. 抓取设备错误日志（需连接设备）
4. 生成带时间戳的 HTML 报告：`test-report-{yyyyMMdd-HHmmss}.html`

### 单独运行工具类

生成示例 Excel 用例文件：
```bash
javac CreateExcel.java && java CreateExcel
```

快速生成一份 HTML 报告：
```bash
javac TestSimple.java && java TestSimple
```

## 使用说明

### 编写测试用例

编辑 `testcase.xlsx`，按以下列结构填写：

| 用例编号 | 测试模块 | 测试场景 | 测试步骤 |
|----------|----------|----------|----------|
| TC001 | 车载中控-蓝牙连接 | 蓝牙耳机配对连接 | 进入蓝牙设置->搜索设备->选择耳机->确认配对 |

也可运行 `CreateExcel` 重新生成包含示例数据的用例文件。

### 运行测试

```bash
mvn test -Dtest=AutoRunner
```

### 生成的报告

HTML 报告包含：
- **统计卡片**：用例总数、已连接设备数、错误日志数、测试状态
- **设备信息**：`adb devices` 原始输出
- **用例列表**：按模块分组，每条用例显示编号、模块名、场景描述
- **错误日志**：来自 logcat 的异常/ANR/Crash 行

## 编码注意事项

所有文件 I/O 均显式指定 **UTF-8** 编码：

- `TestReportGenerator.java` 使用 `OutputStreamWriter` + `StandardCharsets.UTF_8`
- `AdbLogUtil.java` 读取 ADB 进程输出时指定 `StandardCharsets.UTF_8`
- `TestSimple.java` 使用 `OutputStreamWriter` 替代默认编码的 `FileWriter`

如果在 Windows 下运行旧版代码遇到中文乱码，请检查"控制面板 > 区域 > 管理 > 更改系统区域设置"中的"Beta: 使用 Unicode UTF-8"选项，或升级到已修复编码问题的当前版本。

## ADB 路径配置

`AdbLogUtil` 按以下优先级探测 ADB 路径：
1. 系统 PATH 中的 `adb`
2. `ANDROID_HOME` 环境变量下的 `platform-tools/adb.exe`
3. `ANDROID_SDK_ROOT` 环境变量下的 `platform-tools/adb.exe`

如需自定义路径，直接修改 `AdbLogUtil.possiblePaths` 数组。
