package cn.edu.whut.sept.zuul;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/**
 * 合法命令集合。
 * <p>
 * 保存游戏中允许出现的命令词，并提供命令校验和命令列表打印功能。
 * 命令词由 {@link CommandDispatcher} 提供，不再在本类中硬编码，
 * 因此新增命令时只需注册处理器，帮助列表会自动同步。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class CommandWords
{
    /** 合法命令词集合，使用 LinkedHashSet 保持插入顺序 */
    private final Set<String> validCommands;

    /**
     * 构造空的命令集合。
     */
    public CommandWords()
    {
        validCommands = new LinkedHashSet<>();
    }

    /**
     * 根据给定的命令词集合构造命令集合。
     *
     * @param commands 命令词集合，通常由 {@link CommandDispatcher#getCommandWords()} 提供
     */
    public CommandWords(Collection<String> commands)
    {
        validCommands = new LinkedHashSet<>();
        if (commands != null) {
            // 复制一份，避免外部集合变化影响当前对象
            validCommands.addAll(commands);
        }
    }

    /**
     * 判断给定字符串是否为合法命令。
     *
     * @param aString 待检查的字符串，可能为 null
     * @return 如果字符串与合法命令之一完全相同则返回 true，否则返回 false
     */
    public boolean isCommand(String aString)
    {
        // null 不可能是合法命令，直接返回 false
        return aString != null && validCommands.contains(aString);
    }

    /**
     * 返回全部合法命令词。
     *
     * @return 不可修改的命令词集合
     */
    public Set<String> getValidCommands()
    {
        return Collections.unmodifiableSet(validCommands);
    }

    /**
     * 在标准输出中打印全部合法命令。
     */
    public void showAll()
    {
        showAll(new ConsoleIO());
    }

    /**
     * 通过指定的游戏 IO 打印全部合法命令。
     *
     * @param io 用于输出命令列表的游戏 IO
     */
    public void showAll(GameIO io)
    {
        // 按注册顺序逐个打印命令词，命令之间用两个空格分隔
        for(String command: validCommands) {
            io.print(command + "  ");
        }
        // 命令列表结束后换行
        io.println("");
    }
}
