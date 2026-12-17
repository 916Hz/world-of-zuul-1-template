package cn.edu.whut.sept.zuul;

/**
 * {@link Item} 类的单元测试。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.3
 */
public class ItemTest
{
    /**
     * 构造测试对象。
     */
    public ItemTest()
    {
    }

    /**
     * 测试入口。
     *
     * @param args 命令行参数，未使用
     */
    public static void main(String[] args)
    {
        Item item = new Item("map", "a campus map", 3);

        check("map".equals(item.getName()), "物件名称应为 map");
        check("a campus map".equals(item.getDescription()), "物件描述应正确");
        check(item.getWeight() == 3, "物件重量应为 3");
        check(item.toString().contains("map"), "toString 应包含名称");
        check(item.toString().contains("weight 3"), "toString 应包含重量");

        Item negative = new Item("bad", "negative weight", -5);
        check(negative.getWeight() == 0, "负重量应被修正为 0");

        System.out.println("ItemTest passed.");
    }

    /**
     * 简单断言辅助方法。
     *
     * @param condition 期望为 true 的条件
     * @param message 条件不成立时的提示信息
     */
    private static void check(boolean condition, String message)
    {
        if (!condition) {
            throw new AssertionError(message);
        }
    }
}
