# UPCPocketCore 双端接入清单

Android 和 iOS 从同一个公开 Maven 工件提交消费 `classroom` 与 `schedule`。每批记录源码 tag、工件提交和校验清单。各 App 保有 HTTP/CAS、登录会话、缓存、存储、平台类型与 UI。

## 0.1.0 空闲教室与连续节次

- [x] Core 源码进入 `main`，源码 tag `v0.1.0` 指向 `507d4fb554a79339f914eb67a845c8d0cf33ccea`。源码 PR、main 与 tag CI 均通过。 [Core #1](https://github.com/dlam12138/UPCPocketCore/pull/1) · [Main CI](https://github.com/dlam12138/UPCPocketCore/actions/runs/47277310153) · [Tag CI](https://github.com/dlam12138/UPCPocketCore/actions/runs/47277317685)
- [x] 工件提交为 `f0c9aa0fd1df68d46c868228c4a35612b50fea9c`。匿名重取校验了 341 项摘要和两个模块的 Gradle 元数据引用。JVM JAR、Native KLIB、源码及完整 MIT 声明随版本保留。 [工件树](https://github.com/dlam12138/UPCPocketCore/tree/f0c9aa0fd1df68d46c868228c4a35612b50fea9c) · [Core 0.1.0](https://github.com/dlam12138/UPCPocketCore/releases/tag/v0.1.0)
- [x] Android `main` 合入 `cae5b7b61021c9b517aa4095bec681a7e055effb`。Windows 联合验收通过空闲教室 14 项、课表 30 项及 Debug APK。宿主选中同版 `classroom-jvm` 和 `schedule-jvm`，JSON 为 `1.7.3`。回退树等于首轮接入前的 `b588cd8`，原课表及空闲教室 41 项通过。PR CI 通过模块边界、单测、Lint、Debug APK 和包内许可核验。 [Android #56](https://github.com/dlam12138/UPCPocket/pull/56) · [PR CI](https://github.com/dlam12138/UPCPocket/actions/runs/47277740708)
- [x] iOS `main` 合入 `b5e2091db4f9bfa2c10cea976e0ed24dabc48f1e`。PR 提交 `b43c2315ba8b5e46c4f7a661d0cd68c8c1c3d90e` 通过三项必需检查后，按授权使用规则集的管理员 PR 合并权限。PR 与主线 CI 均通过，覆盖完整 XCFramework、无签名 IPA、许可核验及 58 项 iPad Swift 测试。Mac 上同一 `:shared` 消费两个模块，JVM 和 iOS arm64 模拟器各通过 11 项。 [iOS #10](https://github.com/UPC-Open-Dev/UPCPocket-iOS/pull/10) · [PR CI](https://github.com/UPC-Open-Dev/UPCPocket-iOS/actions/runs/47277742742) · [Main CI](https://github.com/UPC-Open-Dev/UPCPocket-iOS/actions/runs/47283084747) · [主线规则](https://github.com/UPC-Open-Dev/UPCPocket-iOS/rules/28571994)

Core 的 `ClassroomProtocolTest.modesAndIntersection` 用同一合成响应验证两种模式。将 A 楼的房间码写入 B 楼的 `js` 条目时，Android 按目录全局房间码匹配，iOS 返回协议错误。Android 的 `FreeClassroomCrossBuildingTest` 和 iOS 的 `FreeClassroomRepositoryTest` 也覆盖了该用例的宿主入口。

## 0.2.0 课表日期、教学周和作息

- [x] Core `main` 的 `v0.2.0` 指向 `04db029dc57b73948a2066bff4c0cc86c14edca7`。新增日期词法及教学周日期对齐、课程周次展开和已确认的 1–12 节作息。JVM 与 iOS arm64 模拟器各通过 15 项。 [Core #2](https://github.com/dlam12138/UPCPocketCore/pull/2) · [Main CI](https://github.com/dlam12138/UPCPocketCore/actions/runs/47279376441) · [Tag CI](https://github.com/dlam12138/UPCPocketCore/actions/runs/47279383877)
- [x] 工件提交为 `6abfb207d68ce19bd27aa05b3cd620ac5d62795d`。匿名重取校验了 341 项摘要及 Gradle 元数据引用，并确认 `0.1.0` 的固定工件地址仍可读取。 [工件树](https://github.com/dlam12138/UPCPocketCore/tree/6abfb207d68ce19bd27aa05b3cd620ac5d62795d) · [Core 0.2.0](https://github.com/dlam12138/UPCPocketCore/releases/tag/v0.2.0)
- [x] Android `main` 合入 `2c4977e1de63b4e07670379f690026cdfe76db7e`，同时锁定两个 `0.2.0` 模块。Windows 定向测试通过 56 项，包括 Unicode 十进制日期和周标签，回锁后课表测试通过 38 项。最终 PR 提交 `2f29e5ffef13ef039619d61a1a23b7a4a44134cc` 修正 APK 随附 NOTICE 版本。Maven Central 限流后，同一提交重跑通过模块边界、全仓单测、Lint、Debug APK 和 NOTICE 版本核对。 [Android #57](https://github.com/dlam12138/UPCPocket/pull/57) · [PR CI 第 2 次](https://github.com/dlam12138/UPCPocket/actions/runs/47281281165/attempts/2) · [Main 依赖图](https://github.com/dlam12138/UPCPocket/actions/runs/47283742635)
- [x] iOS `main` 合入 `c10d0e6d01fed7ead5b486396264d06254a08d3b`，两个模块同步固定到 `0.2.0`。同步主线后的 PR 提交 `6f017868e2788f811849fa8355569d0f1bb64d17` 与独立验收提交 `2cacbb0ba55bdc58d8a19d1ea326e0d594425d02` 的代码树一致。三项必需检查重跑通过后，按授权使用管理员 PR 权限合并。CI 覆盖完整 XCFramework、无签名 IPA、许可及 58 项 iPad Swift 测试。Mac 上 JVM 和 iOS arm64 模拟器各通过 11 项。回锁后的树与 `0.1.0` 适配树相等，两个目标各 11 项再次通过。 [iOS #11](https://github.com/UPC-Open-Dev/UPCPocket-iOS/pull/11) · [PR CI](https://github.com/UPC-Open-Dev/UPCPocket-iOS/actions/runs/47283134947) · [Main CI](https://github.com/UPC-Open-Dev/UPCPocket-iOS/actions/runs/47285646912)

两版的 Android 联合解析均选用 JVM 工件及 `kotlinx-serialization-json-jvm:1.7.3`。iOS 验证了 JVM、真机 arm64、模拟器 arm64 和 x86_64 的对应变体，JSON 版本为 `1.10.0`。两端按同一工件提交固定仓库，并在 APK、App 或框架中附带完整的 MIT 许可。

课表周范围的宿主回归保留各端词法。Android 的合成标签 `1 - 8周` 触发 `WEEK_PARSE_WEEK_LABEL`。iOS 的合成标签 `1 - 5周，7,9` 保持有效。规范化后两个适配器都使用 Core 展开、裁剪、去重和排序。

回锁 `0.1.0` 时一起恢复 0.1.0 的适配器、两个模块的版本及工件提交，然后重跑对应协议测试。作息时刻仍只覆盖第 1–12 节，第 13、14 节返回空。验证使用合成数据。真机安装、签名发版与真实校园服务由各 App 的验收流程处理。

## 从固定提交复验

将 Core 检出到对应的源码 tag，确认工作区干净后按 README 打包，核对 `SOURCE.txt` 和 `SHA256SUMS`。从上述 App 合并提交建干净检出，Gradle 通过各仓 `settings.gradle.kts` 的固定地址匿名读取同一工件树。 [Core 构建说明](../README.md#来源复现与回退)

Android 在 JDK 21、SDK 36 环境使用仓内 Gradle Wrapper，Windows 用 `gradlew.bat` 执行相同任务。

```sh
sh ./gradlew checkModuleBoundaries :feature:classroom:testDebugUnitTest \
  :feature:timetable:testDebugUnitTest :app:lintDebug :app:assembleDebug \
  -PofficialReposOnly=true
```

iOS 在安装了模拟器运行时的 Mac 上使用仓内 Gradle Wrapper。IPA、Swift 导入与 iPad 测试的命令由原工作流执行。 [iOS 构建说明](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/6f017868e2788f811849fa8355569d0f1bb64d17/docs/ios-integration.md) · [iOS CI](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/6f017868e2788f811849fa8355569d0f1bb64d17/.github/workflows/kmp-ci.yml)

```sh
sh ./gradlew :shared:jvmTest
sh ./gradlew :shared:iosSimulatorArm64Test \
  --tests com.upcpocket.shared.classroom.FreeClassroomRepositoryTest \
  --tests com.upcpocket.shared.timetable.TimetableRepositoryTest \
  :shared:assembleUPCPocketKitReleaseXCFramework \
  --no-daemon --max-workers=1 -Dorg.gradle.jvmargs=-Xmx3g
```

核对解析时分别查询 `classroom`、`schedule` 和 `kotlinx-serialization-json`。Android 使用 `:app:dependencyInsight --configuration debugRuntimeClasspath -PofficialReposOnly=true`，iOS 使用 `:shared:dependencyInsight` 配合 `jvmTestRuntimeClasspath`、`iosArm64CompileKlibraries`、`iosSimulatorArm64CompileKlibraries` 和 `iosX64CompileKlibraries`。每次用 `--dependency` 指定要查的模块名。

## 双端生产入口盘点

| 领域 | 一致契约与各端职责 |
| --- | --- |
| 空闲教室 | 两端走本地适配的公开查询，Core 提供表单及成功包络的数据解析。楼栋校验差异留在适配器。 |
| 课表 | 两端已有日历日期和教学周的校验、周次列表及节次处理。学校上报当前周、上海日期推导、会话及缓存覆盖由各端处理。 |
| 校园地图 | 双端已有地点名规格化和若干相同的纯距离运算。检索排序、导航和 ODbL 数据发放有各自的契约。 |
| 通讯录与教师名录 | 校区过滤、搜索字段、排序和资源加载方式已有分歧。 |
| 宿舍电量 | Android 读取唐岛湾页面的查询结果。iOS 使用学校页面、本机手工记录和估算。 |
| 卓越楼平面图 | 双端都识别打印房间号，处理 Unicode、空结果和歧义的入口各自持有。 |
| 其他校园服务 | Android 有原生成绩、教务等路径。iOS 的网页入口或待迁移能力需要相应的生产解析器后才能核对共享契约。 |

前两批执行原计划中的空闲教室与课表协议。盘点依据为两端当前生产入口、合成测试及迁移记录。 [Android 架构](https://github.com/dlam12138/UPCPocket/blob/b588cd8db28bd799d8041fc588c51d67224e3a19/ARCHITECTURE.md) · [iOS 功能对照](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/d4a31bb07f6a351b6e71bd76226b7bb395911df7/docs/android-reference.md)
