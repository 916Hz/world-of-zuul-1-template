package cn.edu.whut.sept.zuul;

/**
 * {@code look} 命令处理器。
 * <p>
 * 输出当前房间信息以及房间内所有物品，执行后不结束游戏。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class LookCommand implements GameCommand
{
    /**
     * 构造 look 命令处理器。
     */
    public LookCommand()
    {
    }

    /**
     * 执行 look 命令。
     *
     * @param game 当前游戏实例
     * @param command 用户输入的 look 命令
     * @return 始终返回 false，表示游戏继续
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        game.look();
        return false;
    }
}
