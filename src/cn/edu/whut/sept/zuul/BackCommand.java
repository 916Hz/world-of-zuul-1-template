package cn.edu.whut.sept.zuul;

/**
 * {@code back} 命令处理器。
 * <p>
 * 将玩家带回上一个房间。本实现只回退一步，对应功能扩充项 ii。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class BackCommand implements GameCommand
{
    /**
     * 构造 back 命令处理器。
     */
    public BackCommand()
    {
    }

    /**
     * 执行 back 命令。
     *
     * @param game 当前游戏实例
     * @param command 用户输入的 back 命令
     * @return 始终返回 false，表示游戏继续
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        game.back();
        return false;
    }
}
