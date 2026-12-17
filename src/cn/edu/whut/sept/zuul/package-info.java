/**
 * World of Zuul 样例工程的核心包。
 * <p>
 * 该包包含命令行文本冒险游戏的启动类、游戏主控类、命令解析相关类、房间类以及命令模式相关类。
 * 游戏由 {@link cn.edu.whut.sept.zuul.Main} 启动，交给 {@link cn.edu.whut.sept.zuul.Game} 控制流程；
 * {@link cn.edu.whut.sept.zuul.Parser} 把用户输入转换为 {@link cn.edu.whut.sept.zuul.Command}，
 * 再由 {@link cn.edu.whut.sept.zuul.CommandDispatcher} 分派给实现
 * {@link cn.edu.whut.sept.zuul.GameCommand} 接口的具体处理器，最终控制
 * {@link cn.edu.whut.sept.zuul.Room} 之间的移动。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.1
 */
package cn.edu.whut.sept.zuul;
