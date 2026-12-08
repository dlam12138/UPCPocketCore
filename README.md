> [!IMPORTANT]
> ## 关于 UPCPocket 开源项目参赛、AGPL-3.0 协议合规及部分接口闭源的声明
>
> 我们注意到最近金山杯校园AI大赛正在举办，与此同时，我们在此严肃声明：
>
> 开源项目 UPCPocket（GitHub 仓库：[https://github.com/dlam12138/UPCPocket](https://github.com/dlam12138/UPCPocket)）的原开发团队已报名参加本次比赛，参赛方向涵盖 14（食堂个人饮食管理）、16（古镇口卓越楼智能导航）、17（校园百事通统一查询服务）等赛道。
>
> 近期我们注意到部分参赛队伍计划基于 UPCPocket 进行修改后提交参赛。本项目采用 **AGPL-3.0（GNU Affero General Public License v3.0）** 开源协议，为保障开源生态、校园数据安全及比赛公平性，现作如下声明：
>
> 1. **必须保留版权与署名**：任何基于 UPCPocket 修改或衍生的作品，必须在代码仓库、软件界面及参赛申报材料中明确标注原作者及原项目链接，严禁抹除原版权声明或将原项目核心功能申报为自研成果。
> 2. **强制同协议开源**：AGPL-3.0 具有强传染性，所有二次开发后的衍生项目必须同样以 AGPL-3.0 协议公开全部源代码；即使仅通过网页、小程序或服务器端提供远程访问，同样触发完整开源义务。
> 3. **禁止违规闭源参赛**：未履行上述署名及开源义务即直接提交参赛的行为，构成对 AGPL-3.0 协议的违约与侵权。
> 4. **部分接口闭源说明**：接学校相关部门通知，因安全因素，原团队将对本项目中的部分接口进行闭源处理。请各相关开发者与参赛队伍注意接口及代码变更，遵守校园网络安全规定，切勿违规抓取、调用或传播未经授权的校内接口。
>
> 我们欢迎大家在遵守开源协议与校园安全规范的前提下进行技术交流。对于违反协议或存在抄袭、套壳行为的参赛作品，原团队将保留提交 Git 历史记录向比赛组委会申诉及追究相关责任的权利。
>
> **UPCPocket 开发团队**  
> **2026年12月8日**

当前公开源码仅保留公共接口骨架、公开引导及日期、距离和字符串匹配等通用计算工具。校内协议表单与解析、古镇口卓越楼房号解析和专有内部入口链接已闭源抽离。

本项目采用 [`AGPL-3.0-only`](LICENSE) 许可。衍生作品须保留原作者署名和原项目链接，并以同一协议公开全部源码。 [UPCPocket](https://github.com/dlam12138/UPCPocket) · [UPCPocketCore](https://github.com/dlam12138/UPCPocketCore)

# UPCPocketCore

UPCPocket Android 和 iOS 共用的 Kotlin Multiplatform 业务核心。

## 版本与分发

| 版本 | 内容 |
| --- | --- |
| [0.4.1](https://github.com/dlam12138/UPCPocketCore/releases/tag/v0.4.1) | AGPL-3.0-only，保留公共工具和引导，闭源接口保留签名 |
| [0.4.0](https://github.com/dlam12138/UPCPocketCore/releases/tag/v0.4.0) | 通讯录跨字段匹配与固定公开指引 |
| [0.3.0](https://github.com/dlam12138/UPCPocketCore/releases/tag/v0.3.0) | 校园地点搜索键、距离及楼层房号匹配 |
| [0.2.0](https://github.com/dlam12138/UPCPocketCore/releases/tag/v0.2.0) | 课表日期、教学周及作息查询 |
| [0.1.0](https://github.com/dlam12138/UPCPocketCore/releases/tag/v0.1.0) | 空闲教室与课表节次分组 |

三个模块共用同一个版本。下面的 `<maven-commit>` 使用该版本发布记录里的 Maven 工件提交。该地址允许匿名访问，并按提交固定工件内容。

```kotlin
exclusiveContent {
    forRepository {
        maven { url = uri("https://raw.githubusercontent.com/dlam12138/UPCPocketCore/<maven-commit>/maven") }
    }
    filter { includeGroup("io.github.dlam12138.upcpocket") }
}
```

在需要的 Android 模块或 iOS KMP 宿主的 `commonMain.dependencies` 中添加：

```kotlin
implementation("io.github.dlam12138.upcpocket:classroom:0.4.1")
implementation("io.github.dlam12138.upcpocket:schedule:0.4.1")
implementation("io.github.dlam12138.upcpocket:campus:0.4.1")
```

已发布的 0.1.0～0.4.0 工件继续按其原 MIT 许可分发。使用历史版本时，将坐标 `io.github.dlam12138.upcpocket:<模块名>:<版本>` 与对应发布记录的 Maven 工件提交一起固定，模块以该版本实际发布为准。

当前源码仅保留公共骨架、公开引导和通用计算工具。校内协议表单与解析、卓越楼房号解析和专有内部入口链接已闭源抽离。当前源码采用 `AGPL-3.0-only` 许可并保留 Android 上游 MIT 许可及版权声明。衍生作品须保留原作者署名和原项目链接，并以同一协议公开全部源码。 [项目许可](LICENSE) · [Android 上游 MIT 许可及版权声明](UPCPocket-Android-MIT.txt) · [UPCPocket](https://github.com/dlam12138/UPCPocket) · [UPCPocketCore](https://github.com/dlam12138/UPCPocketCore)

当前发布配置为每个 publication 附带 `license.txt` 和 `upstream-mit-license.txt`，JVM JAR 与 sources JAR 也包含两份许可。归档或分发 KLIB 时保留对应 POM、源码和两份许可附件。依赖解析还需要 Maven Central。

### 0.4.1 接入

将三个模块及 Maven 工件提交一起切换到 0.4.1 并重新编译宿主。课表日期、教学周、作息、节次、地点名、距离、通讯录匹配和场馆指引沿用 0.4.0 的公开行为。学习平台公开入口 `zhidao`、`weizhen`、`yuketang` 和 `ketangpai` 保持原值。

空闲教室协议和卓越楼房号解析调用会抛出异常，宿主应关闭相应功能入口。11 项闭源链接常量为空字符串，宿主应跳过空值。Kotlin 会将 `const val` 内联到宿主编译结果中，因此需要重新构建依赖 Core 的模块。

### 来源、复现与回退

在干净源码 commit 上使用 JDK 21、Python 3.9+、Xcode 和可用的 iOS arm64 模拟器，运行 `bash scripts/package-maven.sh /absolute/new/distribution`。脚本在同一次 wrapper 调用运行三个模块 JVM 和模拟器测试，并发布到同一 `maven/`。脚本检查十五个 publication 的元数据、引用文件和许可附件，生成 `SHA256SUMS`。在分发目录运行 `shasum -a 256 -c SHA256SUMS` 可校验。CI 在 PR、main、tag 和手动触发时生成分发树。本地存在与 `VERSION` 对应且指向实际源码 SHA 的 tag 时，`SOURCE.txt` 的 tag 状态为 `verified`。tag 触发的 CI 检查 tag 与源码是否匹配。

正式发布时，将与 `VERSION` 对应的源码 tag 指向通过验证的源码 commit，把分发树发布到 `maven` 分支，再在 release 中记录源码 SHA、tag、Maven 工件提交和校验清单。分发树中的 `SOURCE.txt` 记录源码 SHA、tag 和校验状态。CI 以只读权限运行。

从 0.4.0 回退到 0.3.0 时，同时恢复三个模块的 0.3.0 版本与对应 Maven 工件提交，并恢复调用 0.4.0 新增 API 前的端侧实现，重跑相关测试。

从 0.3.0 回退到 0.2.0 时，恢复两个旧模块的 0.2.0 版本及对应 Maven 工件提交，并恢复使用 campus API 之前的端侧适配器、移除 campus 依赖，再重跑相关测试。历史 0.1.0 和 0.2.0 tag 各自保留当时的源码与发布脚本，可按各自版本复现。

从 0.2.0 回退到 0.1.0 时，同时恢复 0.1.0 的 Maven 工件提交、两个模块的版本和对应适配器，再重跑协议测试。撤回某一模块时恢复该模块的原适配器并移除依赖。其他模块仍使用 Core 时保留仓库配置。 [双端接入与验收清单](docs/integration.md)

## 安全性说明

本仓库是面向 Android / iOS 宿主应用的共享 KMP 核心库，代码开源，仅提供通用计算工具、公开指引与闭源接口占位骨架（自 0.4.1 起已移除校内协议解析与私有端点），自身不直接持久化或向开发团队服务器上传用户账号凭据。在正常集成与未受干扰的运行环境下，核心库本身安全风险较低。

尽管如此，任何软件与依赖组件都无法承诺绝对“零风险”。开发团队会尽最大努力通过开源代码审查、固定不可变提交的 Maven 工件分发与 `SHA256SUMS` 校验等措施避免安全事故发生，并在发现问题后及时修复。

同时，终端应用的整体安全性仍然取决于宿主客户端、构建分发渠道及用户设备环境。**如遇到以下超出本核心库自身控制范围的情况，开发团队无法防御或阻止相关安全事故，也无法对此承担责任：**

- **设备已 Root 或越狱**：系统沙箱与密钥隔离机制可能被绕过，导致宿主应用内存或本地数据暴露。
- **木马病毒或恶意软件劫持**：例如终端设备感染木马、遭遇内存注入、Hook 框架、恶意插件或进程劫持。
- **网络与供应链劫持**：包括中间人/DNS/代理劫持，或使用了被篡改的第三方依赖镜像与非官方重打包客户端。
- **其他外部攻击**：包括操作系统、硬件或外部服务端自身存在的安全漏洞与被攻击情形。

**安全使用建议**：宿主集成方应固定官方仓库指定的不可变 Maven 工件提交并核对 `SHA256SUMS`；终端用户请务必从官方渠道获取客户端，并保持设备未 Root/未越狱且无恶意软件。

## 校园搜索与距离（0.3.0）

`com.upcpocket.core.campus.CampusPlaceNames.searchKey` 小写化后移除 Kotlin 空白和 `·()（）-`，不做 NFKC。`CampusDistance.meters` 接收调用方按原顺序计算的经纬度差和经度比例，`scaleBeforeHypot` 分别选择先乘每度 111195.0 米再求 hypot，或先求 hypot 再乘 111195.0；角度和比例的计算仍由调用方负责。

`FloorPlanRoomNumbers.matchOffsets` 保留公开签名。0.4.1 调用时抛出 `UnsupportedOperationException`，提示古镇口卓越楼房号解析已闭源。

地点名和距离规则依据 Android 的 MIT 实现。测试使用合成输入。App 各自分发地图 ODbL 数据、楼层资料及其署名。 [Android 地图源码](https://github.com/dlam12138/UPCPocket/blob/2c4977e1de63b4e07670379f690026cdfe76db7e/feature/campusmap/src/main/kotlin/com/upcpocket/app/campusmap/CampusMapData.kt) · [Android 上游 MIT 许可](UPCPocket-Android-MIT.txt) · [OpenStreetMap 数据许可](https://www.openstreetmap.org/copyright)

## 通讯录与公开指引（0.4.0）

`com.upcpocket.core.campus.DirectorySearch.allTermsMatch(terms, fields)` 对已由调用方处理的词与字段做大小写敏感的字面子串比较。每个词须完整命中至少一个字段，空词列表返回 true。规范化、校区过滤、排序及空查询行为由各端处理。

`SportsVenueGuides` 提供五个固定场馆指引字符串。`CampusPublicLinks` 保留全部 `const val String` 常量，0.4.1 保留九个公开门户和通用平台地址，已闭源的十一项入口常量均为空字符串。各 App 负责打开网页、登录和交互。使用三个模块时将 Maven 仓库固定到对应版本的同一工件提交。

实现依据 Android MIT 源码及其中记录的公开指引，iOS 用于核对现有契约。 [Android 通讯录搜索](https://github.com/dlam12138/UPCPocket/blob/9746851d3cb5828d5907626a0fcd078a0fecfd17/feature/directory/src/main/kotlin/com/upcpocket/app/directory/DirectoryData.kt) · [Android 场馆指引](https://github.com/dlam12138/UPCPocket/blob/9746851d3cb5828d5907626a0fcd078a0fecfd17/app/src/main/java/com/upcpocket/app/ui/official/GymReservationHandoff.kt) · [Android 上游 MIT 许可](UPCPocket-Android-MIT.txt)

## 空闲教室协议

`classroom` 保留空闲教室公开数据类型和方法签名。0.4.1 调用 `ClassroomProtocol.formFields` 或 `ClassroomProtocol.parseData` 时抛出 `ClassroomProtocolException`，提示校内协议实现已闭源。

### 历史 PoC：空闲教室候选（仅对应旧提交 250cd154d0165076be02ee3c08c72a2e3e111205）

使用 JDK 17 或更新版本、Kotlin 2.3.10 和 Gradle wrapper 8.13：

```sh
sh ./gradlew :classroom:jvmTest
sh ./gradlew :classroom:publishAllPublicationsToLocalCandidateRepository -PcoreMavenDir=/absolute/path/to/repository
```

省略 `coreMavenDir` 时发布到根目录 `build/local-candidate`。坐标为 `io.github.dlam12138.upcpocket:classroom:0.1.0-local.1`，含 JVM 和 iOS KMP 元数据及目标变体。POM 声明 MIT 许可，发布的 JAR 和 sources JAR 包含 `META-INF/LICENSE`；每个 Maven publication 还附带完整的 `license.txt` 工件，KLIB 随同 POM、源码和该许可证分发；消费者归档工件时须保留此 notice。使用空的候选仓可避免读取同坐标旧产物。

### 历史 PoC 的消费与撤回（旧提交）

在 Android 和 iOS 两个消费者各自的 `settings.gradle.kts` 的 `dependencyResolutionManagement.repositories` 中加入以下内容，路径指向同一个本机候选仓。内容过滤只允许该 group 从此仓解析：

```kotlin
exclusiveContent {
    forRepository {
        maven { url = uri("/absolute/path/to/repository") }
    }
    filter { includeGroup("io.github.dlam12138.upcpocket") }
}
```

在 Android 的 `feature/classroom/build.gradle.kts` 的 `dependencies` 中加入：

```kotlin
implementation("io.github.dlam12138.upcpocket:classroom:0.1.0-local.1")
```

在 iOS KMP 宿主 `shared/build.gradle.kts` 的 `commonMain.dependencies` 中加入相同的 `implementation`。JSON 类型通过 API 依赖暴露。历史适配器分别选择 `ANDROID` 或 `IOS`，保留各端的网络与错误处理。

撤回接入时恢复原协议适配器并移除 `classroom` 依赖。若其他 Core 模块还使用该候选仓，保留 settings 中的仓库声明，否则可一并移除。然后重新运行各端协议测试。正式版本的 Maven 地址见[版本与分发](#版本与分发)。

## 课表节次协议

`com.upcpocket.core.schedule.TimetablePeriods.consecutiveRanges` 接受单条课程的节次列表 `List<Int>`。合法输入至少有一项，每项在 `1..14` 内。函数将节次去重、升序排列并合并相邻值，返回 `List<IntRange>`，区间两端均包含。比如 `[6, 3, 2, 2]` 得到 `[2..3, 6..6]`。空列表或任一节次越界时返回 `null`。调用方仍可使用原列表的顺序和重复值。

Android 在 `TimetableProtocol.parseWeek` 中将无效数组及非整数映射到 `WEEK_PARSE_LESS_ARR`，将越界节次映射到 `WEEK_PARSE_PERIOD_RANGE`。区间长度之和和首段起节用于原有的重复、节次键和冗余字段诊断。iOS 在 `TimetableProtocol.readMeeting` 将无效节次映射到 `PocketError.PROTOCOL`，段起节用于生成现有课程 ID。两端各自保存 `sourcePeriods` 并构造课程模型。日期解析、教学周标签分词、校方 HTTP/CAS、缓存、存储和 UI 归属各 App。例如带空格的 `1 - 5周` 由 iOS 接受，Android 依本端规则判为无效。

Core 实现依据 Android 的 MIT 源码和双端契约编写。iOS 源码用于核对行为。Core 随工件附带项目 AGPL 许可及上游 MIT 许可和 `Copyright (c) 2026 3beuml` 声明。测试使用合成数据。 [Android 节次分组](https://github.com/dlam12138/UPCPocket/blob/b588cd8db28bd799d8041fc588c51d67224e3a19/feature/timetable/src/main/kotlin/com/upcpocket/app/timetable/TimetableProtocol.kt#L564-L575) · [Android 许可](https://github.com/dlam12138/UPCPocket/blob/b588cd8db28bd799d8041fc588c51d67224e3a19/LICENSE) · [Android 合成夹具出处](https://github.com/dlam12138/UPCPocket/blob/b588cd8db28bd799d8041fc588c51d67224e3a19/feature/timetable/src/test/resources/NOTICE.md) · [iOS 对照实现](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/d4a31bb07f6a351b6e71bd76226b7bb395911df7/shared/src/commonMain/kotlin/com/upcpocket/shared/timetable/TimetableProtocol.kt#L81-L108) · [上游 MIT 许可](UPCPocket-Android-MIT.txt)

### 0.2.0 日期、教学周与作息契约

`TimetableDates.parseDateParts` 只拆分未经隐式 trim 的 ASCII `yyyy-M-d` 形式，不验证日历日期；宿主负责真实日期解析。`isConsecutiveWeek` 检查原顺序恰好七个连续日序；`startsOnTeachingWeek` 按学期首日和正周数判断首日，并安全处理溢出。日序以 1970-01-01 为零，时区和错误映射由宿主处理。

`TimetableTeachingWeeks.expand` 接收宿主分词并移除单个末尾“周”后的词元，接受 ASCII 一至两位数字及 `-`、`~`、`—`、`－` 闭区间。它裁剪到 `1..totalWeeks`、去重排序；坏词、倒序或空词元列表返回 null，合法但全部越界返回空列表。两端保留各自空白分词和错误优先级。`TimetableBellTimes.timeForPeriod` 返回官方 1–12 节起止分钟，13、14 节无值；宿主保留实际课程时间优先和显示规则。

这些规则依据 MIT 许可的 [Android TimetableProtocol.kt](https://github.com/dlam12138/UPCPocket/blob/b588cd8db28bd799d8041fc588c51d67224e3a19/feature/timetable/src/main/kotlin/com/upcpocket/app/timetable/TimetableProtocol.kt) 与 [TimetableSchedule.kt](https://github.com/dlam12138/UPCPocket/blob/b588cd8db28bd799d8041fc588c51d67224e3a19/feature/timetable/src/main/kotlin/com/upcpocket/app/timetable/TimetableSchedule.kt) 编写，作息原始来源为学校 [作息时间通知](https://news.upc.edu.cn/info/1446/98819.htm)。iOS 仅用于对照。上游版权和许可见 [Android 上游 MIT 许可](UPCPocket-Android-MIT.txt)；测试使用合成数据。

### 历史 PoC：课表候选（仅对应旧提交 aa598af3a2cf0aeea440216352435f6dc8e46dcc）

坐标为 `io.github.dlam12138.upcpocket:schedule:0.1.0-local.1`。Core 使用 Kotlin `2.3.10`、Gradle Wrapper `8.13` 和 JVM target `17`。公共 API 只使用 Kotlin 标准库。该历史候选仓含根元数据、JVM JAR 和 `iosArm64`、`iosSimulatorArm64`、`iosX64` KLIB，以及 POM、源码和当时的 MIT `license.txt` 附件。JAR 内也包含当时的 `META-INF/LICENSE`。当前源码的许可和附件见[版本与分发](#版本与分发)。

在 Core 根目录使用一个新的候选仓路径。运行 iOS 模拟器任务需要装有 Xcode 和模拟器运行时的 Mac。

```sh
core_repo="$(mktemp -d "${TMPDIR:-/tmp}/upcpocket-core-schedule.XXXXXXXX")"
sh ./gradlew :schedule:jvmTest :schedule:iosSimulatorArm64Test \
    :classroom:jvmTest :classroom:iosSimulatorArm64Test
sh ./gradlew :schedule:publishAllPublicationsToLocalCandidateRepository \
    "-PcoreMavenDir=$core_repo"
```

### 历史 PoC 双端接入和撤回（旧提交）

在 Android `b588cd8db28bd799d8041fc588c51d67224e3a19` 与 iOS `d4a31bb07f6a351b6e71bd76226b7bb395911df7` 各建一个干净的独立 worktree，再选择一种接入方式。

- 使用本轮完整补丁时，Android 用 `build/schedule-validation.p9LumlGr/android-schedule.patch`，iOS 用 `build/schedule-validation.p9LumlGr/ios-schedule.patch`。这两个路径相对 Core 根目录，Windows 也可用验收附件解包后的 `android-schedule.patch`。在对应的干净 App worktree 将 `patch` 设为该文件的绝对路径，运行 `git apply --check "$patch"`，再运行 `git apply "$patch"`。补丁包含仓库配置、依赖、适配器和合成回归，候选仓路径由 `coreMavenDir` 提供。
- 手动接入时，在各 App 的 `settings.gradle.kts` 按空闲教室的 `exclusiveContent` 示例配置仓库。示例中的固定路径可以直接替换为本机候选仓，也可以从 Gradle 属性 `coreMavenDir` 读取以使用下方命令。Android 在 `feature/timetable` 的 `dependencies` 中、iOS 在 `shared` 的 `commonMain.dependencies` 中加入 `implementation("io.github.dlam12138.upcpocket:schedule:0.1.0-local.1")`。分别将 Android 的 `consecutiveGroups` 和 iOS 的 `groupPeriods` 替换为上述 Core 调用并应用各端错误映射。

上述仓库配置覆盖整个 `io.github.dlam12138.upcpocket` group。本轮候选仓只含 `schedule`。当同一个 App 同时依赖两个 Core 模块时，把 `classroom` 与 `schedule` 的根和各目标工件放在同一个候选仓，或按模块及其各目标变体配置互不重叠的仓库过滤。回退单个模块时保留另一个模块所需的仓库配置。

在 Windows Android worktree 中，`$CoreMavenRepo` 指向同一候选的本机副本。

```powershell
.\gradlew.bat :feature:timetable:dependencyInsight --configuration debugUnitTestRuntimeClasspath --dependency schedule "-PcoreMavenDir=$CoreMavenRepo"
.\gradlew.bat :feature:timetable:testDebugUnitTest --tests com.upcpocket.app.timetable.TimetableProtocolTest "-PcoreMavenDir=$CoreMavenRepo"
```

在 iOS worktree 中使用同一候选仓。

```sh
sh ./gradlew :shared:dependencyInsight --configuration jvmTestRuntimeClasspath \
    --dependency schedule "-PcoreMavenDir=$core_repo"
sh ./gradlew :shared:dependencyInsight --configuration iosSimulatorArm64CompileKlibraries \
    --dependency schedule "-PcoreMavenDir=$core_repo"
sh ./gradlew :shared:jvmTest --tests com.upcpocket.shared.timetable.TimetableRepositoryTest \
    :shared:iosSimulatorArm64Test --tests com.upcpocket.shared.timetable.TimetableRepositoryTest \
    "-PcoreMavenDir=$core_repo"
sh ./gradlew --no-daemon --max-workers=1 \
    '-Dorg.gradle.jvmargs=-Xmx3g -XX:MaxMetaspaceSize=768m' \
    :shared:assembleUPCPocketKitReleaseXCFramework "-PcoreMavenDir=$core_repo"
```

撤回本轮隔离适配时运行 `git apply --reverse --check "$patch"`，随后执行 `git apply --reverse "$patch"` 恢复原函数、依赖声明和候选仓配置。用相同的课表测试筛选器重跑测试，省略 `coreMavenDir`。若在其他 worktree 手动接入，恢复原节次分组和调用、移除 `schedule` 依赖，并在无其他 Core 依赖时移除候选仓声明。空闲教室候选可从 `feat/classroom-core-poc` 的 `250cd154d0165076be02ee3c08c72a2e3e111205` 复现，坐标为 `io.github.dlam12138.upcpocket:classroom:0.1.0-local.1`。

### 历史 PoC 实测覆盖（旧提交）

2026-12-04 发布自 Core `aa598af3a2cf0aeea440216352435f6dc8e46dcc`。本机记录在 `build/schedule-validation.p9LumlGr`，含 `maven/`、双端补丁、`maven-sha256.txt` 和测试日志。Windows 使用 Lody 附件中的 Maven 根与 JVM 工件副本，JAR SHA-256 已与 Mac 候选核对。已检查两份补丁均可反向应用。

| 验证环境 | 实测结果 |
| --- | --- |
| Core，Temurin `21.0.13.1`，Xcode `27.2` | `schedule` 在 JVM、iOS arm64 模拟器各通过 3 项。`classroom` 在同两目标各通过 7 项协议回归。 |
| Windows Android，SDK `36`，AGP `9.5.3`，Gradle `9.9.2`，JDK `21.0.12.1` | `:feature:timetable:testDebugUnitTest` 通过 30 项，包含 28 项原测试和 2 项合成回归。选中 `schedule-jvm:0.1.0-local.1` 和 `kotlinx-serialization-json-jvm:1.7.3`。 |
| macOS iOS 共享层，Gradle `8.13`，Xcode `27.2` | `TimetableRepositoryTest` 在 JVM、iOS arm64 模拟器各通过 7 项。解析到 `schedule-jvm` 和 `schedule-iossimulatorarm64` 的 `0.1.0-local.1`，JVM 解析到 `kotlinx-serialization-json-jvm:1.10.0`。`UPCPocketKit.xcframework` 含真机 arm64、模拟器 arm64/x86_64。 |

验证使用合成数据。待验证项为 `classroom` 与 `schedule` 的联合接入、iOS x86_64 模拟器运行、Swift App 与发布 APK 构建、最终分发包的许可附带、真机安装、签名和实际校园 HTTP/CAS。两端适配保存在独立验证检出中。
