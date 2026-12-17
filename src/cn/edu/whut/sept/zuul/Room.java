package cn.edu.whut.sept.zuul;

import java.util.Set;
import java.util.HashMap;

/**
 * 表示游戏世界中的一个房间。
 * <p>
 * 每个房间拥有一个描述文本以及若干出口。出口使用「方向字符串 -> 相邻房间」的映射保存，
 * 因此房间之间可以形成任意连通图。当前样例中 {@code outside} 连接到 {@code theater}、
 * {@code pub} 和 {@code lab}，而 {@code lab} 又连接到 {@code office}。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Room
{
    /** 房间的文字描述，例如 "in a lecture theater" */
    private String description;

    /** 方向到相邻房间的映射，例如 east -> theater */
    private HashMap<String, Room> exits;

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
