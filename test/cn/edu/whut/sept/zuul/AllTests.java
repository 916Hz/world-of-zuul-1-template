package cn.edu.whut.sept.zuul;

import java.util.function.Consumer;

/**
 * 全部单元测试的统一入口。
 * <p>
 * 依次运行各测试类并统计通过/失败数量。任意测试失败时进程以非零状态退出，
 * 便于命令行或持续集成环境检查。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.3
 */
public class AllTests
{
    /**
     * 构造测试入口对象。
     */
    public AllTests()
    {
    }

    /**
     * 运行全部测试。
     *
     * @param args 命令行参数，未使用
     */
    public static void main(String[] args)
    {
        int passed = 0;
        int failed = 0;

        failed += run("CommandTest", CommandTest::main);
        failed += run("CommandWordsTest", CommandWordsTest::main);
        failed += run("ParserTest", ParserTest::main);
        failed += run("ItemTest", ItemTest::main);
        failed += run("RoomTest", RoomTest::main);
        failed += run("PlayerTest", PlayerTest::main);
        failed += run("CommandDispatcherTest", CommandDispatcherTest::main);
        failed += run("ExpansionTest", ExpansionTest::main);
        passed = 8 - failed;

        System.out.println();
        System.out.printf("Tests run: 8, Passed: %d, Failed: %d%n", passed, failed);

        if (failed > 0) {
            System.exit(1);
        }
    }

    /**
     * 运行单个测试类并输出结果。
     *
     * @param name 测试类名称
     * @param test 测试方法引用
     * @return 失败返回 1，成功返回 0
     */
    private static int run(String name, Consumer<String[]> test)
    {
        try {
            test.accept(new String[0]);
            System.out.println("[PASS] " + name);
            return 0;
        }
        catch (Throwable t) {
            System.out.println("[FAIL] " + name + " : " + t.getMessage());
            t.printStackTrace(System.out);
            return 1;
        }
    }
}
