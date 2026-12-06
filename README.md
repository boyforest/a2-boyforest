# A2-boyforest

当前版本已完成并验收 **Part 1：员工和游客建模** 和 **Part 2：游乐设施、演出和厕所建模**。

**Part 3：游客排队** 已完成并验收。

**Part 4：服务历史及排序** 已完成并验收。

**Part 5：项目按轮次运行** 已完成并验收。

**Part 6：整个公园的统一管理** 已完成。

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

Part 3 会展示：

- 每个项目独立保存一个 `Queue<Visitor>`，用 `LinkedList` 实现，没有预设人数上限。
- `addToQueue()` 将游客加入队尾；`removeNextVisitor()` 移除并返回队首游客。
- `displayQueue()` 从队首到队尾显示游客，不改变顺序。
- Alex、Bella、Chen 依次排队，移除 Alex 后剩下 Bella、Chen。
- Show 的排队操作不影响 Ride；空队列移除和空游客加入都有失败提示。

Part 4 会展示：

- `addToHistory()` 保存每条服务记录，允许同一游客重复出现。
- `hasVisited()` 根据游客 ID 查询；`getHistoryCount()` 统计服务人次。
- `displayHistory()` 按记录顺序显示全部历史，空历史有提示。
- `displayHistoryByAge()` 使用 `Visitor` 的自然排序，按年龄升序显示。
- `displayHistoryByNameAndTicketType()` 使用独立的 `Comparator`，先按姓名、再按票种的字母顺序显示。
- 两位同名 Alex 的票种分别为 Annual Ticket 和 Day Ticket，展示第二排序属性的效果。
- 两种排序都操作列表副本，保留原历史顺序和重复记录。示例共 5 条记录，其中 ID 2001 有 2 条。

Part 5 会展示：

- `Ride` 和 `Show` 分别实现 `runCycle()`，公共服务逻辑放在 `Attraction`。
- 一轮从队首取出不超过容量的游客，逐个加入历史，完成后轮数加 1。
- Ride 容量为 2，Bella、Chen、Alex 排队，第一轮服务前两人，第二轮服务 Alex。
- Ride 检查关闭、没有员工或队列为空时拒绝运行，失败不会改变队列、历史和轮数。
- Show 没有员工时拒绝运行；有员工时即使空队列也完成演出，轮数加 1，历史不增加。
- 显示正常运行前后的队列、历史和轮数，并输出失败原因。

`canUse()` 只检查项目是否开放且有操作员工，不运行项目或记录服务。单独调用 `removeNextVisitor()` 也不代表完成服务；`runCycle()` 才会取出游客并记录服务。当前不使用线程。

Part 6 会展示：

- `ThemePark` 使用 `LinkedHashMap` 保存不同类型的项目，按唯一 ID 查找，重复 ID 会被拒绝。
- 各项目的人次直接取历史记录数；全园不重复人数用 `HashSet<Visitor>` 按 ID 去重。
- 演示最终为 Ride 8 人次、Show 1 人次，全园 9 人次、4 位独立游客。

后续 Part 会在当前 Part 验收后逐个加入。
