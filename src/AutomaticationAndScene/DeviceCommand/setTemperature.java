package AutomaticationAndScene.DeviceCommand;

import DeviceMange.AirConditioner;
import DeviceMange.Device;
import PowerMange.RunningLog;

import java.util.Date;
import java.util.Scanner;

public class setTemperature implements Command{
    /**接收者*/
    Device receiver=null;
    /**参数*/
    double temperature;
    /**描述*/
    private static final String Mdescription = "setTemperature";

    /**
     * 构造方法
     */
    public setTemperature(){}
    /**
     * 设置命令接收者并获取温度参数
     * @param receiver 接收命令的设备对象
     * @throws IllegalArgumentException 当输入的温度值不在16.0-32.0范围内时抛出
     */
    @Override
    public void setReceiver(Device receiver){
        // 创建Scanner对象用于从控制台获取用户输入
        Scanner sc = new Scanner(System.in);

        // 获取参数
        System.out.print("输入温度值（小数16.0-32.0）：");
        // 读取用户输入的温度值字符串
        String parameters = sc.next();
        // 将字符串转换为double类型
        double tempT = Double.parseDouble(parameters);

        // 验证温度值是否在有效范围内
        if(tempT<16 || tempT>32){
            throw new IllegalArgumentException("温度值应在16.0-32.0之间");
        }

        // 设置参数
        this.receiver = receiver;
        // 将温度值转换为整数并保存
        this.temperature = (int)tempT;
    }
    @Override
    public void setAttribute(Device receiver, String parameters) {
        this.receiver = receiver;
        this.temperature = Double.parseDouble(parameters);
    }
    /**
     * 执行设置温度命令
     * 1. 检查接收者是否存在且类型正确
     * 2. 调用空调设备的设置目标温度方法
     * 3. 打印执行信息
     * 4. 生成运行日志记录操作
     * @throws IllegalStateException 当接收者未设置时抛出
     * @throws IllegalArgumentException 当接收者不是空调设备时抛出
     */
    @Override
    public void execute() {
        // 检查接收者是否已设置
        if(receiver==null){
            throw new IllegalStateException("接受者不存在！");
        }
        // 验证接收者是否为空调设备类型
        if(!(receiver instanceof AirConditioner)){
            throw new IllegalArgumentException("接受器类型错误，应为AirConditoner！");
        }

        // 执行设置目标温度操作
        ((AirConditioner)receiver).setTargetTemp(temperature);
        //更新状态
        receiver.notifyDeviceStateChanged();
        // 打印命令执行信息
        System.out.println("Excuting command: setTemperature with parameters: "+temperature);
        System.out.println(receiver.getName()+" target temperature set to "+temperature);

        // 创建并添加运行日志
        Date now = new Date();
        RunningLog log = new RunningLog(now, Mdescription+": "+temperature, RunningLog.Type.INFO, "");
        receiver.addRunningLog(log);
    }
    /**
     * 获取命令的描述信息
     * @return String 返回命令的静态描述字符串"setTemperature"
     */
    @Override
    public String getDescription() {
        return Mdescription;
    }
    /**
     * 获取命令的接收者设备对象
     * @return Device 返回当前命令的接收者设备对象，可能为null表示尚未设置接收者
     */
    @Override
    public Device getReceiver() {
        return receiver;
    }
    @Override
    public Command copy() {
        setTemperature command = new setTemperature();
        return command;
    }
}
