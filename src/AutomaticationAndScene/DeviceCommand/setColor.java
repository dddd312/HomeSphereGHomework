package AutomaticationAndScene.DeviceCommand;

import DeviceMange.Device;
import DeviceMange.LightBulb;
import PowerMange.RunningLog;

import java.util.Date;
import java.util.Scanner;

public class setColor implements Command{
    /**接收者*/
    Device receiver=null;
    /**参数*/
    int color;
    /**描述*/
    private static final String Mdescription = "setColor";

    /**
     * 构造方法
     */
    public setColor(){}
    /**
     * 设置命令接收者并获取用户输入的色温参数
     * @param receiver 命令接收者设备对象
     * @throws IllegalArgumentException 当输入的色温值不在有效范围内时抛出
     */
    @Override
    public void setReceiver(Device receiver){
        // 创建Scanner对象用于从控制台读取用户输入
        Scanner sc = new Scanner(System.in);

        // 获取参数：提示用户输入色温值
        System.out.print("输入色温值（整形2300-7000）：");
        String parameters = sc.next();

        // 处理参数：将字符串转换为整数并验证范围
        int tempC = Integer.parseInt(parameters);
        if(tempC<2300 || tempC>7000){
            throw new IllegalArgumentException("色温值应在2300-7000之间");
        }

        // 赋值：保存接收者设备和色温参数
        this.receiver = receiver;
        this.color = tempC;
    }
    @Override
    public void setAttribute(Device receiver, String parameters) {
        this.receiver = receiver;
        this.color = Integer.parseInt(parameters);
    }
    /**
     * 执行设置色温命令
     * 1. 检查接收者是否存在
     * 2. 验证接收者是否为LightBulb类型
     * 3. 调用接收者的setColorTemp方法设置色温
     * 4. 打印执行信息
     * 5. 生成运行日志记录操作
     * @throws IllegalStateException 当接收者未设置时抛出
     * @throws IllegalArgumentException 当接收者不是LightBulb类型时抛出
     */
    @Override
    public void execute() {
        // 检查接收者是否已设置
        if(receiver == null){
            throw new IllegalStateException("接受者不存在！");
        }
        // 验证接收者类型是否为LightBulb
        if(!(receiver instanceof LightBulb)){
            //不能解析为LightBulb
            throw  new IllegalArgumentException("接受器类型错误，应为LightBulb！");
        }

        // 执行实际设置色温操作
        ((LightBulb)receiver).setColorTemp(color);
        //更新状态
        receiver.notifyDeviceStateChanged();
        // 打印命令执行信息
        System.out.println("Excuting command: setColor with parameters: "+color);
        System.out.println(receiver.getName()+" color set to "+color);

        // 创建并添加运行日志
        Date now = new Date();
        RunningLog log = new RunningLog(now, Mdescription+": "+color, RunningLog.Type.INFO, "");
        receiver.addRunningLog(log);
    }
    /**
     * 获取命令的描述信息
     * @return String 返回命令的静态描述字符串"setColor"
     */
    @Override
    public String getDescription() {
        return Mdescription;
    }
    /**
     * 获取当前命令的接收者设备对象
     * @return Device 返回当前设置的命令接收者设备实例，可能为null
     */
    @Override
    public Device getReceiver() {
        return receiver;
    }
    @Override
    public Command copy() {
        setColor command = new setColor();
        return command;
    }
}
