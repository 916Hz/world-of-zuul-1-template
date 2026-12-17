package cn.edu.whut.sept.zuul;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.Queue;

/**
 * 功能扩充 i、ii、v 的轻量级验证类。
 * <p>
 * 不依赖 JUnit，使用模拟 {@link GameIO} 驱动完整游戏流程，并检查关键输出与玩家负重逻辑。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class ExpansionTest
{
    /**
     * 测试入口。
     *
     * @param args 命令行参数，未使用
     */
    public static void main(String[] args)
    {
        testRoomItems();
        testPlayerCapacity();
        testGameCommands();
        System.out.println("All expansion tests passed.");
    }

    /**
     * 验证房间可以存放物品并统计总重量。
     */
    private static void testRoomItems()
    {
        Room room = new Room("test room");
        room.addItem(new Item("x", "test item", 2));

        check(room.getTotalWeight() == 2, "房间总重量应为 2");
        check(room.getItem("X") != null, "物件名称应忽略大小写");
        check(room.removeItem("x") != null, "应能按名称移除物件");
        check(room.getTotalWeight() == 0, "移除后房间总重量应为 0");
    }

    /**
     * 验证玩家负重上限和魔法饼干提升效果。
     */
    private static void testPlayerCapacity()
    {
        Player player = new Player("Tester", null, 5);
        check(player.addItem(new Item("a", "item a", 3)), "3 重量应能放入上限 5 的背包");
        check(!player.addItem(new Item("b", "item b", 3)), "超过负重上限应添加失败");

        player.increaseCarryingCapacity(5);
        check(player.getCarryingCapacity() == 10, "增加 5 后上限应为 10");
        check(player.addItem(new Item("b", "item b", 3)), "提升上限后应能继续添加");

        player.removeAllItems();
        check(player.getItems().isEmpty(), "drop all 后背包应为空");
    }

    /**
     * 用模拟 IO 驱动游戏，验证 look/back/take/drop/items/eat 命令输出。
     */
    private static void testGameCommands()
    {
        FakeIO io = new FakeIO(
                "look",
                "go east",
                "take book",
                "items",
                "drop book",
                "back",
                "eat cookie",
                "quit"
        );

        Game game = new Game(io);
        game.play();

        String output = io.getOutput();
        check(output.contains("Items here:"), "look 应输出房间物品列表");
        check(output.contains("in a lecture theater"), "go east 应进入教室");
        check(output.contains("You took the book."), "take book 应成功拾取书本");
        check(output.contains("Total weight carried:"), "items 应输出玩家总负重");
        check(output.contains("You dropped the book."), "drop book 应成功丢弃书本");
        check(output.contains("outside the main entrance"), "back 应回到上一个房间");
        check(output.contains("magic cookie"), "eat cookie 应给出魔法饼干相关提示");
        check(output.contains("Thank you for playing."), "quit 应正常结束游戏");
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

    /**
     * 用于测试的 GameIO 实现：按预设列表返回输入并记录输出。
     */
    private static class FakeIO implements GameIO
    {
        /** 待输入的命令队列 */
        private final Queue<String> inputs;

        /** 记录游戏输出 */
        private final StringBuilder output = new StringBuilder();

        /**
         * 构造模拟 IO。
         *
         * @param commands 预先设定的输入命令
         */
        FakeIO(String... commands)
        {
            inputs = new LinkedList<>(Arrays.asList(commands));
        }

        @Override
        public void print(String text)
        {
            output.append(text);
        }

        @Override
        public void println(String text)
        {
            output.append(text).append('\n');
        }

        @Override
        public String readLine()
        {
            String line = inputs.poll();
            return line == null ? "quit" : line;
        }

        /**
         * 返回已记录的输出。
         *
         * @return 输出文本
         */
        String getOutput()
        {
            return output.toString();
        }
    }
}
