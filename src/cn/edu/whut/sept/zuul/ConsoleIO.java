package cn.edu.whut.sept.zuul;

import java.util.Scanner;

/**
 * 基于标准输入输出的 {@link GameIO} 实现，用于命令行版本的游戏。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class ConsoleIO implements GameIO
{
    /** 从标准输入读取文本的扫描器 */
    private final Scanner reader;

    /**
     * 构造命令行 IO 对象。
     */
    public ConsoleIO()
    {
        reader = new Scanner(System.in);
    }

    /**
     * 向标准输出打印文本但不换行。
     *
     * @param text 要输出的文本
     */
    @Override
    public void print(String text)
    {
        System.out.print(text);
    }

    /**
     * 向标准输出打印文本并换行。
     *
     * @param text 要输出的文本
     */
    @Override
    public void println(String text)
    {
        System.out.println(text);
    }

    /**
     * 从标准输入读取一行文本。
     *
     * @return 用户输入的一行文本
     */
    @Override
    public String readLine()
    {
        return reader.nextLine();
    }
}
