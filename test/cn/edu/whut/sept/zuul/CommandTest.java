package cn.edu.whut.sept.zuul;

/**
 * {@link Command} 类的单元测试。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.3
 */
public class CommandTest
{
    /**
     * 构造测试对象。
     */
    public CommandTest()
    {
    }

    /**
     * 测试入口。
     *
     * @param args 命令行参数，未使用
     */
    public static void main(String[] args)
    {
        Command command = new Command("go", "east");
        check("go".equals(command.getCommandWord()), "命令词应为 go");
        check("east".equals(command.getSecondWord()), "第二个词应为 east");
        check(!command.isUnknown(), "合法命令不应被判为未知");
        check(command.hasSecondWord(), "应识别到第二个词");

        Command unknown = new Command(null, "east");
        check(unknown.isUnknown(), "命令词为 null 时应判为未知命令");

        Command help = new Command("help", null);
        check(!help.hasSecondWord(), "help 命令不应有第二个词");

        System.out.println("CommandTest passed.");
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
