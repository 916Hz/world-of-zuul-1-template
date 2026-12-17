package cn.edu.whut.sept.zuul;

import java.util.Scanner;

/**
 * 命令解析器。
 * <p>
 * 从 {@link GameIO} 读取一行文本，按空白字符拆分为命令词和可选的第二个词，
 * 并通过 {@link CommandWords} 校验命令词后构造 {@link Command} 对象。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class Parser
{
    /** 合法命令集合，用于校验输入中的第一个单词 */
    private CommandWords commands;

    /** 游戏 IO，负责输出提示符和读取输入 */
    private GameIO io;

    /**
     * 构造解析器，使用命令行 IO。
     *
     * @param commands 合法命令集合，不能为 null
     */
    public Parser(CommandWords commands)
    {
        this(commands, new ConsoleIO());
    }

    /**
     * 构造解析器，并注入命令集合与游戏 IO。
     *
     * @param commands 合法命令集合，不能为 null
     * @param io 游戏 IO，不能为 null
     * @throws IllegalArgumentException 如果 {@code commands} 或 {@code io} 为 null
     */
    public Parser(CommandWords commands, GameIO io)
    {
        if (commands == null) {
            throw new IllegalArgumentException("commands must not be null");
        }
        if (io == null) {
            throw new IllegalArgumentException("io must not be null");
        }
        this.commands = commands;
        this.io = io;
    }

    /**
     * 读取并解析用户输入的一行命令。
     * <p>
     * 输入行被拆分为最多两个单词：第一个作为命令词，第二个作为命令参数。
     * 如果第一个单词不是合法命令，则返回命令词为 {@code null} 的未知命令对象。
     * </p>
     *
     * @return 与用户输入对应的 {@link Command} 对象
     */
    public Command getCommand()
    {
        String inputLine;
        String word1 = null;
        String word2 = null;

        // 打印提示符，提示用户可以输入命令
        io.print("> ");

        // 读取用户输入的一整行文本
        inputLine = io.readLine();

        // 用空白字符把输入行拆分成单词
        Scanner tokenizer = new Scanner(inputLine);
        if(tokenizer.hasNext()) {
            // 第一个单词作为命令词
            word1 = tokenizer.next();
            if(tokenizer.hasNext()) {
                // 第二个单词作为命令参数（如移动方向或物品名称）
                word2 = tokenizer.next();
            }
        }

        if(commands.isCommand(word1)) {
            // 合法命令：用命令词和参数构造 Command 对象
            return new Command(word1, word2);
        }
        else {
            // 非法命令：命令词传 null，分派器会据此识别为未知命令
            return new Command(null, word2);
        }
    }

    /**
     * 输出可用命令列表。
     */
    public void showCommands()
    {
        // 通过 GameIO 打印，命令行和图形界面均可正确显示
        commands.showAll(io);
    }
}
