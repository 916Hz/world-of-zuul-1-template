# 软件工程实训任务一：代码规范与标注报告

本项目为开源样例工程 `World of Zuul` 的 Fork 版本。原工程是一个基于 Java 的命令行文本冒险游戏，玩家可以在若干房间组成的迷宫中移动。本报告记录样例工程结构分析、代码规范标注、设计改进、功能扩充以及单元测试的完成情况。

---

## 一、样例工程阅读与结构描述

### 1.1 工程运行方式

项目源码位于：

```text
src/cn/edu/whut/sept/zuul/
```

命令行版启动命令：

```powershell
java -cp out/production/world-of-zuul-1-template cn.edu.whut.sept.zuul.Main
```

图形界面版启动命令：

```powershell
java -cp out/production/world-of-zuul-1-template cn.edu.whut.sept.zuul.GuiMain
```

运行前可使用以下命令重新编译：

```powershell
javac -encoding UTF-8 -d out/production/world-of-zuul-1-template src/cn/edu/whut/sept/zuul/*.java
```

### 1.2 样例工程组成

原始样例工程包含 6 个类：

| 类名 | 职责 |
| --- | --- |
| `Main` | 程序入口，创建 `Game` 对象并调用 `play()` |
| `Game` | 游戏主控类，创建房间、打印信息、驱动主循环、分派命令 |
| `Parser` | 从输入读取一行文本并解析为 `Command` 对象 |
| `CommandWords` | 保存合法命令列表并提供命令校验 |
| `Command` | 封装命令词和第二个词 |
| `Room` | 表示房间，保存房间描述和出口映射 |

原始游戏只有 `go`、`quit`、`help` 三个命令，5 个房间，没有物品、玩家对象、战斗或胜利条件。

### 1.3 运行逻辑

1. `Main.main()` 创建 `Game` 实例。
2. `Game` 构造时创建房间、建立出口连接，并创建解析器。
3. `Game.play()` 打印欢迎信息后进入主循环。
4. `Parser.getCommand()` 读取输入并生成 `Command`。
5. `processCommand()` 根据命令执行对应操作。
6. 用户输入 `quit` 后主循环结束。

### 1.4 UML 类图

UML 类图源文件保存在：

```text
uml/class-diagram.md
```

下图由该 Mermaid 源文件渲染生成：

![World of Zuul UML 类图](uml/class-diagram.png)

类图展示了最终工程中的类、字段、方法以及主要关系，包括：

- `Main` 与 `GuiMain` 两个启动入口
- `Game` 与 `GameIO`、`Parser`、`Player`、`CommandDispatcher` 的关联
- `CommandDispatcher` 与 `GameCommand` 实现类的命令模式结构
- `Room`、`Item`、`Player` 之间的物品持有关系
- `GameIO` 与 `ConsoleIO`、`SwingIO` 的实现关系

---

## 二、代码 Javadoc 标注

按照 Javadoc 规范，对全部源码进行了注释标注，范围包括：

- 包级注释：新增 `package-info.java`
- 类级注释：说明每个类的职责
- 字段注释：说明字段含义
- 方法与构造器注释：补充功能说明
- `@param` 与 `@return` 标签：说明参数与返回值
- 关键语句注释：解释命令循环、房间连接、命令分派、物品处理等逻辑

验证方式：

```powershell
javadoc -encoding UTF-8 -d <输出目录> src\cn\edu\whut\sept\zuul\*.java
```

生成结果无错误、无警告。

---

## 三、扩充和维护样例工程

### 3.1 发现的设计问题

原始 `Game.processCommand()` 使用一串 `if/else` 分派命令：

```java
if (commandWord.equals("help")) {
    printHelp();
}
else if (commandWord.equals("go")) {
    goRoom(command);
}
else if (commandWord.equals("quit")) {
    wantToQuit = quit(command);
}
```

这种设计存在以下问题：

1. 每新增一个命令都要修改 `processCommand()`，违反开闭原则。
2. 命令处理逻辑集中在 `Game` 中，类职责过重。
3. 命令校验和命令执行分散在不同位置，容易出现不一致。

### 3.2 改进方案

采用**命令模式**重构命令分派：

- 新增 `GameCommand` 接口，统一定义命令执行行为。
- 为每种命令新增具体处理器类。
- 新增 `CommandDispatcher`，维护「命令词 -> 处理器」映射。
- `Game.processCommand()` 不再包含命令分支，只调用分派器。
- `CommandWords` 的命令列表由分派器提供，新增命令时只需注册处理器，帮助列表自动同步。

新增命令的步骤因此简化为：

1. 实现一个 `GameCommand` 接口类。
2. 在 `Game.createCommandDispatcher()` 中注册命令词。

### 3.3 改进效果

- `Game.processCommand()` 不再随命令数量增加而膨胀。
- 命令处理逻辑模块化，便于维护和测试。
- 命令注册点统一，降低遗漏命令校验的风险。

---

## 四、功能扩充实现

本次实现了功能扩充点 i、ii、v、vii。

### 4.1 功能 i：房间物品与 `look` 命令

新增 `Item` 类，包含：

