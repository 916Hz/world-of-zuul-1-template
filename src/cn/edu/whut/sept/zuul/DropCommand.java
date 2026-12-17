package cn.edu.whut.sept.zuul;

/**
 * {@code drop} 命令处理器。
 * <p>
 * 把玩家背包中的指定物品丢到当前房间；输入 {@code drop all} 时丢弃全部物品。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class DropCommand implements GameCommand
{
    /**
     * 构造 drop 命令处理器。
     */
    public DropCommand()
    {
    }

    /**
     * 执行 drop 命令。
     *
     * @param game 当前游戏实例
     * @param command 带有物品名称或 all 的 drop 命令
     * @return 始终返回 false，表示游戏继续
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        game.dropItem(command);
        return false;
    }
}
