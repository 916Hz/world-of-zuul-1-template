/**
 * 该类是“World-of-Zuul”应用程序的主类。
 * 《World of Zuul》是一款简单的文本冒险游戏。用户可以在一些房间组成的迷宫中探险。
 * 你们可以通过扩展该游戏的功能使它更有趣!.
 *
 * 如果想开始执行这个游戏，用户需要创建Game类的一个实例并调用“play”方法。
 *
 * Game类的实例将创建并初始化所有其他类:它创建所有房间，并将它们连接成迷宫；它创建解析器
 * 接收用户输入，并将用户输入转换成命令后开始运行游戏。
 *
 * @author  Michael Kölling and David J. Barnes
 * @version 1.1
 */
package cn.edu.whut.sept.zuul;

/**
 * 游戏主控类（类级注释见文件顶部包声明之前）。
 * <p>
 * 本类负责：创建房间并连接成迷宫、打印欢迎信息、驱动主循环、解析用户输入并分派命令。
 * 命令分派已委托给 {@link CommandDispatcher}，新增命令不再需要修改本类的分支逻辑。
 * </p>
 */
public class Game
{
    /** 命令解析器，负责把用户输入转换为 {@link Command} 对象 */
    private Parser parser;

    /** 玩家当前所在的房间 */
    private Room currentRoom;

    /** 命令分派器，维护命令词到具体处理器的映射 */
    private final CommandDispatcher dispatcher;

    /**
     * 创建游戏并初始化内部数据、命令分派器和解析器。
     */
    public Game()
    {
        // 先创建房间并建立出口连接，再把玩家放在起点房间
        createRooms();
        // 建立命令处理器映射；命令词列表也由此统一产生
        dispatcher = createCommandDispatcher();
        // 用分派器提供的命令词初始化解析器，保证校验与执行使用同一份配置
        parser = new Parser(new CommandWords(dispatcher.getCommandWords()));
    }

    /**
     * 创建所有房间对象并连接其出口用以构建迷宫。
     */
    private void createRooms()
    {
        Room outside, theater, pub, lab, office;

        // create the rooms：创建五个房间对象，构造参数为房间描述
        outside = new Room("outside the main entrance of the university");
        theater = new Room("in a lecture theater");
        pub = new Room("in a campus pub");
        lab = new Room("in a computing lab");
        office = new Room("in the computing admin office");

        // initialise room exits：按方向把相邻房间连接起来
        outside.setExit("east", theater);
        outside.setExit("south", lab);
        outside.setExit("west", pub);

        theater.setExit("west", outside);

        pub.setExit("east", outside);

        lab.setExit("north", outside);
        lab.setExit("east", office);

        office.setExit("west", lab);

        // start game outside：游戏从大学正门外开始
        currentRoom = outside;
    }

    /**
     * 创建命令分派器并注册所有支持的命令。
     * <p>
     * 新增命令时只需在此处增加一行 {@code register} 调用，
     * 并实现对应的 {@link GameCommand} 接口，无须改动 {@link #processCommand(Command)}。
     * </p>
     *
     * @return 已注册好全部命令处理器的分派器
     */
    private CommandDispatcher createCommandDispatcher()
    {
        CommandDispatcher result = new CommandDispatcher();
        // 注册顺序与样例工程 help 输出顺序保持一致：go quit help
        result.register("go", new GoCommand());
        result.register("quit", new QuitCommand());
        result.register("help", new HelpCommand());
        return result;
    }

    /**
     * 游戏主控循环，直到用户输入退出命令后结束整个程序。
     */
    public void play()
    {
        // 打印欢迎信息和初始房间描述
        printWelcome();

        // Enter the main command loop.  Here we repeatedly read commands and
        // execute them until the game is over.
        boolean finished = false;
        while (! finished) {
            // 每次循环读取并解析一条用户命令
            Command command = parser.getCommand();
            // 处理命令；返回 true 表示用户请求退出
            finished = processCommand(command);
        }
        // 循环结束后打印告别信息
        System.out.println("Thank you for playing.  Good bye.");
    }

    /**
     * 向用户输出欢迎信息。
     */
    private void printWelcome()
    {
        System.out.println();
        System.out.println("Welcome to the World of Zuul!");
        System.out.println("World of Zuul is a new, incredibly boring adventure game.");
        System.out.println("Type 'help' if you need help.");
        System.out.println();
        // 显示玩家起始房间的完整描述
        System.out.println(currentRoom.getLongDescription());
    }

    /**
     * 执行用户输入的游戏指令。
     * <p>
     * 方法本身不再包含任何命令分支，只把命令交给 {@link CommandDispatcher} 处理。
     * </p>
     *
     * @param command 待处理的游戏指令，由解析器从用户输入内容生成
     * @return 如果执行的是游戏结束指令，则返回 true，否则返回 false
     */
    private boolean processCommand(Command command)
    {
        // 由分派器查找处理器并执行命令，返回是否需要结束游戏
        return dispatcher.dispatch(command, this);
    }

    // implementations of user commands:

    /**
     * 执行 help 指令，在终端打印游戏帮助信息。
     * 此处会输出游戏中用户可以输入的命令列表。
     * <p>
     * 由 {@link HelpCommand} 调用，因此访问权限为包内可见。
     * </p>
     */
    void printHelp()
    {
        System.out.println("You are lost. You are alone. You wander");
        System.out.println("around at the university.");
        System.out.println();
        System.out.println("Your command words are:");
        // 委托解析器打印合法命令列表
        parser.showCommands();
    }

    /**
     * 执行 go 指令，向房间的指定方向出口移动。
     * 如果该出口连接了另一个房间，则更新当前房间；否则打印错误提示。
     *
     * @param command 包含移动方向的命令对象
     */
    void goRoom(Command command)
    {
        if(!command.hasSecondWord()) {
            // if there is no second word, we don't know where to go...
            System.out.println("Go where?");
            return;
        }

        // 第二个词就是玩家输入的方向
        String direction = command.getSecondWord();

        // Try to leave current room. 查询当前房间在该方向上的相邻房间
        Room nextRoom = currentRoom.getExit(direction);

        if (nextRoom == null) {
            // There is no door! 该方向没有出口，保持在原房间
            System.out.println("There is no door!");
        }
        else {
            // 存在出口：更新当前房间并输出新房间描述
            currentRoom = nextRoom;
            System.out.println(currentRoom.getLongDescription());
        }
    }

    /**
     * 执行 quit 指令。如果用户只输入 quit 则退出游戏；如果带有额外参数则提示确认信息。
     *
     * @param command 用户输入的退出命令对象
     * @return 如果游戏需要退出则返回 true，否则返回 false
     */
    boolean quit(Command command)
    {
        if(command.hasSecondWord()) {
            // quit 后面还带有参数，按样例逻辑提示用户
            System.out.println("Quit what?");
            return false;
        }
        else {
            // signal that we want to quit：没有额外参数，返回 true 结束主循环
            return true;
        }
    }
}
