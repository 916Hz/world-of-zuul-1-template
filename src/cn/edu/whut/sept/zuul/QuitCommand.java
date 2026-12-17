package cn.edu.whut.sept.zuul;

/**
 * {@code quit} 命令处理器。
 * <p>
 * 调用 {@link Game#quit(Command)} 判断用户是否确认退出，并直接返回结果。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.1
 */
public class QuitCommand implements GameCommand
{
    /**
     * 构造 quit 命令处理器。
     */
    public QuitCommand()
    {
    }

    /**
     * 执行 quit 命令。
     *
     * @param game 当前游戏实例
     * @param command 用户输入的 quit 命令
     * @return 游戏需要退出时返回 true，否则返回 false
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        // quit 的确认逻辑由 Game 提供，这里只转发其返回值
        return game.quit(command);
    }
}
