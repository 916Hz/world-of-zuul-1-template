package cn.edu.whut.sept.zuul;

import java.util.Arrays;

/**
 * {@link Parser} 类的单元测试。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.3
 */
public class ParserTest
{
    /**
     * 构造测试对象。
     */
    public ParserTest()
    {
    }

    /**
     * 测试入口。
     *
     * @param args 命令行参数，未使用
     */
    public static void main(String[] args)
    {
        TestIO io = new TestIO("go east", "help", "xyz abc", "take");
        Parser parser = new Parser(
                new CommandWords(Arrays.asList("go", "help", "take")), io);

        Command go = parser.getCommand();
        check("go".equals(go.getCommandWord()), "应解析出命令词 go");
        check("east".equals(go.getSecondWord()), "应解析出方向 east");

        Command help = parser.getCommand();
        check("help".equals(help.getCommandWord()), "应解析出命令词 help");
        check(!help.hasSecondWord(), "help 命令不应带第二个词");

        Command unknown = parser.getCommand();
        check(unknown.isUnknown(), "非法命令应解析为未知命令");

        Command take = parser.getCommand();
        check("take".equals(take.getCommandWord()), "应解析出命令词 take");
        check(io.getOutput().contains("> "), "解析时应输出提示符");

        System.out.println("ParserTest passed.");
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
