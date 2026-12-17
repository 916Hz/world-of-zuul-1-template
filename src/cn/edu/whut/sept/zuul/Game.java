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
 * @version 1.2
 */
package cn.edu.whut.sept.zuul;

import java.util.Arrays;
import java.util.List;
import java.util.Random;

/**
 * 游戏主控类（类级注释见文件顶部包声明之前）。
 * <p>
 * 本类负责：创建房间与物品、创建玩家、驱动主循环、解析并分派命令。
 * 命令分派委托给 {@link CommandDispatcher}；输入输出通过 {@link GameIO} 抽象，
 * 因此同一套逻辑既支持命令行，也支持 Swing 图形界面。
 * </p>
 */
public class Game
{
    /** 游戏输入输出抽象，命令行和 GUI 共用 */
    private final GameIO io;

    /** 命令解析器，负责把用户输入转换为 {@link Command} 对象 */
    private Parser parser;

    /** 玩家对象，保存姓名、当前房间和随身物品 */
    private Player player;

    /** 玩家进入当前房间之前所在的房间，用于 back 命令 */
    private Room previousRoom;

    /** 命令分派器，维护命令词到具体处理器的映射 */
    private final CommandDispatcher dispatcher;

    /**
     * 创建使用命令行 IO 的游戏实例。
     */
    public Game()
    {
        this(new ConsoleIO());
    }

    /**
     * 创建游戏并注入指定的输入输出实现。
     *
     * @param io 游戏 IO，不能为 null
     * @throws IllegalArgumentException 如果 {@code io} 为 null
     */
    public Game(GameIO io)
    {
        if (io == null) {
            throw new IllegalArgumentException("io must not be null");
        }
        this.io = io;
        // 先创建房间、物品和玩家，再把玩家放在起点房间
        createRooms();
        // 建立命令处理器映射；命令词列表也由此统一产生
        dispatcher = createCommandDispatcher(io);
        // 用分派器提供的命令词和同一个 IO 初始化解析器
        parser = new Parser(new CommandWords(dispatcher.getCommandWords()), io);
    }

    /**
     * 创建所有房间、连接出口、放置物品，并创建玩家。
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

        // 为房间放置普通物品，使 take/drop/items/look 有可操作内容
        outside.addItem(new Item("map", "a campus map", 1));
        theater.addItem(new Item("book", "a lecture notebook", 2));
        pub.addItem(new Item("beer", "a cold drink", 3));
        lab.addItem(new Item("computer", "a broken computer", 10));
        office.addItem(new Item("key", "an office key", 1));

        // 随机选择一个房间放置魔法饼干
        List<Room> rooms = Arrays.asList(outside, theater, pub, lab, office);
        Room cookieRoom = rooms.get(new Random().nextInt(rooms.size()));
        cookieRoom.addItem(new Item("cookie", "a magic cookie", 1));

        // 创建玩家：初始负重上限为 20，吃魔法饼干后可提升
        player = new Player("Adventurer", outside, 20);
        previousRoom = null;
    }

    /**
     * 创建命令分派器并注册所有支持的命令。
     *
     * @param io 游戏 IO，用于分派器输出提示信息
     * @return 已注册好全部命令处理器的分派器
     */
    private CommandDispatcher createCommandDispatcher(GameIO io)
    {
        CommandDispatcher result = new CommandDispatcher(io);
        // 先注册原样例的三个命令，保持 help 输出前缀稳定
        result.register("go", new GoCommand());
        result.register("quit", new QuitCommand());
        result.register("help", new HelpCommand());
        // 功能扩充 i、ii、v 对应的新命令
        result.register("look", new LookCommand());
        result.register("back", new BackCommand());
        result.register("take", new TakeCommand());
        result.register("drop", new DropCommand());
        result.register("items", new ItemsCommand());
        result.register("eat", new EatCommand());
        return result;
    }

    /**
     * 游戏主控循环，直到用户输入退出命令后结束整个程序。
     */
    public void play()
    {
        // 打印欢迎信息和初始房间描述
        printWelcome();

        boolean finished = false;
        while (! finished) {
            // 每次循环读取并解析一条用户命令
            Command command = parser.getCommand();
            // 处理命令；返回 true 表示用户请求退出
            finished = processCommand(command);
        }
        // 循环结束后打印告别信息
        io.println("Thank you for playing.  Good bye.");
    }

    /**
     * 返回玩家对象，便于测试和扩展。
     *
     * @return 当前玩家对象
     */
    public Player getPlayer()
    {
        return player;
    }

    /**
     * 向用户输出欢迎信息。
     */
    private void printWelcome()
    {
        io.println("");
        io.println("Welcome to the World of Zuul!");
        io.println("World of Zuul is a new, incredibly boring adventure game.");
        io.println("Type 'help' if you need help.");
        io.println("");
        // 显示玩家起始房间的完整描述
        io.println(player.getCurrentRoom().getLongDescription());
    }

