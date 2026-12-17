package cn.edu.whut.sept.zuul;

import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

/**
 * 基于 Swing 文本区的 {@link GameIO} 实现，用于图形界面版本的游戏。
 * <p>
 * 游戏逻辑在后台线程运行，输出到文本区；用户输入通过 {@link #submit(String)} 放入队列，
 * 再由 {@link #readLine()} 阻塞读取，从而实现与命令行相同的交互流程。
 * 每次输出后还可以通知界面刷新状态面板。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.3
 */
public class SwingIO implements GameIO
{
    /** 显示游戏输出的文本区 */
    private final JTextArea output;

    /** 存放用户提交命令的阻塞队列 */
    private final BlockingQueue<String> inputQueue = new LinkedBlockingQueue<>();

    /** 输出变化后需要执行的界面刷新回调 */
    private Runnable updateListener;

    /**
     * 构造图形界面 IO 对象。
     *
     * @param output 用于显示游戏输出的文本区，不能为 null
     */
    public SwingIO(JTextArea output)
    {
        if (output == null) {
            throw new IllegalArgumentException("output must not be null");
        }
        this.output = output;
    }

    /**
     * 设置输出变化后的界面刷新回调。
     *
     * @param listener 刷新回调，null 表示不通知
     */
    public void setUpdateListener(Runnable listener)
    {
        this.updateListener = listener;
    }

    /**
     * 把文本追加到界面输出区，并通知状态面板刷新。
     *
     * @param text 要追加的文本
     */
    @Override
    public void print(String text)
    {
        // Swing 组件必须在事件派发线程中更新
        SwingUtilities.invokeLater(() -> {
            output.append(text);
            output.setCaretPosition(output.getDocument().getLength());
            if (updateListener != null) {
                updateListener.run();
            }
        });
    }

    /**
     * 把文本及换行符追加到界面输出区。
     *
     * @param text 要追加的文本
     */
    @Override
    public void println(String text)
    {
        print(text + "\n");
    }

    /**
     * 从队列读取用户提交的命令；没有命令时阻塞等待。
     *
     * @return 用户提交的一行命令
     */
    @Override
    public String readLine()
    {
        try {
            return inputQueue.take();
        }
        catch (InterruptedException e) {
            // 线程被中断时模拟用户输入 quit，使游戏循环可以结束
            Thread.currentThread().interrupt();
            return "quit";
        }
    }

    /**
     * 提交用户在图形界面中输入的命令。
     *
     * @param line 用户输入的一行文本
     */
    public void submit(String line)
    {
        if (line != null) {
            inputQueue.offer(line);
        }
    }
}
