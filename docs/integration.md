# UPCPocketCore 双端接入清单

Android 和 iOS 从同一个公开 Maven 工件提交消费 `classroom` 与 `schedule`。每批记录源码 tag、工件提交和校验清单。各 App 保有 HTTP/CAS、登录会话、缓存、存储、平台类型与 UI。

## 0.1.0 空闲教室与连续节次

- [x] Core 源码进入 `main`，源码 tag `v0.1.0` 指向 `507d4fb554a79339f914eb67a845c8d0cf33ccea`。源码 PR、main 与 tag CI 均通过。 [Core #1](https://github.com/dlam12138/UPCPocketCore/pull/1) · [Tag CI](https://github.com/dlam12138/UPCPocketCore/actions/runs/47277317685)
- [x] 工件提交为 `f0c9aa0fd1df68d46c868228c4a35612b50fea9c`。匿名重取校验了 341 项摘要和两个模块的 Gradle 元数据引用。JVM JAR、Native KLIB、源码及完整 MIT 声明随版本保留。 [工件树](https://github.com/dlam12138/UPCPocketCore/tree/f0c9aa0fd1df68d46c868228c4a35612b50fea9c) · [Core 0.1.0](https://github.com/dlam12138/UPCPocketCore/releases/tag/v0.1.0)
- [ ] Android 真实 `:feature:classroom` 与 `:feature:timetable` 接入及 APK 许可核验。主线状态与检查见 PR。 [Android #56](https://github.com/dlam12138/UPCPocket/pull/56)
- [ ] iOS `:shared` 同时消费两个模块，并联入 `UPCPocketKit.xcframework`。主线由三个必需检查和独立 GitHub 审批保护。 [iOS #10](https://github.com/UPC-Open-Dev/UPCPocket-iOS/pull/10)

两种空闲教室适配的共同合成样例在 `ClassroomProtocolTest`。将已存在房间码写入另一座已存在的教学楼的 `js` 条目时，Android 按目录全局房间码匹配，iOS 返回协议错误。宿主各自的合成回归验证了到真实解析入口的映射。

## 0.2.0 课表日期、教学周和作息

- [ ] Core 日期词法及教学周日期对齐、课程周次展开和官方 1–12 节准确时刻。覆盖 JVM 与 iOS arm64 模拟器。
- [ ] Android 和 iOS 分别保留日期类型、错误映射与分词规则。两端节次都使用相同作息表，Android 继续优先用有效的 `course_time`。第 13、14 节的作息时刻继续返回空。
- [ ] 双端从同一次发布锁定两个 Maven 模块，核对运行时选中的变体、合成回归和 App 构建。需要回锁 `0.1.0` 时一起恢复适配器、版本及工件提交，随后重跑同组检查。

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