- 名称 `name`
- 描述 `description`
- 重量 `weight`

`Room` 扩展为可存放任意数量的物品，并提供：

- `addItem()`
- `removeItem()`
- `getItem()`
- `getItems()`
- `getTotalWeight()`
- `getLookDescription()`

新增 `look` 命令，可输出当前房间信息、房间内物品和总重量。

### 4.2 功能 ii：`back` 命令

`Game` 使用 `previousRoom` 记录玩家进入当前房间前所在的房间。

输入 `back` 后：

- 如果存在上一个房间，玩家回到该房间。
- 如果没有上一个房间，输出 `You can't go back any further!`

### 4.3 功能 v：玩家系统与物品操作

新增 `Player` 类，包含：

- 玩家姓名
- 当前所在房间
- 随身物品列表
- 负重上限

实现命令：

| 命令 | 功能 |
| --- | --- |
| `take <物品>` | 拾取房间内指定物品，超过负重上限时给出提示 |
| `drop <物品>` | 丢弃背包中指定物品 |
| `drop all` | 丢弃全部物品 |
| `items` | 显示房间物品、玩家物品及各自总重量 |
| `eat cookie` | 吃掉魔法饼干，负重上限增加 50 |

游戏初始化时会在某个随机房间放置一个魔法饼干 `cookie`。

### 4.4 功能 vii：图形化用户界面

为支持 GUI 与命令行共用游戏逻辑，新增输入输出抽象：

- `GameIO`：输入输出接口
- `ConsoleIO`：命令行实现
- `SwingIO`：Swing 图形界面实现
- `GuiMain`：图形界面启动类

GUI 包含：

- 顶部状态栏：玩家名、当前位置、负重 / 上限
- 左侧输出区：游戏文字输出
- 右侧列表：房间物品与我的背包
- 底部移动按钮：向东、向南、向西、向北
- 底部操作按钮：查看、返回、物品、帮助、吃饼干、拾取、丢弃、全部丢弃、退出
- 命令输入框：支持输入任意命令

图形界面截图：

![图形界面](screenshots/gui-initial.png)

功能运行截图：

![功能运行截图](screenshots/features-console.png)

---

## 五、测试用例

为了提高可维护性，项目采用零依赖的 Java 测试方式，测试代码位于：

```text
test/cn/edu/whut/sept/zuul/
```

测试类包括：

| 测试类 | 测试内容 |
| --- | --- |
| `CommandTest` | 命令词、第二个词、未知命令判断 |
| `CommandWordsTest` | 合法命令校验、大小写匹配、集合不可修改 |
| `ParserTest` | 输入拆分、合法/未知命令生成 |
| `ItemTest` | 物品名称、描述、重量和负重量修正 |
| `RoomTest` | 出口、物品、总重量和 `look` 描述 |
| `PlayerTest` | 背包、负重上限、魔法饼干提升、房间切换 |
| `CommandDispatcherTest` | 命令注册、重复注册、分派执行、未知命令 |
| `ExpansionTest` | 扩充功能完整流程测试 |

统一测试入口为：

```text
test/cn/edu/whut/sept/zuul/AllTests.java
```

一键运行脚本为：

```text
run-tests.cmd
```

运行结果：

```text
Tests run: 8, Passed: 8, Failed: 0
```

---

## 六、总结与体会

本项目已完成 README 中任务要求 1 至 5：

- [x] 阅读并描述样例工程
- [x] 基于 Javadoc 规范标注代码
- [x] 分析设计缺陷并用命令模式重构命令分派
- [x] 实现功能扩充 i、ii、v、vii
- [x] 编写并运行单元测试

通过本次实训，工程从单一命令行小游戏扩展为同时支持命令行和图形界面的文本冒险游戏，命令处理结构更加模块化，物品与玩家系统更加完整，并具备基本测试覆盖。

### 体会

1. **代码规范的重要性**  
   最初样例代码中不少类和方法缺少说明，阅读时需要反复进入方法内部才能理解其意图。补全 Javadoc 后，类职责、参数含义和返回值约定都变得清晰，代码的可读性和可维护性明显提升。

2. **设计模式对扩展性的帮助**  
   原工程通过 `if/else` 分派命令，每增加一个命令都要修改核心方法。引入命令模式后，命令的注册、校验和执行形成了统一链路，新增命令只需实现接口并注册处理器，真正体现了开闭原则的价值。

3. **抽象输入输出带来的灵活性**  
   通过 `GameIO` 把输入输出从游戏逻辑中分离出来，同一套核心代码既能运行在命令行，也能运行在 Swing 图形界面。这让我认识到良好抽象可以减少重复代码，并为后续扩展提供空间。

4. **测试是重构的安全网**  
   在重构命令分派和扩充物品、玩家功能时，单元测试帮助我及时发现回归问题。尤其是命令解析、负重上限和完整游戏流程测试，使每次改动都更加有把握。

5. **迭代开发的体验**  
   本项目经历了“阅读理解 → 规范标注 → 设计重构 → 功能扩充 → 界面优化 → 测试验证”的逐步迭代。相比一次性写完所有代码，分阶段提交和验证更容易定位问题，也更符合实际软件开发流程。
