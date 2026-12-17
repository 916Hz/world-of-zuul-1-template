package cn.edu.whut.sept.zuul;

/**
 * {@code go} 命令处理器。
 * <p>
 * 调用 {@link Game#goRoom(Command)} 尝试移动到指定方向的房间，执行后不结束游戏。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.1
 */
public class GoCommand implements GameCommand
{
    /**
     * 构造 go 命令处理器。
     */
    public GoCommand()
    {
    }

    /**
     * 执行 go 命令。
     *
     * @param game 当前游戏实例
     * @param command 带有移动方向的 go 命令
     * @return 始终返回 false，表示游戏继续
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        // 移动逻辑由 Game 维护，命令类只负责触发
        game.goRoom(command);
        return false;
    }
}
