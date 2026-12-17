package cn.edu.whut.sept.zuul;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * 表示游戏世界中的一个房间。
 * <p>
 * 每个房间拥有一个描述文本、若干出口以及任意数量的物品。
 * 出口使用「方向字符串 -> 相邻房间」的映射保存；物品使用列表保存，支持按名称查找和移除。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class Room
{
    /** 房间的文字描述，例如 "in a lecture theater" */
    private String description;

    /** 方向到相邻房间的映射，例如 east -> theater */
    private HashMap<String, Room> exits;

    /** 房间内存放的物品 */
    private final List<Item> items;

    /**
     * 构造房间对象。
     *
     * @param description 房间的文字描述
     */
    public Room(String description)
    {
        // 保存房间描述，供 getShortDescription()/getLongDescription() 使用
        this.description = description;
        // 初始化空的出口映射，后续通过 setExit() 添加出口
        exits = new HashMap<>();
        // 初始化空的物品列表
        items = new ArrayList<>();
    }

    /**
     * 设置某一方向的出口。
     *
     * @param direction 出口方向，如 east、west、north、south
     * @param neighbor 该方向连接到的相邻房间
     */
    public void setExit(String direction, Room neighbor)
    {
        // 将方向与相邻房间存入映射，形成房间之间的关联
        exits.put(direction, neighbor);
    }

    /**
     * 返回房间的简短描述。
     *
     * @return 房间描述文本
     */
    public String getShortDescription()
    {
        return description;
    }

    /**
     * 返回房间的完整描述，包括房间说明和所有出口。
     *
     * @return 形如 "You are ... .\nExits: ..." 的字符串
     */
    public String getLongDescription()
    {
        // 拼接房间描述和出口列表，作为进入房间后的输出
        return "You are " + description + ".\n" + getExitString();
    }

    /**
     * 返回用于 look 命令的完整描述，包括房间信息、物品和总重量。
     *
     * @return 房间描述、物品列表和总重量组成的字符串
     */
    public String getLookDescription()
    {
        StringBuilder result = new StringBuilder(getLongDescription());
        result.append("\nItems here:");
        if (items.isEmpty()) {
            result.append(" none");
        }
        else {
            for (Item item : items) {
                result.append("\n  ").append(item);
            }
        }
        result.append("\nTotal weight: ").append(getTotalWeight());
        return result.toString();
    }

    /**
     * 向房间添加一个物品。
     *
     * @param item 要添加的物品
     */
    public void addItem(Item item)
    {
        if (item != null) {
            items.add(item);
        }
    }

    /**
     * 按名称移除房间中的一个物品。
     *
     * @param name 物品名称，忽略大小写
     * @return 被移除的物品；不存在时返回 null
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
     * 按名称查找房间中的物品。
     *
     * @param name 物品名称，忽略大小写
     * @return 找到的物品；不存在时返回 null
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
     * 返回房间内物品的只读视图。
     *
     * @return 物品列表
     */
    public List<Item> getItems()
    {
        return java.util.Collections.unmodifiableList(items);
    }

    /**
     * 返回房间内所有物品的总重量。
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
     * 生成出口列表字符串。
     *
     * @return 以 "Exits:" 开头、后接所有方向名称的字符串
     */
    private String getExitString()
    {
        String returnString = "Exits:";
        // 取出所有出口方向；HashMap 不保证遍历顺序
        Set<String> keys = exits.keySet();
        for(String exit : keys) {
            // 逐个把方向名称追加到结果字符串中
            returnString += " " + exit;
        }
        return returnString;
    }

    /**
     * 查询指定方向的相邻房间。
     *
     * @param direction 出口方向
     * @return 如果存在该方向的出口则返回相邻房间，否则返回 null
     */
    public Room getExit(String direction)
    {
        // 从映射中查找相邻房间；找不到时返回 null
        return exits.get(direction);
    }
}
