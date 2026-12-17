package cn.edu.whut.sept.zuul;

/**
 * 表示房间或玩家携带的一个物件。
 * <p>
 * 每个物件包含名称、描述和重量。名称用于 {@code take}/{@code drop} 等命令的定位，
 * 描述和重量用于 {@code items}、{@code look} 等命令的展示。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
public class Item
{
    /** 物件名称，例如 map、cookie */
    private final String name;

    /** 物件描述 */
    private final String description;

    /** 物件重量，用于计算房间和玩家的总负重 */
    private final int weight;

    /**
     * 构造一个物件。
     *
     * @param name 物件名称，不能为 null
     * @param description 物件描述
     * @param weight 物件重量，应为非负数
     */
    public Item(String name, String description, int weight)
    {
        if (name == null) {
            throw new IllegalArgumentException("name must not be null");
        }
        this.name = name;
        this.description = description;
        this.weight = Math.max(0, weight);
    }

    /**
     * 返回物件名称。
     *
     * @return 物件名称
     */
    public String getName()
    {
        return name;
    }

    /**
     * 返回物件描述。
     *
     * @return 物件描述
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * 返回物件重量。
     *
     * @return 物件重量
     */
    public int getWeight()
    {
        return weight;
    }

    /**
     * 返回物件的文本表示。
     *
     * @return 形如 "map (a campus map, weight 1)" 的字符串
     */
    @Override
    public String toString()
    {
        return name + " (" + description + ", weight " + weight + ")";
    }
}
