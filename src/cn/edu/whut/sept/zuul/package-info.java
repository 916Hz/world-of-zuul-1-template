/**
 * World of Zuul 样例工程的核心包。
 * <p>
 * 该包包含命令行文本冒险游戏的启动类、游戏主控类、命令解析相关类以及房间类。
 * 游戏由 {@link cn.edu.whut.sept.zuul.Main} 启动，交给 {@link cn.edu.whut.sept.zuul.Game} 控制流程；
 * {@link cn.edu.whut.sept.zuul.Parser} 把用户输入转换为 {@link cn.edu.whut.sept.zuul.Command}，
 * 再由 {@code Game} 根据命令控制 {@link cn.edu.whut.sept.zuul.Room} 之间的移动。
 * </p>
 *
 * @author Michael Kölling and David J. Barnes
 * @version 1.0
 */
package cn.edu.whut.sept.zuul;
