package cn.edu.whut.sept.zuul;

/**
 * {@code take} 命令处理器。
 * <p>
 * 把当前房间内的指定物品拾取到玩家背包，超过负重上限时给出提示。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class TakeCommand implements GameCommand
{
    /**
     * 构造 take 命令处理器。
     */
    public TakeCommand()
    {
    }

    /**
     * 执行 take 命令。
     *
     * @param game 当前游戏实例
     * @param command 带有物品名称的 take 命令
     * @return 始终返回 false，表示游戏继续
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        game.takeItem(command);
        return false;
    }
}
