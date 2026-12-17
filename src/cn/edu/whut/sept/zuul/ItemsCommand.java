package cn.edu.whut.sept.zuul;

/**
 * {@code items} 命令处理器。
 * <p>
 * 打印当前房间内所有物品及总重量，以及玩家随身物品及总重量。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class ItemsCommand implements GameCommand
{
    /**
     * 构造 items 命令处理器。
     */
    public ItemsCommand()
    {
    }

    /**
     * 执行 items 命令。
     *
     * @param game 当前游戏实例
     * @param command 用户输入的 items 命令
     * @return 始终返回 false，表示游戏继续
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        game.showItems();
        return false;
    }
}
