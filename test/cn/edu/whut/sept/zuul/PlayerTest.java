package cn.edu.whut.sept.zuul;

/**
 * {@link Player} 类的单元测试。
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.3
 */
public class PlayerTest
{
    /**
     * 构造测试对象。
     */
    public PlayerTest()
    {
    }

    /**
     * 测试入口。
     *
     * @param args 命令行参数，未使用
     */
    public static void main(String[] args)
    {
        Room room = new Room("start");
        Player player = new Player("Tester", room, 10);

        check("Tester".equals(player.getName()), "玩家姓名应正确");
        check(player.getCurrentRoom() == room, "玩家初始房间应正确");
        check(player.getCarryingCapacity() == 10, "初始负重上限应为 10");

        check(player.addItem(new Item("a", "item a", 4)), "重量 4 应能放入上限 10 的背包");
        check(!player.addItem(new Item("b", "item b", 7)), "超过负重上限应添加失败");
        check(player.getTotalWeight() == 4, "添加失败后总重量不应变化");

        player.increaseCarryingCapacity(5);
        check(player.getCarryingCapacity() == 15, "提升后上限应为 15");
        check(player.addItem(new Item("b", "item b", 7)), "提升上限后应能添加 b");

        check(player.getItem("B") != null, "查找物品应忽略大小写");
        check(player.removeItem("b") != null, "应能按名称移除物品");
        check(player.removeAllItems().size() == 1, "removeAllItems 应返回剩余物品");
        check(player.getItems().isEmpty(), "清空后背包应为空");

        Room next = new Room("next");
        player.setCurrentRoom(next);
        check(player.getCurrentRoom() == next, "应能更新玩家当前房间");

        System.out.println("PlayerTest passed.");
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
