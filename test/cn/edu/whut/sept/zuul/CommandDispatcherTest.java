package cn.edu.whut.sept.zuul;

/**
 * {@link CommandDispatcher} 的轻量级验证类。
 * <p>
 * 不依赖 JUnit，直接用 {@code main} 方法运行，用于验证任务 3 的命令模式重构：
 * 注册、命令词同步、分派执行和未知命令处理。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.1
 */
public class CommandDispatcherTest
{
    /**
     * 测试入口。
     *
     * @param args 命令行参数，未使用
     */
    public static void main(String[] args)
    {
        testRegisterAndLookup();
        testDispatch();
        testUnknownCommand();
        System.out.println("All CommandDispatcher tests passed.");
    }

    /**
     * 验证命令注册、重复注册、命令查询以及命令集合同步。
     */
    private static void testRegisterAndLookup()
    {
        CommandDispatcher dispatcher = new CommandDispatcher();
        GameCommand handler = new GameCommand() {
            @Override
            public boolean execute(Game game, Command command) {
                return false;
            }
        };

        check(dispatcher.register("test", handler), "注册新命令应返回 true");
        check(!dispatcher.register("test", handler), "重复注册同一命令应返回 false");
        check(dispatcher.isCommand("test"), "已注册命令应被识别");
        check(!dispatcher.isCommand("missing"), "未注册命令不应被识别");
        check(dispatcher.getCommandWords().contains("test"), "命令词应出现在注册列表中");

        CommandWords words = new CommandWords(dispatcher.getCommandWords());
        check(words.isCommand("test"), "CommandWords 应与分派器保持同步");
    }

    /**
     * 验证分派器会调用对应处理器并返回其结果。
     */
    private static void testDispatch()
    {
        final boolean[] executed = { false };
        CommandDispatcher dispatcher = new CommandDispatcher();
        dispatcher.register("flag", new GameCommand() {
            @Override
            public boolean execute(Game game, Command command) {
                executed[0] = true;
                return true;
            }
        });

        boolean result = dispatcher.dispatch(new Command("flag", null), null);
        check(result, "处理器返回 true 时 dispatch 应返回 true");
        check(executed[0], "命令处理器应被调用");
    }

    /**
     * 验证未知命令不会结束游戏。
     */
    private static void testUnknownCommand()
    {
        CommandDispatcher dispatcher = new CommandDispatcher();
        dispatcher.register("go", new GoCommand());

        boolean result = dispatcher.dispatch(new Command(null, "east"), null);
        check(!result, "未知命令不应结束游戏");
    }

    /**
     * 简单断言辅助方法。
     *
     * @param condition 期望为 true 的条件
     * @param message 条件不成立时的提示信息
     */
    private static void check(boolean condition, String message)
    {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
