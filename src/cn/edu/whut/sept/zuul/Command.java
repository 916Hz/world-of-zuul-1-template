package cn.edu.whut.sept.zuul;

/**
 * 命令值对象。
 * <p>
 * 一个 {@code Command} 由命令词和可选的第二个词组成。
 * 例如输入 {@code go east} 时，命令词为 {@code go}，第二个词为 {@code east}；
 * 输入 {@code help} 时只有命令词，没有第二个词。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Command
{
    /** 命令词，例如 go、quit、help；未知命令时为 null */
    private String commandWord;

    /** 命令的第二个词，例如移动方向 east；没有第二个词时为 null */
    private String secondWord;

    /**
     * 构造一个命令对象。
     *
     * @param firstWord 命令词；解析失败时传入 null
     * @param secondWord 命令的第二个词；如果输入中没有第二个词则为 null
     */
    public Command(String firstWord, String secondWord)
    {
        // 保存命令词，后续通过 getCommandWord() 读取
        commandWord = firstWord;
        // 保存第二个词，用于判断是否存在参数（如移动方向）
        this.secondWord = secondWord;
    }

    /**
     * 返回命令词。
     *
     * @return 命令词；未知命令时返回 null
     */
    public String getCommandWord()
    {
        return commandWord;
    }

    /**
     * 返回命令的第二个词。
     *
     * @return 第二个词；不存在时返回 null
     */
    public String getSecondWord()
    {
        return secondWord;
    }

    /**
     * 判断该命令是否为未知命令。
     *
     * @return 如果命令词为 null 则返回 true，否则返回 false
     */
    public boolean isUnknown()
    {
        // 命令词为 null 表示解析器没有识别出合法命令
        return (commandWord == null);
    }

    /**
     * 判断该命令是否带有第二个词。
     *
     * @return 如果第二个词不为 null 则返回 true，否则返回 false
     */
    public boolean hasSecondWord()
    {
        // 第二个词不为 null 说明用户输入中带有参数
        return (secondWord != null);
    }
}
