# World of Zuul UML 类图

本文件单独保存样例工程的 UML 建模，使用 Mermaid 语法描述类、属性、方法以及类之间的关系。任务 3 完成命令模式重构，任务 4 完成物品、玩家、回退、图形界面等扩充，类图已同步更新。

```mermaid
classDiagram
    class Main {
        +Main()
        +main(String[] args) void
    }

    class GuiMain {
        -Game game
        -SwingIO io
        -JTextField input
        -JLabel statusLabel
        -DefaultListModel~Item~ roomItemsModel
        -DefaultListModel~Item~ bagItemsModel
        -JList~Item~ roomItemList
        -JList~Item~ bagItemList
        +GuiMain()
        +main(String[] args) void
        -createAndShowGui() void
        -createOutputArea() JTextArea
        -createListPanel(String title, JList~Item~ list) JPanel
        -addCommandButton(JPanel panel, String text, String command) void
        -addPickupButton(JPanel panel) void
        -addDropButton(JPanel panel) void
        -submit(JTextField field, SwingIO swingIO) void
        -refreshStatus() void
    }

    class Game {
        -GameIO io
        -Parser parser
        -Player player
        -Room previousRoom
        -CommandDispatcher dispatcher
        +Game()
        +Game(GameIO io)
        +play() void
        +getPlayer() Player
        -createRooms() void
        -createCommandDispatcher(GameIO io) CommandDispatcher
        -printWelcome() void
        -processCommand(Command command) boolean
        ~printHelp() void
        ~goRoom(Command command) void
        ~back() void
        ~look() void
        ~takeItem(Command command) void
        ~dropItem(Command command) void
        ~showItems() void
        ~eatCookie(Command command) void
        ~quit(Command command) boolean
    }

    class Parser {
        -CommandWords commands
        -GameIO io
        +Parser(CommandWords commands)
        +Parser(CommandWords commands, GameIO io)
        +getCommand() Command
        +showCommands() void
    }

    class CommandWords {
        -Set~String~ validCommands
        +CommandWords()
        +CommandWords(Collection~String~ commands)
        +isCommand(String aString) boolean
        +getValidCommands() Set~String~
        +showAll() void
        +showAll(GameIO io) void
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
        -List~Item~ items
        +Room(String description)
        +setExit(String direction, Room neighbor) void
        +getShortDescription() String
        +getLongDescription() String
        +getLookDescription() String
        +addItem(Item item) void
        +removeItem(String name) Item
        +getItem(String name) Item
        +getItems() List~Item~
        +getTotalWeight() int
        +getExit(String direction) Room
        -getExitString() String
    }

    class Item {
        -String name
        -String description
        -int weight
        +Item(String name, String description, int weight)
        +getName() String
        +getDescription() String
        +getWeight() int
    }

    class Player {
        -String name
        -Room currentRoom
        -List~Item~ items
        -int carryingCapacity
        +Player(String name, Room currentRoom, int carryingCapacity)
        +getName() String
        +getCurrentRoom() Room
        +setCurrentRoom(Room room) void
        +addItem(Item item) boolean
        +removeItem(String name) Item
        +removeAllItems() List~Item~
        +getItem(String name) Item
        +getItems() List~Item~
        +getTotalWeight() int
        +getCarryingCapacity() int
        +increaseCarryingCapacity(int amount) void
    }

    class GameIO {
        <<interface>>
        +print(String text) void
        +println(String text) void
        +readLine() String
    }

    class ConsoleIO {
        +ConsoleIO()
        +print(String text) void
        +println(String text) void
        +readLine() String
    }

    class SwingIO {
        -JTextArea output
        -BlockingQueue~String~ inputQueue
        -Runnable updateListener
        +SwingIO(JTextArea output)
        +setUpdateListener(Runnable listener) void
        +submit(String line) void
        +print(String text) void
        +println(String text) void
        +readLine() String
    }

    class GameCommand {
        <<interface>>
        +execute(Game game, Command command) boolean
    }

    class HelpCommand {
        +HelpCommand()
        +execute(Game game, Command command) boolean
    }

    class GoCommand {
        +GoCommand()
        +execute(Game game, Command command) boolean
    }

    class QuitCommand {
        +QuitCommand()
        +execute(Game game, Command command) boolean
    }

    class LookCommand {
        +LookCommand()
        +execute(Game game, Command command) boolean
    }

    class BackCommand {
        +BackCommand()
        +execute(Game game, Command command) boolean
    }

    class TakeCommand {
        +TakeCommand()
        +execute(Game game, Command command) boolean
    }

    class DropCommand {
        +DropCommand()
        +execute(Game game, Command command) boolean
    }

    class ItemsCommand {
        +ItemsCommand()
        +execute(Game game, Command command) boolean
    }

    class EatCommand {
        +EatCommand()
        +execute(Game game, Command command) boolean
    }

    class CommandDispatcher {
        +CommandDispatcher()
        +CommandDispatcher(GameIO io)
        -Map~String, GameCommand~ handlers
        -GameIO io
        +register(String word, GameCommand handler) boolean
        +isCommand(String word) boolean
        +getCommandWords() Set~String~
        +dispatch(Command command, Game game) boolean
    }

    Main ..> Game : 创建并调用 play()
    GuiMain ..> Game : 创建并调用 play()
    GuiMain ..> SwingIO : 创建
    GameIO <|.. ConsoleIO
    GameIO <|.. SwingIO
    Game --> GameIO : 使用
    Game --> Parser : 使用
    Game --> Player : 使用
    Game --> CommandDispatcher : 使用
    Game ..> Command : 分派
    Parser --> CommandWords : 使用
    Parser --> GameIO : 使用
    Parser ..> Command : 创建
    Player --> Room : 维护当前房间
    Player o-- Item : 携带
    Room o-- Item : 存放
    Room o-- Room : exits 自关联
    CommandDispatcher o-- GameCommand : 注册处理器
    GameCommand <|.. HelpCommand
    GameCommand <|.. GoCommand
    GameCommand <|.. QuitCommand
    GameCommand <|.. LookCommand
    GameCommand <|.. BackCommand
    GameCommand <|.. TakeCommand
    GameCommand <|.. DropCommand
    GameCommand <|.. ItemsCommand
    GameCommand <|.. EatCommand
```
