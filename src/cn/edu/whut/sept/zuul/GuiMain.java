package cn.edu.whut.sept.zuul;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

/**
 * 图形界面版本游戏的启动类。
 * <p>
 * 界面包含：顶部状态栏、左侧游戏输出区、右侧房间/背包物品列表、
 * 底部移动按钮、操作按钮和命令输入框。游戏逻辑运行在后台线程中，
 * 通过 {@link SwingIO} 与界面交互。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.3
 */
public class GuiMain
{
    /** 当前游戏实例，供状态面板读取玩家和房间信息 */
    private static Game game;

    /** 图形界面 IO，负责输出和提交命令 */
    private static SwingIO io;

    /** 命令输入框 */
    private static JTextField input;

    /** 顶部状态栏 */
    private static JLabel statusLabel;

    /** 房间物品列表模型 */
    private static DefaultListModel<Item> roomItemsModel;

    /** 背包物品列表模型 */
    private static DefaultListModel<Item> bagItemsModel;

    /** 房间物品列表 */
    private static JList<Item> roomItemList;

    /** 背包物品列表 */
    private static JList<Item> bagItemList;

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
        frame.setSize(1100, 640);
        frame.setLocationRelativeTo(null);

        // 创建游戏 IO 与游戏实例，按钮监听器需要访问它们
        JTextArea output = createOutputArea();
        io = new SwingIO(output);
        game = new Game(io);
        io.setUpdateListener(GuiMain::refreshStatus);

        // 顶部状态栏
        statusLabel = new JLabel(" ");
        statusLabel.setFont(new Font("SansSerif", Font.BOLD, 15));
        statusLabel.setBorder(BorderFactory.createEmptyBorder(10, 12, 10, 12));
        statusLabel.setBackground(new Color(232, 240, 254));
        statusLabel.setOpaque(true);

        // 中部：左侧输出，右侧两个物品列表
        roomItemsModel = new DefaultListModel<>();
        bagItemsModel = new DefaultListModel<>();
        roomItemList = new JList<>(roomItemsModel);
        bagItemList = new JList<>(bagItemsModel);

        JPanel infoPanel = new JPanel(new GridLayout(2, 1, 8, 8));
        infoPanel.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        infoPanel.add(createListPanel("房间物品", roomItemList));
        infoPanel.add(createListPanel("我的背包", bagItemList));

