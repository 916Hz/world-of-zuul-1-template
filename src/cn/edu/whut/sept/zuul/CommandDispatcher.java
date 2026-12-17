package cn.edu.whut.sept.zuul;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/**
 * 命令分派器。
 * <p>
 * 维护「命令词 -> 处理器」的映射，负责命令校验、命令分派以及合法命令列表的提供。
 * 新增命令时只需调用 {@link #register(String, GameCommand)} 注册处理器，
 * 命令词会自动进入帮助列表，无须修改 {@link Game} 中的 {@code if/else} 分支。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class CommandDispatcher
{
    /** 使用 LinkedHashMap 保持注册顺序，使 help 输出的命令列表顺序稳定 */
    private final Map<String, GameCommand> handlers = new LinkedHashMap<>();

    /** 游戏 IO，用于输出未知命令等提示信息 */
    private final GameIO io;

    /**
     * 构造使用命令行 IO 的命令分派器。
     */
    public CommandDispatcher()
    {
        this(new ConsoleIO());
    }

    /**
     * 构造命令分派器并注入游戏 IO。
     *
     * @param io 游戏 IO，不能为 null
     */
    public CommandDispatcher(GameIO io)
    {
        if (io == null) {
            throw new IllegalArgumentException("io must not be null");
        }
        this.io = io;
    }

    /**
     * 注册一个命令处理器。
     *
     * @param word 命令词，例如 go
     * @param handler 对应的命令处理器
     * @return 如果该命令词此前未注册则返回 true；如果覆盖了已有处理器则返回 false
     */
    public boolean register(String word, GameCommand handler)
    {
        if (word == null || handler == null) {
            return false;
        }
        // put 返回旧值；旧值为 null 表示这是一次新增注册
        return handlers.put(word, handler) == null;
    }

    /**
     * 判断命令词是否已经注册。
     *
     * @param word 待检查的命令词
     * @return 已注册返回 true，否则返回 false
     */
    public boolean isCommand(String word)
    {
        return word != null && handlers.containsKey(word);
    }

    /**
     * 返回所有已注册的命令词，顺序与注册顺序一致。
     *
     * @return 不可修改的命令词集合
     */
    public Set<String> getCommandWords()
    {
        // 返回只读视图，避免外部直接修改内部映射
        return Collections.unmodifiableSet(handlers.keySet());
    }

    /**
     * 分派并执行命令。
     *
     * @param command 用户输入的命令对象
     * @param game 当前游戏实例，作为命令执行的上下文
     * @return 如果命令执行后需要结束游戏则返回 true，否则返回 false
     */
    public boolean dispatch(Command command, Game game)
    {
        if (command == null || command.isUnknown()) {
            // 未知命令：保持原样例行为的提示信息
            io.println("I don't know what you mean...");
            return false;
        }

        GameCommand handler = handlers.get(command.getCommandWord());
        if (handler == null) {
            // 理论上 Parser 只会返回已注册命令；此处保留兜底以增强健壮性
            io.println("I don't know what you mean...");
            return false;
        }

        // 命令模式的核心：由具体处理器执行命令
        return handler.execute(game, command);
    }
}
