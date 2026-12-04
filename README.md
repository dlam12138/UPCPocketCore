# UPCPocketCore

UPCPocket Android 和 iOS 共用的 Kotlin Multiplatform 业务核心。本 PoC 只提取空闲教室的表单字段及成功响应 `d` 的解析；HTTP、包络、日期、缓存、过滤和 UI 留在调用方。`all` 是目录，`js` 是所选各节均空闲的交集。调用方先验证和规范化日期；iOS 还须 trim 楼名并拒绝控制字符。表单编码由调用方负责。格式错误抛出不含原响应的 `ClassroomProtocolException`。

实现基于 MIT 许可的 [UPCPocket Android 空闲教室协议](https://github.com/dlam12138/UPCPocket/blob/b588cd8db28bd799d8041fc588c51d67224e3a19/feature/classroom/src/main/kotlin/com/upcpocket/app/data/classroom/FreeClassroomRepository.kt)，固定基线 commit `b588cd8db28bd799d8041fc588c51d67224e3a19`；完整原许可证和版权声明见 [LICENSE](LICENSE)。iOS 兼容语义依据其现有契约推导。`ANDROID` 保留全局码匹配和文本原值，`IOS` 校验码所属楼并规范化文本。

## 构建和本地候选发布

使用 JDK 17 或更新版本、Kotlin 2.3.10 和 Gradle wrapper 8.13：

```sh
sh ./gradlew :classroom:jvmTest
sh ./gradlew :classroom:publishAllPublicationsToLocalCandidateRepository -PcoreMavenDir=/absolute/path/to/repository
```

省略 `coreMavenDir` 时发布到根目录 `build/local-candidate`。坐标为 `io.github.dlam12138.upcpocket:classroom:0.1.0-local.1`，含 JVM 和 iOS KMP 元数据及目标变体。POM 声明 MIT 许可，发布的 JAR 和 sources JAR 包含 `META-INF/LICENSE`；每个 Maven publication 还附带完整的 `license.txt` 工件，KLIB 随同 POM、源码和该许可证分发；消费者归档工件时须保留此 notice。使用空的候选仓可避免读取同坐标旧产物。

## 消费与撤回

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

撤回接入时恢复原协议适配器、移除模块中的依赖声明、移除 settings 中的候选仓声明，然后重新运行各端协议测试。本仓不发布远端。
