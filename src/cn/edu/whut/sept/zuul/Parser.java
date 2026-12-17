package cn.edu.whut.sept.zuul;

import java.util.Scanner;

/**
 * 命令解析器。
 * <p>
 * 从标准输入读取一行文本，按空白字符拆分为命令词和可选的第二个词，
 * 并通过 {@link CommandWords} 校验命令词后构造 {@link Command} 对象。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.1
 */
public class Parser
{
    /** 合法命令集合，用于校验输入中的第一个单词 */
    private CommandWords commands;

    /** 从标准输入读取文本的扫描器 */
    private Scanner reader;

    /**
     * 构造解析器，并注入由命令分派器生成的合法命令集合。
     *
     * @param commands 合法命令集合，不能为 null
     * @throws IllegalArgumentException 如果 {@code commands} 为 null
     */
    public Parser(CommandWords commands)
    {
        if (commands == null) {
            throw new IllegalArgumentException("commands must not be null");
        }
        this.commands = commands;
        reader = new Scanner(System.in);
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
        System.out.print("> ");

        // 读取用户输入的一整行文本
        inputLine = reader.nextLine();

        // 用空白字符把输入行拆分成单词
        Scanner tokenizer = new Scanner(inputLine);
        if(tokenizer.hasNext()) {
            // 第一个单词作为命令词
            word1 = tokenizer.next();
            if(tokenizer.hasNext()) {
                // 第二个单词作为命令参数（如移动方向）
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
        // 委托 CommandWords 打印所有合法命令
        commands.showAll();
    }
}
