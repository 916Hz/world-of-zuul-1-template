package cn.edu.whut.sept.zuul;

/**
 * 应用程序的启动类。
 * <p>
 * 该类只包含一个 {@code main} 方法，用于创建 {@link Game} 实例并调用其
 * {@link Game#play()} 方法，从而启动命令行文本冒险游戏。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
public class Main {

    /**
     * 构造启动类实例。
     * <p>
     * {@code Main} 类仅作为程序入口，该构造器不执行任何逻辑。
     * </p>
     */
    public Main() {
    }

    /**
     * 程序入口方法。
     * <p>
     * 创建一个 {@link Game} 对象并调用 {@link Game#play()} 进入游戏主循环。
     * </p>
     *
     * @param args 命令行参数；本样例程序不使用该参数
     */
    public static void main(String[] args) {
        // 创建游戏实例；构造过程中会初始化房间和解析器
        Game game = new Game();
        // 启动游戏主循环，直到用户输入 quit 命令为止
        game.play();
    }
}
