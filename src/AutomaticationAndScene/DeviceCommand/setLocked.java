package AutomaticationAndScene.DeviceCommand;

import DeviceMange.Device;
import DeviceMange.SmartLock;
import PowerMange.RunningLog;

import java.util.Date;
import java.util.Scanner;

public class setLocked implements  Command{
    /**接收者*/
    Device receiver = null;
    /**参数*/
    boolean locked;
    /**描述*/
    private static final String Mdescription = "setLocked";

    /**
     * 构造方法
     */
    public setLocked(){}
    /**
     * 设置命令接收者并获取用户输入的锁状态参数
     *
     * @param receiver 要执行命令的设备对象，应为SmartLock类型
     *
     * 方法会通过控制台交互获取用户输入的锁状态(true/false)，
     * 并将接收者设备和参数值保存到成员变量中
     */
    @Override
    public void setReceiver(Device receiver){
        // 创建Scanner对象用于读取用户输入
        Scanner sc = new Scanner(System.in);

        // 提示用户输入锁状态
        System.out.print("输入锁状态（true/false）：");

        // 获取用户输入的字符串参数
        String parameters = sc.next();

        // 将字符串参数转换为boolean值
        boolean tempL = Boolean.parseBoolean(parameters);

        // 设置接收者设备和锁状态参数
        this.receiver = receiver;
        this.locked = tempL;
    }
    @Override
    public void setAttribute(Device receiver, String parameters) {
        this.receiver = receiver;
        this.locked = Boolean.parseBoolean(parameters);
    }
    /**
     * 执行锁定/解锁命令
     *
     * 方法会先检查接收者是否存在且类型正确，然后执行锁定/解锁操作，
     * 打印执行信息并生成运行日志
     *
     * @throws IllegalStateException 当接收者未设置时抛出
     * @throws IllegalArgumentException 当接收者不是SmartLock类型时抛出
     */
    @Override
    public void execute() {
        // 检查接收者是否存在
        if(receiver == null){
            throw new IllegalStateException("接受者不存在！");
        }
        // 检查接收者是否为SmartLock类型
        if(!(receiver instanceof SmartLock)){
            throw new IllegalArgumentException("接受器类型错误，应为SmartLock！");
        }

        // 执行锁定/解锁操作
        ((SmartLock)receiver).setLocked(locked);
        //更新状态
        receiver.notifyDeviceStateChanged();
        // 打印执行信息
        System.out.println("Excuting command: setLocked with parameters: "+locked);
        System.out.println(receiver.getName()+" locked set to "+locked);

        // 生成并添加运行日志
        Date now = new Date();
        RunningLog log = new RunningLog(now, Mdescription+": "+locked, RunningLog.Type.INFO, "");
        receiver.addRunningLog(log);
    }
    /**
     * 获取命令的描述信息
     *
     * @return 返回命令的静态描述字符串"setLocked"
     *
     * 该方法实现了Command接口的getDescription方法，
     * 返回类中定义的静态描述字符串，用于标识当前命令类型
     */
    @Override
    public String getDescription() {
        return Mdescription;
    }
    /**
     * 获取命令的接收者设备对象
     *
     * @return 返回当前命令关联的设备接收者对象，可能为null
     *
     * 该方法实现了Command接口的getReceiver方法，
     * 用于获取当前命令所关联的设备对象
     */
    @Override
    public Device getReceiver() {
        return receiver;
    }
    @Override
    public Command copy() {
        setLocked command = new setLocked();
        return command;
    }
}
