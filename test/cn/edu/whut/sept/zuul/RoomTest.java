package cn.edu.whut.sept.zuul;

/**
 * {@link Room} 类的单元测试。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.3
 */
public class RoomTest
{
    /**
     * 构造测试对象。
     */
    public RoomTest()
    {
    }

    /**
     * 测试入口。
     *
     * @param args 命令行参数，未使用
     */
    public static void main(String[] args)
    {
        Room outside = new Room("outside");
        Room lab = new Room("lab");
        outside.setExit("south", lab);

        check(outside.getExit("south") == lab, "应能查询到 south 出口");
        check(outside.getExit("north") == null, "不存在的出口应返回 null");
        check(outside.getLongDescription().contains("Exits:"), "描述应包含出口列表");
        check(outside.getLongDescription().contains("south"), "描述应包含 south 出口");

        outside.addItem(new Item("map", "a campus map", 2));
        outside.addItem(new Item("book", "a book", 3));
        check(outside.getTotalWeight() == 5, "房间总重量应为 5");
        check(outside.getItem("MAP") != null, "物件查找应忽略大小写");
        check(outside.getLookDescription().contains("Items here:"), "look 描述应包含物品区");
        check(outside.getLookDescription().contains("Total weight: 5"), "look 描述应包含总重量");

        Item removed = outside.removeItem("map");
        check(removed != null, "应能按名称移除物品");
        check(outside.getTotalWeight() == 3, "移除后总重量应为 3");

        System.out.println("RoomTest passed.");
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
