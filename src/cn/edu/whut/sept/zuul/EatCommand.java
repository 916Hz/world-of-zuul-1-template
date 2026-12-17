package cn.edu.whut.sept.zuul;

/**
 * {@code eat} 命令处理器。
 * <p>
 * 当前仅支持 {@code eat cookie}：吃掉魔法饼干后提高玩家负重上限。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class EatCommand implements GameCommand
{
    /**
     * 构造 eat 命令处理器。
     */
    public EatCommand()
    {
    }

    /**
     * 执行 eat 命令。
     *
     * @param game 当前游戏实例
     * @param command 带有 cookie 参数的 eat 命令
     * @return 始终返回 false，表示游戏继续
     */
    @Override
    public boolean execute(Game game, Command command)
    {
        game.eatCookie(command);
        return false;
    }
}
