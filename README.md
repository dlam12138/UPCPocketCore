# UPCPocketCore

UPCPocket Android 和 iOS 共用的 Kotlin Multiplatform 业务核心。

## 0.1.0 使用与分发

两个模块共用版本 `0.1.0`，坐标为 `io.github.dlam12138.upcpocket:classroom:0.1.0` 和 `io.github.dlam12138.upcpocket:schedule:0.1.0`。下面的 `<maven-commit>` 使用对应版本发布记录里的 Maven 工件提交。该地址允许匿名访问，并按提交固定工件内容。 [0.1.0 发布记录](https://github.com/dlam12138/UPCPocketCore/releases/tag/v0.1.0)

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
implementation("io.github.dlam12138.upcpocket:classroom:0.1.0")
implementation("io.github.dlam12138.upcpocket:schedule:0.1.0")
```

该仓同时包含两个模块的根元数据、JVM 和三个 iOS 变体、源码及完整 MIT 许可附件。分发时保留 POM、源码和 `license.txt`；App 或框架随包附上完整 [LICENSE](LICENSE)。依赖解析还需要 Maven Central。模块职责、错误映射和来源见下方说明。

### 来源、复现与回退

在干净源码 commit 上使用 JDK 21、Xcode 和可用的 iOS arm64 模拟器，运行 `bash scripts/package-maven.sh /absolute/new/distribution`。脚本在同一次 wrapper 调用运行两模块 JVM 和模拟器测试并发布到同一 `maven/`，检查十个 publication、许可附件并生成 `SHA256SUMS`。在分发目录运行 `shasum -a 256 -c SHA256SUMS` 可校验。CI 在 PR、main、tag 和手动触发时生成同样的分发树；当本地存在与 `VERSION` 对应且指向实际源码 SHA 的 tag 时，`SOURCE.txt` 的 tag 状态为 `verified`；其他构建为 `not-verified`。tag 触发的 CI 必须使用该匹配 tag，否则失败。未验证的产物不应冒充正式 tag 发布。

正式发布时应将源码 tag `v0.1.0` 指向通过验证的源码 commit，将分发树发布到 `maven` 分支，并在 release 中记录源码 SHA、tag、Maven 内容 commit 和校验清单。分发树中的 `SOURCE.txt` 记录源码 SHA、tag 和校验状态；Maven 内容 commit 在提交分发树后产生，须在 release 中记录。CI 不写远端。消费方回退时恢复此前固定的 Maven commit 与版本，或恢复各端原适配器并移除依赖；若另一模块仍使用 Core，保留仓库配置。重跑对应协议测试。

### 首轮执行清单

- 在干净 commit 上运行 CI，确认 `v0.1.0` tag 构建的来源和全部校验通过。
- 协调者核对分发树、发布到 Maven 分支并记录内容 commit，在 release 关联源码与清单。
- 两端固定该内容 commit，用合成数据联合验证两个模块，核对 App 或框架归档中的许可。校园服务与真机安装按各 App 的验收流程执行。

## 空闲教室协议

`classroom` 提取空闲教室的表单字段及成功响应 `d` 的解析。HTTP、包络、日期、缓存、过滤和 UI 留在调用方。`all` 是目录，`js` 是所选各节均空闲的交集。调用方先验证和规范化日期，iOS 还须 trim 楼名并拒绝控制字符。表单编码由调用方负责。格式错误抛出不含原响应的 `ClassroomProtocolException`。

实现基于 MIT 许可的 [UPCPocket Android 空闲教室协议](https://github.com/dlam12138/UPCPocket/blob/b588cd8db28bd799d8041fc588c51d67224e3a19/feature/classroom/src/main/kotlin/com/upcpocket/app/data/classroom/FreeClassroomRepository.kt)，固定基线 commit `b588cd8db28bd799d8041fc588c51d67224e3a19`；完整原许可证和版权声明见 [LICENSE](LICENSE)。iOS 兼容语义依据其现有契约推导。`ANDROID` 保留全局码匹配和文本原值，`IOS` 校验码所属楼并规范化文本。

### 历史 PoC：空闲教室候选（仅对应旧提交 250cd154d0165076be02ee3c08c72a2e3e111205）

使用 JDK 17 或更新版本、Kotlin 2.3.10 和 Gradle wrapper 8.13：

```sh
sh ./gradlew :classroom:jvmTest
sh ./gradlew :classroom:publishAllPublicationsToLocalCandidateRepository -PcoreMavenDir=/absolute/path/to/repository
```

省略 `coreMavenDir` 时发布到根目录 `build/local-candidate`。坐标为 `io.github.dlam12138.upcpocket:classroom:0.1.0-local.1`，含 JVM 和 iOS KMP 元数据及目标变体。POM 声明 MIT 许可，发布的 JAR 和 sources JAR 包含 `META-INF/LICENSE`；每个 Maven publication 还附带完整的 `license.txt` 工件，KLIB 随同 POM、源码和该许可证分发；消费者归档工件时须保留此 notice。使用空的候选仓可避免读取同坐标旧产物。

### 消费与撤回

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

在 iOS KMP 宿主 `shared/build.gradle.kts` 的 `commonMain.dependencies` 中加入相同的 `implementation`。JSON 类型通过 API 依赖暴露。适配器分别选择 `ANDROID` 或 `IOS`，并保持原有网络和包络处理：Android 的 `e` 非零或不可解析沿用原 `IOException` 分支；iOS 的 `schoolData(authenticated = false)` 对缺失或非法 `e` 映射 `PROTOCOL`、非零 `e` 映射 `UPSTREAM`。Core 的格式异常应映射为各端原格式错误。

撤回接入时恢复原协议适配器并移除 `classroom` 依赖。若其他 Core 模块还使用该候选仓，保留 settings 中的仓库声明，否则可一并移除。然后重新运行各端协议测试。本仓不发布远端。

## 课表节次协议

`com.upcpocket.core.schedule.TimetablePeriods.consecutiveRanges` 接受单条课程 `lessArr` 解析后的 `List<Int>`。合法输入至少有一项，每项在 `1..14` 内。函数将节次去重、升序排列并合并相邻值，返回 `List<IntRange>`，区间两端均包含。比如 `[6, 3, 2, 2]` 得到 `[2..3, 6..6]`。空列表或任一节次越界时返回 `null`。调用方仍可使用原列表的顺序和重复值。

Android 在 `TimetableProtocol.parseWeek` 中将无效数组及非整数映射到 `WEEK_PARSE_LESS_ARR`，将越界节次映射到 `WEEK_PARSE_PERIOD_RANGE`。区间长度之和和首段起节用于原有的重复、节次键和冗余字段诊断。iOS 在 `TimetableProtocol.readMeeting` 将无效节次映射到 `PocketError.PROTOCOL`，段起节用于生成现有课程 ID。两端各自保存 `sourcePeriods` 并构造课程模型。日期、教学周标签、校方 HTTP/CAS、缓存、存储和 UI 归属各 App。例如带空格的 `1 - 5周` 由 iOS 接受，Android 依本端规则判为无效。

Core 实现依据 Android 的 MIT 源码和双端契约编写。iOS 源码用于核对行为。Core 随工件附带完整 MIT 许可及 `Copyright (c) 2026 3beuml` 声明。测试使用合成数据。 [Android 节次分组](https://github.com/dlam12138/UPCPocket/blob/b588cd8db28bd799d8041fc588c51d67224e3a19/feature/timetable/src/main/kotlin/com/upcpocket/app/timetable/TimetableProtocol.kt#L564-L575) · [Android 许可](https://github.com/dlam12138/UPCPocket/blob/b588cd8db28bd799d8041fc588c51d67224e3a19/LICENSE) · [Android 合成夹具出处](https://github.com/dlam12138/UPCPocket/blob/b588cd8db28bd799d8041fc588c51d67224e3a19/feature/timetable/src/test/resources/NOTICE.md) · [iOS 对照实现](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/d4a31bb07f6a351b6e71bd76226b7bb395911df7/shared/src/commonMain/kotlin/com/upcpocket/shared/timetable/TimetableProtocol.kt#L81-L108) · [完整许可](LICENSE)

### 历史 PoC：课表候选（仅对应旧提交 aa598af3a2cf0aeea440216352435f6dc8e46dcc）

坐标为 `io.github.dlam12138.upcpocket:schedule:0.1.0-local.1`。Core 使用 Kotlin `2.3.10`、Gradle Wrapper `8.13` 和 JVM target `17`。公共 API 只使用 Kotlin 标准库。候选仓含根元数据、JVM JAR 和 `iosArm64`、`iosSimulatorArm64`、`iosX64` KLIB，以及 POM、源码和完整的 `license.txt` 附件。JAR 内也包含 `META-INF/LICENSE`。归档或分发 KLIB 时保留对应的 POM、源码和完整 `license.txt`。分发 App 或框架时随包附上完整 MIT 许可及版权声明。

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
