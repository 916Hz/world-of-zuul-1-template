package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/**
 * 表示游戏中的玩家。
 * <p>
 * 玩家保存姓名、当前所在房间和随身物品；携带物品的总重量不能超过负重上限。
 * 吃掉魔法饼干后负重上限会提高。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class Player
{
    /** 玩家姓名 */
    private final String name;

    /** 玩家当前所在房间 */
    private Room currentRoom;

    /** 玩家随身携带的物品 */
    private final List<Item> items;

    /** 玩家当前负重上限 */
    private int carryingCapacity;

    /**
     * 构造玩家对象。
     *
     * @param name 玩家姓名，不能为 null
     * @param currentRoom 玩家初始所在房间
     * @param carryingCapacity 初始负重上限，应为非负数
     */
    public Player(String name, Room currentRoom, int carryingCapacity)
    {
        if (name == null) {
            throw new IllegalArgumentException("name must not be null");
        }
        this.name = name;
        this.currentRoom = currentRoom;
        this.items = new ArrayList<>();
        this.carryingCapacity = Math.max(0, carryingCapacity);
    }

    /**
     * 返回玩家姓名。
     *
     * @return 玩家姓名
     */
    public String getName()
    {
        return name;
    }

    /**
     * 返回玩家当前所在房间。
     *
     * @return 当前房间
     */
    public Room getCurrentRoom()
    {
        return currentRoom;
    }

    /**
     * 设置玩家当前所在房间。
     *
     * @param currentRoom 新的当前房间
     */
    public void setCurrentRoom(Room currentRoom)
    {
        this.currentRoom = currentRoom;
    }

    /**
     * 尝试把物件加入背包。
     *
     * @param item 要加入的物件
     * @return 加入成功返回 true；物件为 null 或超过负重上限返回 false
     */
    public boolean addItem(Item item)
    {
        if (item == null) {
            return false;
        }
        if (getTotalWeight() + item.getWeight() > carryingCapacity) {
            // 超过负重上限，不修改背包
            return false;
        }
        items.add(item);
        return true;
    }

    /**
     * 按名称移除一个随身物品。
     *
     * @param name 物件名称，忽略大小写
     * @return 被移除的物件；不存在时返回 null
     */
    public Item removeItem(String name)
    {
        if (name == null) {
            return null;
        }
        Iterator<Item> iterator = items.iterator();
        while (iterator.hasNext()) {
            Item item = iterator.next();
            if (item.getName().equalsIgnoreCase(name)) {
                iterator.remove();
                return item;
            }
        }
        return null;
    }

    /**
     * 移除并返回全部随身物品。
     *
     * @return 被移除的物品列表
     */
    public List<Item> removeAllItems()
    {
        List<Item> removed = new ArrayList<>(items);
        items.clear();
        return removed;
    }

    /**
     * 按名称查找随身物品。
     *
     * @param name 物件名称，忽略大小写
     * @return 找到的物件；不存在时返回 null
     */
    public Item getItem(String name)
    {
        if (name == null) {
            return null;
        }
        for (Item item : items) {
            if (item.getName().equalsIgnoreCase(name)) {
                return item;
            }
        }
        return null;
    }

    /**
     * 返回随身物品的只读视图。
     *
     * @return 随身物品列表
     */
    public List<Item> getItems()
    {
        return Collections.unmodifiableList(items);
    }

    /**
     * 返回当前携带物品的总重量。
     *
     * @return 总重量
     */
    public int getTotalWeight()
    {
        int total = 0;
        for (Item item : items) {
            total += item.getWeight();
        }
        return total;
    }

    /**
     * 返回当前负重上限。
     *
     * @return 负重上限
     */
    public int getCarryingCapacity()
    {
        return carryingCapacity;
    }

    /**
     * 增加负重上限，用于魔法饼干效果。
     *
     * @param amount 增加量，非正数将被忽略
     */
    public void increaseCarryingCapacity(int amount)
    {
        if (amount > 0) {
            carryingCapacity += amount;
        }
    }
}
