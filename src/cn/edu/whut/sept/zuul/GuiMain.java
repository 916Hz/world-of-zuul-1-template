package cn.edu.whut.sept.zuul;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Font;

/**
 * 图形界面版本游戏的启动类。
 * <p>
 * 窗口上方是只读文本区，用于显示游戏输出；下方是输入框和发送按钮。
 * 游戏逻辑运行在后台线程中，通过 {@link SwingIO} 与界面交互。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class GuiMain
{
    /**
     * 构造启动类实例。
     */
    public GuiMain()
    {
    }

    /**
     * 程序入口，在 Swing 事件派发线程中创建并显示窗口。
     *
     * @param args 命令行参数，未使用
     */
    public static void main(String[] args)
    {
        SwingUtilities.invokeLater(GuiMain::createAndShowGui);
    }

    /**
     * 创建窗口、组件，并启动游戏线程。
     */
    private static void createAndShowGui()
    {
        JFrame frame = new JFrame("World of Zuul - GUI");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(760, 520);

        JTextArea output = new JTextArea();
        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        output.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JTextField input = new JTextField();
        JButton sendButton = new JButton("Send");

        JPanel inputPanel = new JPanel(new BorderLayout());
        inputPanel.add(input, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        frame.add(new JScrollPane(output), BorderLayout.CENTER);
        frame.add(inputPanel, BorderLayout.SOUTH);

        SwingIO io = new SwingIO(output);
        Game game = new Game(io);

        // 输入框回车和点击按钮都提交同一条命令
        sendButton.addActionListener(e -> submit(input, io));
        input.addActionListener(e -> submit(input, io));

        frame.setVisible(true);
        input.requestFocusInWindow();

        // 游戏主循环不能运行在事件派发线程中，否则界面会卡死
        Thread gameThread = new Thread(game::play);
        gameThread.setDaemon(true);
        gameThread.start();
    }

    /**
     * 读取输入框文本、清空输入框并把命令提交给 SwingIO。
     *
     * @param input 命令输入框
     * @param io 图形界面 IO
     */
    private static void submit(JTextField input, SwingIO io)
    {
        String line = input.getText();
        input.setText("");
        io.submit(line);
    }
}
