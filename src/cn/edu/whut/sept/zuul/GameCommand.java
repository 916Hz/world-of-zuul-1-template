package cn.edu.whut.sept.zuul;

/**
 * 游戏命令处理器接口，采用命令模式封装一种用户命令的行为。
 * <p>
 * 每种命令对应一个实现类。新增命令时只需新增一个实现类并注册到
 * {@link CommandDispatcher}，无须修改 {@link Game} 中的分支逻辑。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.1
 */
public interface GameCommand
{
    /**
     * 执行该命令。
     *
     * @param game 当前游戏实例，提供房间、解析器等上下文
     * @param command 用户输入的命令对象
     * @return 如果执行后需要结束游戏则返回 true，否则返回 false
     */
    boolean execute(Game game, Command command);
}