        JSplitPane splitPane = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(output), infoPanel);
        // 左侧输出区约占三分之一，窗口缩放时保持该比例
        splitPane.setResizeWeight(0.32);

        // 底部：移动按钮、操作按钮、命令输入框
        JPanel directionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        directionPanel.setBorder(BorderFactory.createTitledBorder("移动"));
        addCommandButton(directionPanel, "向东", "go east");
        addCommandButton(directionPanel, "向南", "go south");
        addCommandButton(directionPanel, "向西", "go west");
        addCommandButton(directionPanel, "向北", "go north");

        JPanel actionPanel = new JPanel(new GridLayout(2, 5, 5, 5));
        actionPanel.setBorder(BorderFactory.createTitledBorder("操作"));
        addCommandButton(actionPanel, "查看 look", "look");
        addCommandButton(actionPanel, "返回 back", "back");
        addCommandButton(actionPanel, "物品 items", "items");
        addCommandButton(actionPanel, "帮助 help", "help");
        addCommandButton(actionPanel, "吃饼干", "eat cookie");
        addPickupButton(actionPanel);
        addDropButton(actionPanel);
        addCommandButton(actionPanel, "全部丢弃", "drop all");
        addCommandButton(actionPanel, "退出 quit", "quit");

        input = new JTextField();
        input.setFont(new Font("SansSerif", Font.PLAIN, 14));
        JButton sendButton = new JButton("Send");
        JPanel inputPanel = new JPanel(new BorderLayout(5, 5));
        inputPanel.add(input, BorderLayout.CENTER);
        inputPanel.add(sendButton, BorderLayout.EAST);

        JPanel controlPanel = new JPanel();
        controlPanel.setLayout(new BoxLayout(controlPanel, BoxLayout.Y_AXIS));
        controlPanel.add(directionPanel);
        controlPanel.add(actionPanel);
        controlPanel.add(inputPanel);

        sendButton.addActionListener(e -> submit(input, io));
        input.addActionListener(e -> submit(input, io));

        frame.add(statusLabel, BorderLayout.NORTH);
        frame.add(splitPane, BorderLayout.CENTER);
        frame.add(controlPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
        // 窗口显示后再按比例设置分隔条位置，确保左侧输出区默认足够宽
        splitPane.setDividerLocation(0.32);
        refreshStatus();
        input.requestFocusInWindow();

        // 游戏主循环不能运行在事件派发线程中，否则界面会卡死
        Thread gameThread = new Thread(game::play);
        gameThread.setDaemon(true);
        gameThread.start();
    }

    /**
     * 创建游戏输出文本区。
     *
     * @return 配置好的只读文本区
     */
    private static JTextArea createOutputArea()
    {
        JTextArea output = new JTextArea(14, 45);
        output.setEditable(false);
        output.setLineWrap(true);
        output.setWrapStyleWord(true);
        output.setFont(new Font("Consolas", Font.PLAIN, 14));
        output.setBackground(Color.WHITE);
        return output;
    }

    /**
     * 创建一个带标题的列表面板。
     *
     * @param title 面板标题
     * @param list 要放入面板的列表
     * @return 配置好的面板
     */
    private static JPanel createListPanel(String title, JList<Item> list)
    {
        list.setFont(new Font("SansSerif", Font.PLAIN, 13));
        list.setVisibleRowCount(6);
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));
        panel.add(new JScrollPane(list), BorderLayout.CENTER);
        return panel;
    }

    /**
     * 添加一个点击后直接提交固定命令的按钮。
     *
     * @param panel 要添加按钮的面板
     * @param text 按钮文字
     * @param command 点击后提交的命令
     */
    private static void addCommandButton(JPanel panel, String text, String command)
    {
        JButton button = new JButton(text);
        button.addActionListener(e -> io.submit(command));
        panel.add(button);
    }

    /**
     * 添加拾取按钮，根据房间列表的选中项生成 take 命令。
     *
     * @param panel 要添加按钮的面板
     */
    private static void addPickupButton(JPanel panel)
    {
        JButton button = new JButton("拾取 take");
        button.addActionListener(e -> {
            Item selected = roomItemList.getSelectedValue();
            if (selected == null) {
                io.println("Select an item in the room first.");
            }
            else {
                io.submit("take " + selected.getName());
            }
        });
        panel.add(button);
    }

    /**
     * 添加丢弃按钮，根据背包列表的选中项生成 drop 命令。
     *
     * @param panel 要添加按钮的面板
     */
    private static void addDropButton(JPanel panel)
    {
        JButton button = new JButton("丢弃 drop");
        button.addActionListener(e -> {
            Item selected = bagItemList.getSelectedValue();
            if (selected == null) {
                io.println("Select an item in your bag first.");
            }
            else {
                io.submit("drop " + selected.getName());
            }
        });
        panel.add(button);
    }

    /**
     * 读取输入框文本、清空输入框并把命令提交给 SwingIO。
     *
     * @param field 命令输入框
     * @param swingIO 图形界面 IO
     */
    private static void submit(JTextField field, SwingIO swingIO)
    {
        String line = field.getText();
        field.setText("");
        swingIO.submit(line);
    }

    /**
     * 根据当前游戏状态刷新状态栏和两个物品列表。
     */
    private static void refreshStatus()
    {
        if (game == null) {
            return;
        }

        Player player = game.getPlayer();
        Room room = player.getCurrentRoom();

        statusLabel.setText(String.format("玩家：%s    当前位置：%s    负重：%d / %d",
                player.getName(),
                room.getShortDescription(),
                player.getTotalWeight(),
                player.getCarryingCapacity()));

        roomItemsModel.clear();
        for (Item item : room.getItems()) {
            roomItemsModel.addElement(item);
        }

        bagItemsModel.clear();
        for (Item item : player.getItems()) {
            bagItemsModel.addElement(item);
        }
    }
}
