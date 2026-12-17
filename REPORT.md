# 软件工程实训任务一：代码规范与标注报告

本文档对应 README 中「任务要求」的第 1 项和第 2 项，记录样例工程 `world-of-zuul` 的阅读、结构分析、UML 建模以及 Javadoc 标注情况。

---

## 一、样例工程阅读与结构描述（任务要求 1）

### 1.1 工程运行方式

样例工程是一个基于 Java 的**命令行文本冒险游戏**，没有图形界面。项目已经包含编译好的 `.class` 文件，可直接运行：

```powershell
java -cp out/production/world-of-zuul-1-template cn.edu.whut.sept.zuul.Main
```

也可以在 IDE 中直接运行 `src/cn/edu/whut/sept/zuul/Main.java`。

启动后，终端会输出欢迎信息和当前房间描述，并以 `>` 作为提示符等待用户输入命令：

```text
Welcome to the World of Zuul!
World of Zuul is a new, incredibly boring adventure game.
Type 'help' if you need help.

You are outside the main entrance of the university.
Exits: east south west
>
```

当前版本仅支持三个命令：`help`、`go <方向>`、`quit`。玩家可以在 5 个房间之间移动，没有物品、战斗或胜利条件。

### 1.2 代码部件组成

工程源码位于 `src/cn/edu/whut/sept/zuul/`，共 6 个 Java 类：

| 类名 | 职责 |
| --- | --- |
| `Main` | 程序入口。创建 `Game` 实例并调用 `play()` 启动游戏。 |
| `Game` | 游戏主控类。负责创建房间与迷宫连接、打印欢迎信息、驱动主循环、解析并执行用户命令。 |
| `Parser` | 命令解析器。从标准输入读取一行文本，将其拆分为最多两个单词，并转换为 `Command` 对象。 |
| `CommandWords` | 合法命令集合。保存 `go`、`quit`、`help` 三个命令，提供命令校验与命令列表打印功能。 |
| `Command` | 命令值对象。封装命令词和第二个词，提供访问器与状态判断方法。 |
| `Room` | 房间类。保存房间描述和「方向 -> 相邻房间」的出口映射，提供房间描述与出口查询功能。 |

### 1.3 运行逻辑

1. `Main.main()` 创建 `Game` 对象。
2. `Game` 构造时调用 `createRooms()` 创建 5 个房间并设置出口，再创建 `Parser`。
3. `Game.play()` 打印欢迎信息后进入 `while` 主循环。
4. 每轮循环通过 `parser.getCommand()` 读取用户输入并得到 `Command` 对象。
5. `Game.processCommand()` 根据命令词分派到 `printHelp()`、`goRoom()` 或 `quit()`。
6. 当 `quit()` 返回 `true` 时循环结束，打印再见信息。

### 1.4 房间拓扑结构

```text
                 outside（大学正门外）
               /        |         \
          east/     south|          \west
         theater       lab           pub
           |             |            |
         west          east         east
           |             |            |
         outside      office       outside
                         |
                        west
                         |
                        lab
```

- `outside`：东到 `theater`，南到 `lab`，西到 `pub`
- `theater`：西回 `outside`
- `pub`：东回 `outside`
- `lab`：北回 `outside`，东到 `office`
- `office`：西回 `lab`

### 1.5 UML 类图

以下类图使用 Mermaid 描述样例工程的组成与类之间的关系：

```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }

    class Game {
        -Parser parser
        -Room currentRoom
        +Game()
        +play() void
        -createRooms() void
        -printWelcome() void
        -processCommand(Command command) boolean
        -printHelp() void
        -goRoom(Command command) void
        -quit(Command command) boolean
    }

    class Parser {
        -CommandWords commands
        -Scanner reader
        +Parser()
        +getCommand() Command
        +showCommands() void
    }

    class CommandWords {
        -String[] validCommands
        +CommandWords()
        +isCommand(String aString) boolean
        +showAll() void
    }

    class Command {
        -String commandWord
        -String secondWord
        +Command(String firstWord, String secondWord)
        +getCommandWord() String
        +getSecondWord() String
        +isUnknown() boolean
        +hasSecondWord() boolean
    }

    class Room {
        -String description
        -HashMap~String, Room~ exits
        +Room(String description)
        +setExit(String direction, Room neighbor) void
        +getShortDescription() String
        +getLongDescription() String
        -getExitString() String
        +getExit(String direction) Room
    }

    Main ..> Game : 创建并调用 play()
    Game --> Parser : 使用
    Game --> Room : 维护 currentRoom
    Game ..> Command : 处理命令
    Parser --> CommandWords : 使用
    Parser ..> Command : 创建
    Room o-- Room : exits 自关联
```

### 1.6 结构特点分析

- `Main` 只负责启动，业务逻辑全部委托给 `Game`，入口简单清晰。
- `Game` 承担了房间初始化、命令分派、移动处理等职责，是典型的集中控制结构。
- `Parser` 将「字符串输入 -> 命令对象」的转换独立出来，降低了 `Game` 的输入处理复杂度。
- `Room` 使用 `HashMap<String, Room>` 保存出口，使得新增方向无需修改类结构。
- 当前 `processCommand()` 使用一串 `if/else` 分派命令。README 中也指出：新增命令时需要新增分支，后续可通过命令模式等方式重构，但本次任务 1、2 仅做分析与标注，不改变原有逻辑。

---

## 二、代码 Javadoc 标注（任务要求 2）

### 2.1 标注范围

按照 Javadoc 规范，对以下层次进行了注释补充：

- **包**：新增 `package-info.java`，对整个 `cn.edu.whut.sept.zuul` 包进行说明。
- **类**：为 `Main`、`Game`、`Parser`、`CommandWords`、`Command`、`Room` 补充类级 Javadoc。
- **方法与构造器**：补充功能说明，并添加 `@param`、`@return` 标签。
- **字段**：说明字段含义。
- **代码片段与语句**：在关键循环、条件判断、命令分派、房间连接等位置补充行内注释。

### 2.2 标注原则

- 除为 `Main` 增加一个用于承载 Javadoc 的空构造器外，只增加注释，不修改原有可执行语句，保证程序行为不变。
- 注释使用中文，与 README 中给出的 `Game` 类样例风格保持一致。
- 对空实现（如 `CommandWords()`）也说明其当前状态，避免读者误解。
- 对自关联、静态常量、命令对象等设计意图进行说明。

### 2.3 标注后的验证

完成标注后，重新编译源码并运行示例命令，确认输出与原样例工程一致：

```powershell
javac -d <输出目录> src/cn/edu/whut/sept/zuul/*.java
java -cp <输出目录> cn.edu.whut.sept.zuul.Main
```

示例输入：

```text
help
go east
go west
quit
```

示例输出：

```text
Your command words are:
go  quit  help

You are in a lecture theater.
Exits: west

You are outside the main entrance of the university.
Exits: east south west

Thank you for playing.  Good bye.
```

---

## 三、当前完成状态

- [x] 任务要求 1：运行并理解样例工程，完成结构描述与 UML 类图。
- [x] 任务要求 2：按 Javadoc 规范完成包、类、方法、参数、字段和关键语句的注释标注。
- [ ] 任务要求 3：功能改进与扩充（尚未开始）。
- [ ] 任务要求 4/5：功能扩充与单元测试（尚未开始）。
