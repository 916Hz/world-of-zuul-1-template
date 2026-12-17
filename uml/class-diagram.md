# World of Zuul UML 类图

本文件单独保存样例工程的 UML 建模，使用 Mermaid 语法描述类、属性、方法以及类之间的关系。

```mermaid
classDiagram
    class Main {
        +Main()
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
