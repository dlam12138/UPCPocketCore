# UPCPocketCore 双端接入清单

Android 和 iOS 按批次从同一个公开 Maven 工件提交消费 Core。每批记录源码 tag、工件提交和校验清单。各 App 保有 HTTP/CAS、登录会话、缓存、存储、平台类型与 UI。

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

## 0.3.0 校园地图与卓越楼打印房号

- [x] Core 源码 tag `v0.3.0` 指向 `63962ea27e67534861d1dbd7de4780483e01ca0b`。三个模块在 JVM 和 iOS arm64 模拟器各通过 18 项。当前空闲教室和课表的公共接口沿用 0.2.0。 [Core #4](https://github.com/dlam12138/UPCPocketCore/pull/4) · [Tag CI](https://github.com/dlam12138/UPCPocketCore/actions/runs/47290379725) · [Main CI](https://github.com/dlam12138/UPCPocketCore/actions/runs/47290337513)
- [x] 公开工件提交 `90479f9d64125f7c3731810bf4be5ed7d6c9f069` 包含 `classroom`、`schedule`、`campus` 的 15 个 Maven publication。匿名重取核对 511 项 SHA-256、Gradle 元数据和 MIT 许可。重取旧版固定仓的清单也通过。 [Core 0.3.0](https://github.com/dlam12138/UPCPocketCore/releases/tag/v0.3.0) · [工件树](https://github.com/dlam12138/UPCPocketCore/tree/90479f9d64125f7c3731810bf4be5ed7d6c9f069)
- [x] Android `main` 合入 `9746851d3cb5828d5907626a0fcd078a0fecfd17`。Windows 地图 37 项、楼层图 21 项，Debug APK 与 CI 全仓单测、Lint 和许可均通过。宿主选中三个 0.3.0 JVM 工件，JSON 为 `1.7.3`。反向应用适配后索引树与 `2c4977e` 一致，实际锁回两个 0.2.0 JVM 工件。该基线的地图 35 项、楼层图 20 项通过。 [Android #58](https://github.com/dlam12138/UPCPocket/pull/58) · [PR CI](https://github.com/dlam12138/UPCPocket/actions/runs/47290752995) · [Main 依赖图](https://github.com/dlam12138/UPCPocket/actions/runs/47293012675)
- [ ] iOS PR 头 `43d6b9f0da4d1dfb2e072e0321c77b0a002a14ae` 从 `:shared` 锁定同一 Maven 工件提交。Mac 独立验收确认 JVM 和三个 Apple 变体、JSON `1.10.0`。共享层地图测试在 JVM 和 arm64 模拟器各通过 6 项，Swift 地图与楼层图各 1 项。回锁树与 `c10d0e6` 一致并通过同组测试。三项必需 PR 检查均通过，覆盖完整 XCFramework、无签名 IPA、许可和 58 项 iPad Swift 测试。当前 `main` 为 `c10d0e6d01fed7ead5b486396264d06254a08d3b`，PR 已开启自动合并并等候规则集要求的一位非作者审批。 [iOS #12](https://github.com/UPC-Open-Dev/UPCPocket-iOS/pull/12) · [PR CI](https://github.com/UPC-Open-Dev/UPCPocket-iOS/actions/runs/47290752697) · [主线规则](https://github.com/UPC-Open-Dev/UPCPocket-iOS/rules/28571994)

| 功能 | Android 生产入口 | iOS 生产入口 | 各端处理 |
| --- | --- | --- | --- |
| 地点名搜索键 | `CampusMapData.search` 经 `normalizePlaceName` | `CampusMapView` 经 `CampusMap.search` | Android 的排名与课表地点 NFKC，iOS 的有坐标筛选和原资源顺序 |
| 平面距离 | `GeoPoint.distanceTo` | `CampusMap.routePlaces` 经 `distance` | 角度计算、导航阈值和路线选择留在宿主。Core 按选定的乘法次序保留两端原有的浮点结果。 |
| 打印房号 | `FloorPlanCatalog.search` 和索引构建经 `FloorPlanSearch.printedRoomNumbers` | Swift `FloorPlanCatalog` 的查询与索引经 `FloorPlanRoomNumberBridge` | 两端各自做 Unicode 规范化、去重、未知房号和歧义处理。Core 识别带 ASCII 边界的 A/B 与三位数字，并返回 UTF-16 偏移。 |

App 保留原地图及其 ODbL 数据和归属声明，以及原楼层资源和来源。已检查新 `campus` 的 13 个 JAR/KLIB 归档，均未包含地图或楼层资源。回锁时恢复两个旧版依赖、固定工件提交及地图和房号的原适配器。 [Android 导航 ADR](https://github.com/dlam12138/UPCPocket/blob/2c4977e1de63b4e07670379f690026cdfe76db7e/docs/adr/007-offline-campus-navigation.md) · [iOS 资源来源](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/c10d0e6d01fed7ead5b486396264d06254a08d3b/iosApp/Sources/CampusMapResources/CampusMap-Provenance.txt) · [OSM 数据许可](https://www.openstreetmap.org/copyright)

## 从固定提交复验

将 Core 检出到对应的源码 tag，确认工作区干净后按 README 打包，核对 `SOURCE.txt` 和 `SHA256SUMS`。从上述 App 合并提交或记录的 PR 头建干净检出，Gradle 通过各仓 `settings.gradle.kts` 的固定地址匿名读取同一工件树。 [Core 构建说明](../README.md#来源复现与回退)

Android 在 JDK 21、SDK 36 环境使用仓内 Gradle Wrapper，Windows 用 `gradlew.bat` 执行相同任务。

```sh
sh ./gradlew checkModuleBoundaries :feature:classroom:testDebugUnitTest \
  :feature:timetable:testDebugUnitTest :feature:campusmap:testDebugUnitTest \
  :feature:floorplan:testDebugUnitTest :app:lintDebug :app:assembleDebug \
  -PofficialReposOnly=true
```

iOS 在安装了模拟器运行时的 Mac 上使用仓内 Gradle Wrapper。IPA、Swift 导入与 iPad 测试的命令由原工作流执行。 [iOS 构建说明](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/6f017868e2788f811849fa8355569d0f1bb64d17/docs/ios-integration.md) · [iOS CI](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/6f017868e2788f811849fa8355569d0f1bb64d17/.github/workflows/kmp-ci.yml)

```sh
sh ./gradlew :shared:jvmTest
sh ./gradlew :shared:iosSimulatorArm64Test \
  --tests com.upcpocket.shared.classroom.FreeClassroomRepositoryTest \
  --tests com.upcpocket.shared.timetable.TimetableRepositoryTest \
  --tests com.upcpocket.shared.campusmap.CampusMapTest \
  :shared:assembleUPCPocketKitReleaseXCFramework \
  --no-daemon --max-workers=1 -Dorg.gradle.jvmargs=-Xmx3g
```

核对解析时分别查询该批工件的模块名和 `kotlinx-serialization-json`。Android 使用 `:app:dependencyInsight --configuration debugRuntimeClasspath -PofficialReposOnly=true`，iOS 使用 `:shared:dependencyInsight` 配合 `jvmTestRuntimeClasspath`、`iosArm64CompileKlibraries`、`iosSimulatorArm64CompileKlibraries` 和 `iosX64CompileKlibraries`。每次用 `--dependency` 指定要查的模块名。

## 双端生产入口与剩余契约

| 领域 | 入口和已核对的共享范围 |
| --- | --- |
| 空闲教室与课表 | 0.1.0 和 0.2.0 已覆盖公开教室表单及成功包络、课表日期、教学周、连续节次及作息。当前周选择、缓存和协议错误映射按宿主原约定。 |
| 校园地图与房号 | 0.3.0 涵盖上述三个共同函数。Android `CampusMapController` 提供实时匹配、偏航重算和备选路线，iOS `CampusMapView` 提供单路线预览。位置、导航与图面渲染的契约属于各端。 |
| 办公通讯录 | Android `DirectoryData.SearchIndex.rank` 和 iOS `CampusDirectory.search` 都有多词跨字段命中。共同谓词可单独接入，分词、校区过滤和结果顺序由各端保留。 [Android 搜索](https://github.com/dlam12138/UPCPocket/blob/2c4977e1de63b4e07670379f690026cdfe76db7e/feature/directory/src/main/kotlin/com/upcpocket/app/directory/DirectoryData.kt) · [iOS 搜索](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/c10d0e6d01fed7ead5b486396264d06254a08d3b/shared/src/commonMain/kotlin/com/upcpocket/shared/directory/CampusDirectory.kt) |
| 教师名录 | Android `FacultySearchEngine.rankMatches` 以整串查找、按字段评分并限制结果数。iOS `FacultyDirectory.search` 分词后同时匹配，按资源顺序返回。例如“控制 教授”可在 iOS 跨字段命中，Android 要求整串匹配。 [Android 匹配](https://github.com/dlam12138/UPCPocket/blob/2c4977e1de63b4e07670379f690026cdfe76db7e/feature/directory/src/main/kotlin/com/upcpocket/app/directory/FacultyModels.kt) · [iOS 匹配](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/c10d0e6d01fed7ead5b486396264d06254a08d3b/shared/src/commonMain/kotlin/com/upcpocket/shared/directory/FacultyDirectory.kt) |
| 场馆、学习平台及公开网页 | 两端的场馆引导使用同一公开公众号名、两组菜单和学校说明地址。公开网页的固定地址按两个生产入口逐项核对。App 各自启动系统浏览器、复制公众号名和交接微信。 [Android 场馆交接](https://github.com/dlam12138/UPCPocket/blob/2c4977e1de63b4e07670379f690026cdfe76db7e/app/src/main/java/com/upcpocket/app/ui/official/GymReservationHandoff.kt) · [iOS 场馆交接](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/c10d0e6d01fed7ead5b486396264d06254a08d3b/iosApp/Sources/SportsVenueView.swift) |
| 宿舍电量 | Android `TangdaowanElectricityClient` 读取校方表单和房间读数。iOS `PowerView` 交接校方网页，`PowerRepository` 保存手工数据并按金额、单价估算。对端缺少相应的原生读数或定点估算消费者。 [Android 查询](https://github.com/dlam12138/UPCPocket/blob/2c4977e1de63b4e07670379f690026cdfe76db7e/feature/power/src/main/kotlin/com/upcpocket/app/data/power/TangdaowanElectricityClient.kt) · [iOS 记录与估算](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/c10d0e6d01fed7ead5b486396264d06254a08d3b/shared/src/commonMain/kotlin/com/upcpocket/shared/power/PowerRepository.kt) |
| 教务、成绩、培养方案、校园卡、石光和 e 站通 | Android 各 feature 有各自的原生调用。iOS 的对应生产路径为官方网页，或在主线缺少对应入口。培养方案的浏览在独立 PR，个人进度还依赖 iOS 原生成绩快照。个人业务需要各自的认证与归属校验。 [Android 架构](https://github.com/dlam12138/UPCPocket/blob/2c4977e1de63b4e07670379f690026cdfe76db7e/ARCHITECTURE.md) · [iOS 功能对照](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/c10d0e6d01fed7ead5b486396264d06254a08d3b/docs/android-reference.md) |
| 图书馆座位 | Android 三馆各有本机协议入口。iOS 普通 App 交接官网，唐岛湾原生流程仅在单独的模拟器试点配置启用。iOS 发布目标缺少原生协议消费者。 [Android 座位入口](https://github.com/dlam12138/UPCPocket/blob/2c4977e1de63b4e07670379f690026cdfe76db7e/feature/library/src/main/kotlin/com/upcpocket/app/library/LibraryUi.kt) · [iOS 馆区入口](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/c10d0e6d01fed7ead5b486396264d06254a08d3b/iosApp/Sources/LibraryBranchesView.swift) |
| 待办、日程和专注 | Android 按独立截止、提醒和起止时间段处理事项，按会话开始时间与实际秒数统计专注。iOS 以单个可空安排时间归类事项，按完成时点的上海日累计计划分钟。计时与事务生命周期各用自己的模型。 [Android 待办排序](https://github.com/dlam12138/UPCPocket/blob/2c4977e1de63b4e07670379f690026cdfe76db7e/feature/todo/src/main/kotlin/com/upcpocket/app/todo/data/TodoOrdering.kt) · [iOS 本机计划](https://github.com/UPC-Open-Dev/UPCPocket-iOS/blob/c10d0e6d01fed7ead5b486396264d06254a08d3b/iosApp/Sources/PlannerModel.swift) |
