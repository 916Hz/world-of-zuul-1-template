package cn.edu.whut.sept.zuul;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * 单元测试使用的内存 {@link GameIO} 实现。
 * <p>
 * 按预设列表返回输入，并把所有输出记录到字符串中，便于断言。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.3
 */
public class TestIO implements GameIO
{
    /** 预设输入队列 */
    private final Queue<String> inputs;

    /** 已产生的输出 */
    private final StringBuilder output = new StringBuilder();

    /**
     * 构造测试 IO。
     *
     * @param lines 预设的输入行
     */
    public TestIO(String... lines)
    {
        inputs = new LinkedList<>(Arrays.asList(lines));
    }

    @Override
    public void print(String text)
    {
        output.append(text);
    }

    @Override
    public void println(String text)
    {
        output.append(text).append('\n');
    }

    @Override
    public String readLine()
    {
        if (inputs.isEmpty()) {
            // 输入耗尽后返回 quit，避免被测循环无限等待
            return "quit";
        }
        return inputs.poll();
    }

    /**
     * 返回当前已记录的输出。
     *
     * @return 输出文本
     */
    public String getOutput()
    {
        return output.toString();
    }

    /**
     * 清空已记录的输出。
     */
    public void clearOutput()
    {
        output.setLength(0);
    }
}
