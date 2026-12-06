# A2-boyforest

当前版本已完成 **Part 1–8**，每部分在 `AssignmentTwo.main()` 中用注释和输出标题区分。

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

Part 6 会展示：

- `ThemePark` 使用 `LinkedHashMap` 保存不同类型的项目，按唯一 ID 查找，重复 ID 会被拒绝。
- 各项目的人次直接取历史记录数；全园不重复人数用 `HashSet<Visitor>` 按 ID 去重。
- 演示最终为 Ride 8 人次、Show 1 人次，全园 9 人次、4 位独立游客。

Part 7 会展示：

- 保存到单个 UTF-8 文本文件 `data/park-backup.txt`，便于查看整个公园，并保留记录的先后顺序。
- 第一行为 `PARK|1`；后续每行一条记录，使用 `|` 分隔，项目记录必须先于引用该项目的记录。
- `ATTRACTION|类型|编号|名称|容量|轮数` 保存 Ride/Show；`OPERATOR|项目编号|员工编号|姓名|年龄|岗位` 保存员工。
- `QUEUE|项目编号|游客编号|姓名|年龄|票种` 保存排队顺序；`HISTORY` 使用相同字段，保存每条服务记录，包括重复记录。
- `INSPECTION|项目编号|上次结果` 保存 Ride 的检查结果；正在检查时追加员工编号、姓名、年龄、岗位，以恢复关闭状态。
- 为保持分隔文件简单，文本字段不能含 `|` 或换行；保存时会检查并明确报告失败。备份应在所有运行任务结束后进行。
- 用 `try-with-resources` 关闭文件；缺失或无法读取时说明原因，坏记录报告行号并跳过，继续恢复其他有效记录。
- 加载到新公园后自动核对项目、员工、轮数、队列和重复历史，再运行一轮确认可以继续使用。
- 自动生成 `data/park-damaged.txt`，验证坏记录后面的有效记录仍被恢复；`data/` 为运行产物，不提交到 GitHub。

Part 8 会展示：

- `AttractionTask implements Runnable`，两个 `Thread` 分别执行一个 Ride 和一个 Show，各运行两轮。
- 每个项目预先排入 4 位游客，容量为 2。先启动两个线程，再分别 `join()`，最后输出总计 8 人次、4 位独立游客。
- `ThemePark` 用一个 `long` 变量保存全园累计人次，`synchronized recordServices()` 保护共同更新，防止两个线程覆盖彼此的结果。
- 注册项目时计入已有历史；注册后每次新增历史都更新同一个计数器，包括手工记录、正常运行和文件恢复，避免重复计算或漏算。
- 为保持实现简单，先完成注册、员工分配和排队，再启动线程；每个项目只使用一个工作线程。主程序在 `join()` 后读取队列、历史和统计、执行备份。
- 当前只有两个固定任务，采用基础 `Thread` 即可。若将来项目较多，可用固定大小的线程池复用线程，限制同时工作的数量；本作业不引入线程池实现。

`canUse()` 只检查项目是否开放且有操作员工，不运行项目或记录服务。单独调用 `removeNextVisitor()` 也不代表完成服务；`runCycle()` 才会取出游客并记录服务。
