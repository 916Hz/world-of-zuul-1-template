package cn.edu.whut.sept.zuul;

/**
 * {@code help} 命令处理器。
 * <p>
 * 调用 {@link Game#printHelp()} 输出帮助信息，执行后不结束游戏。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.1
 */
public class HelpCommand implements GameCommand
{
    /**
     * 构造 help 命令处理器。
     */
    public HelpCommand()
    {
    }

    /**
     * 执行 help 命令。
     *
     * @param game 当前游戏实例
     * @param command 用户输入的 help 命令
     * @return 始终返回 false，表示游戏继续
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        // 帮助信息的打印逻辑仍由 Game 提供，命令类只负责分派
        game.printHelp();
        return false;
    }
}
