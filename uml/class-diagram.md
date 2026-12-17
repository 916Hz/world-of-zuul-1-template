# World of Zuul UML 类图

本文件单独保存样例工程的 UML 建模，使用 Mermaid 语法描述类、属性、方法以及类之间的关系。任务 3 已将命令分派重构为命令模式，类图同步更新。

```mermaid
classDiagram
    class Main {
        +Main()
        +main(String[] args) void
    }

    class Game {
        -Parser parser
        -Room currentRoom
        -CommandDispatcher dispatcher
        +Game()
        +play() void
        -createRooms() void
        -createCommandDispatcher() CommandDispatcher
        -printWelcome() void
        -processCommand(Command command) boolean
        ~printHelp() void
        ~goRoom(Command command) void
        ~quit(Command command) boolean
    }

    class Parser {
        -CommandWords commands
        -Scanner reader
        +Parser(CommandWords commands)
        +getCommand() Command
        +showCommands() void
    }

    class CommandWords {
        -Set~String~ validCommands
        +CommandWords()
        +CommandWords(Collection~String~ commands)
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

    class CommandDispatcher {
        +CommandDispatcher()
        -Map~String, GameCommand~ handlers
        +register(String word, GameCommand handler) boolean
        +isCommand(String word) boolean
        +getCommandWords() Set~String~
        +dispatch(Command command, Game game) boolean
    }

    Main ..> Game : 创建并调用 play()
    Game --> Parser : 使用
    Game --> Room : 维护 currentRoom
    Game ..> Command : 分派
    Game --> CommandDispatcher : 使用
    Game ..> CommandWords : 由分派器提供命令词
    Parser --> CommandWords : 使用
    Parser ..> Command : 创建
    CommandDispatcher o-- GameCommand : 注册处理器
    GameCommand <|.. HelpCommand
    GameCommand <|.. GoCommand
    GameCommand <|.. QuitCommand
    HelpCommand ..> Game : 调用 printHelp()
    GoCommand ..> Game : 调用 goRoom()
    QuitCommand ..> Game : 调用 quit()
    Room o-- Room : exits 自关联
```
