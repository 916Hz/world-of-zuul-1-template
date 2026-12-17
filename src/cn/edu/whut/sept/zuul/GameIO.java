package cn.edu.whut.sept.zuul;

/**
 * 游戏输入输出抽象。
 * <p>
 * 通过把输入和输出从具体设备中抽象出来，同一套游戏逻辑既可以运行在命令行中，
 * 也可以运行在图形界面中。命令行实现见 {@link ConsoleIO}，图形界面实现见 {@link SwingIO}。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public interface GameIO
{
    /**
     * 输出文本但不换行。
     *
     * @param text 要输出的文本
     */
    void print(String text);

    /**
     * 输出文本并换行。
     *
     * @param text 要输出的文本
     */
    void println(String text);

    /**
     * 读取用户输入的一行文本。
     *
     * @return 用户输入的一行文本
     */
    String readLine();
}
