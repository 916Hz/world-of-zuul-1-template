/**
 * World of Zuul 样例工程的核心包。
 * <p>
 * 该包包含命令行与图形界面两种启动类、游戏主控类、命令解析相关类、房间与物品类、玩家类，
 * 以及命令模式相关类。游戏由 {@link cn.edu.whut.sept.zuul.Main}（命令行）或
 * {@link cn.edu.whut.sept.zuul.GuiMain}（图形界面）启动，交给 {@link cn.edu.whut.sept.zuul.Game} 控制流程；
 * {@link cn.edu.whut.sept.zuul.Parser} 通过 {@link cn.edu.whut.sept.zuul.GameIO} 读取输入并转换为
 * {@link cn.edu.whut.sept.zuul.Command}，再由 {@link cn.edu.whut.sept.zuul.CommandDispatcher}
 * 分派给实现 {@link cn.edu.whut.sept.zuul.GameCommand} 接口的具体处理器，最终控制
 * {@link cn.edu.whut.sept.zuul.Room} 之间的移动以及 {@link cn.edu.whut.sept.zuul.Player}
 * 对 {@link cn.edu.whut.sept.zuul.Item} 的拾取和丢弃。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.2
 */
package cn.edu.whut.sept.zuul;
