package cn.edu.whut.sept.zuul;

import java.util.Arrays;

/**
 * {@link CommandWords} 类的单元测试。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.3
 */
public class CommandWordsTest
{
    /**
     * 构造测试对象。
     */
    public CommandWordsTest()
    {
    }

    /**
     * 测试入口。
     *
     * @param args 命令行参数，未使用
     */
    public static void main(String[] args)
    {
        CommandWords words = new CommandWords(Arrays.asList("go", "quit", "help"));

        check(words.isCommand("go"), "go 应为合法命令");
        check(words.isCommand("quit"), "quit 应为合法命令");
        check(words.isCommand("help"), "help 应为合法命令");
        check(!words.isCommand("GO"), "命令匹配应区分大小写");
        check(!words.isCommand(null), "null 不应是合法命令");
        check(words.getValidCommands().size() == 3, "应包含 3 个命令");

        boolean immutable = false;
        try {
            words.getValidCommands().add("back");
        }
        catch (UnsupportedOperationException e) {
            immutable = true;
        }
        check(immutable, "命令集合应是不可修改的视图");

        System.out.println("CommandWordsTest passed.");
    }

    /**
     * 简单断言辅助方法。
     *
     * @param condition 期望为 true 的条件
     * @param message 条件不成立时的提示信息
     */
    private static void check(boolean condition, String message)
    {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
