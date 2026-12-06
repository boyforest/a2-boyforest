# A2-boyforest

当前版本已完成并验收 **Part 1：员工和游客建模** 和 **Part 2：游乐设施、演出和厕所建模**。

## 编译和运行

在 `A2-boyforest` 目录执行：

```bash
mkdir -p out
javac -Xlint:all -d out src/*.java
java -cp out AssignmentTwo
```

程序会展示员工和游客详情、相同游客 ID 的比较、按年龄排序，以及无效 ID 的失败提示。

Part 2 会展示：

- 抽象类 `Attraction` 保存 `Ride` 和 `Show` 的公共信息，不能直接实例化。
- `Ride` 和 `Show` 继承 `Attraction`；`Toilet` 不继承它。
- `Ride` 和 `Toilet` 实现 `Inspectable`；`Show` 不实现检查接口。
- 分配、移除操作员工，以及缺少员工时不可用的提示。
- 员工开始检查后设施关闭、不可用；记录结果后重新开放。

`canUse()` 只检查项目是否开放且有操作员工，不运行项目或记录服务。队列操作、历史操作和轮次规则将在 Parts 3–5 加入。当前不使用线程。

后续 Part 会在当前 Part 验收后逐个加入。