    /**
     * 执行用户输入的游戏指令。
     *
     * @param command 待处理的游戏指令，由解析器从用户输入内容生成
     * @return 如果执行的是游戏结束指令，则返回 true，否则返回 false
     */
    private boolean processCommand(Command command)
    {
        // 由分派器查找处理器并执行命令，返回是否需要结束游戏
        return dispatcher.dispatch(command, this);
    }

    /**
     * 执行 help 指令，输出帮助信息和全部可用命令。
     */
    void printHelp()
    {
        io.println("You are lost. You are alone. You wander");
        io.println("around at the university.");
        io.println("");
        io.println("Your command words are:");
        // 委托解析器通过 GameIO 打印合法命令列表
        parser.showCommands();
    }

    /**
     * 执行 go 指令，向房间的指定方向出口移动。
     *
     * @param command 包含移动方向的命令对象
     */
    void goRoom(Command command)
    {
        if(!command.hasSecondWord()) {
            io.println("Go where?");
            return;
        }

        String direction = command.getSecondWord();
        Room current = player.getCurrentRoom();
        Room nextRoom = current.getExit(direction);

        if (nextRoom == null) {
            io.println("There is no door!");
        }
        else {
            // 记录上一个房间，供 back 命令使用
            previousRoom = current;
            player.setCurrentRoom(nextRoom);
            io.println(nextRoom.getLongDescription());
        }
    }

    /**
     * 执行 back 指令，把玩家带回上一个房间（只回退一步）。
     */
    void back()
    {
        if (previousRoom == null) {
            io.println("You can't go back any further!");
            return;
        }

        Room target = previousRoom;
        previousRoom = player.getCurrentRoom();
        player.setCurrentRoom(target);
        io.println(target.getLongDescription());
    }

    /**
     * 执行 look 指令，输出当前房间信息和房间内所有物品。
     */
    void look()
    {
        io.println(player.getCurrentRoom().getLookDescription());
    }

    /**
     * 执行 take 指令，把房间内的指定物品拾取到背包。
     *
     * @param command 带有物品名称的 take 命令
     */
    void takeItem(Command command)
    {
        if (!command.hasSecondWord()) {
            io.println("Take what?");
            return;
        }

        String name = command.getSecondWord();
        Room room = player.getCurrentRoom();
        Item item = room.getItem(name);

        if (item == null) {
            io.println("There is no such item here.");
            return;
        }

        if (!player.addItem(item)) {
            // 负重超限时物品仍留在房间里
            io.println("You can't carry that much weight!");
            return;
        }

        room.removeItem(name);
        io.println("You took the " + item.getName() + ".");
    }

    /**
     * 执行 drop 指令，丢弃指定物品或全部物品到当前房间。
     *
     * @param command 带有物品名称或 all 的 drop 命令
     */
    void dropItem(Command command)
    {
        if (!command.hasSecondWord()) {
            io.println("Drop what?");
            return;
        }

        String name = command.getSecondWord();
        Room room = player.getCurrentRoom();

        if (name.equalsIgnoreCase("all")) {
            List<Item> dropped = player.removeAllItems();
            if (dropped.isEmpty()) {
                io.println("You have nothing to drop.");
                return;
            }
            for (Item item : dropped) {
                room.addItem(item);
            }
            io.println("You dropped all your items.");
            return;
        }

        Item item = player.removeItem(name);
        if (item == null) {
            io.println("You don't have that item.");
            return;
        }

        room.addItem(item);
        io.println("You dropped the " + item.getName() + ".");
    }

    /**
     * 执行 items 指令，输出房间和玩家的物品及总重量。
     */
    void showItems()
    {
        Room room = player.getCurrentRoom();

        io.println("Items in this room:");
        List<Item> roomItems = room.getItems();
        if (roomItems.isEmpty()) {
            io.println("  none");
        }
        else {
            for (Item item : roomItems) {
                io.println("  " + item);
            }
        }
        io.println("Total weight in room: " + room.getTotalWeight());

        io.println("Your items:");
        List<Item> playerItems = player.getItems();
        if (playerItems.isEmpty()) {
            io.println("  none");
        }
        else {
            for (Item item : playerItems) {
                io.println("  " + item);
            }
        }
        io.println("Total weight carried: " + player.getTotalWeight()
                + " / " + player.getCarryingCapacity());
    }

    /**
     * 执行 eat 指令，当前仅支持吃魔法饼干以提升负重上限。
     *
     * @param command 带有 cookie 参数的 eat 命令
     */
    void eatCookie(Command command)
    {
        if (!command.hasSecondWord() || !command.getSecondWord().equalsIgnoreCase("cookie")) {
            io.println("Eat what?");
            return;
        }

        Item cookie = player.removeItem("cookie");
        if (cookie == null) {
            io.println("You don't have a magic cookie.");
            return;
        }

        player.increaseCarryingCapacity(50);
        io.println("You ate the magic cookie. Your carrying capacity is now "
                + player.getCarryingCapacity() + ".");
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
            io.println("Quit what?");
            return false;
        }
        return true;
    }
}
