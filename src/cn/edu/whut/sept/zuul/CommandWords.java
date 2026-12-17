package cn.edu.whut.sept.zuul;

/**
 * 合法命令集合。
 * <p>
 * 保存游戏中允许出现的命令词，并提供命令校验和命令列表打印功能。
 * 当前版本支持 {@code go}、{@code quit}、{@code help} 三个命令。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class CommandWords
{
    /** 所有合法命令词组成的静态常量数组 */
    private static final String[] validCommands = {
            "go", "quit", "help"
    };

    /**
     * 构造命令集合对象。
     * <p>
     * 当前无须初始化额外状态，保留构造器以便后续扩展。
     * </p>
     */
    public CommandWords()
    {
        // nothing to do at the moment... 当前没有需要初始化的字段
    }

    /**
     * 判断给定字符串是否为合法命令。
     *
     * @param aString 待检查的字符串，可能为 null
     * @return 如果字符串与合法命令之一完全相同则返回 true，否则返回 false
     */
    public boolean isCommand(String aString)
    {
        // 遍历合法命令数组，逐一进行比较
        for(int i = 0; i < validCommands.length; i++) {
            // 使用 equals 精确匹配；aString 为 null 时 equals 返回 false，不会抛出异常
            if(validCommands[i].equals(aString))
                return true;
        }
        // 没有匹配到任何合法命令
        return false;
    }

    /**
     * 在标准输出中打印全部合法命令。
     */
    public void showAll()
    {
        // 逐个打印命令词，命令之间用两个空格分隔
        for(String command: validCommands) {
            System.out.print(command + "  ");
        }
        // 命令列表结束后换行
        System.out.println();
    }
}
