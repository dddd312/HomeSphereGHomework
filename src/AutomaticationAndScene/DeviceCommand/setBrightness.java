package AutomaticationAndScene.DeviceCommand;

import DeviceMange.Device;
import DeviceMange.LightBulb;
import PowerMange.RunningLog;

import java.util.Date;
import java.util.Scanner;

public class setBrightness implements Command{
    /**接收者*/
    Device receiver=null;
    /**参数*/
    int brightness;
    /**描述*/
    private static final String Mdescription = "setBrightness";

    /**
     * 构造方法
     */
    public setBrightness(){}
    /**
     * 设置命令接收者并获取亮度参数
     * 该方法会从标准输入读取用户输入的亮度值，并进行有效性验证
     * @param receiver 命令接收者设备对象
     * @throws IllegalArgumentException 当输入的亮度值不在0-100范围内时抛出
     */
    @Override
    public void setReceiver(Device receiver){
        // 创建Scanner对象用于读取用户输入
        Scanner sc = new Scanner(System.in);

        // 获取参数：提示用户输入亮度值
        System.out.print("输入亮度值（整形0-100）：");
        String parameters = sc.next();

        // 将用户输入的字符串转换为整数
        int tempB = Integer.parseInt(parameters);

        // 验证亮度值是否在有效范围内
        if(tempB<0 || tempB>100){
            throw new IllegalArgumentException("亮度值应在0-100之间");
        }

        // 设置接收者和亮度参数
        this.receiver = receiver;
        this.brightness = tempB;
    }
    @Override
    public void setAttribute(Device receiver, String parameters) {
        this.receiver = receiver;
        this.brightness = Integer.parseInt(parameters);
    }
    /**
     * 执行设置亮度命令
     * 该方法会验证接收者状态，设置灯泡亮度，并记录操作日志
     * @throws IllegalStateException 当接收者未设置时抛出
     * @throws IllegalArgumentException 当接收者不是LightBulb类型时抛出
     */
    @Override
    public void execute() {
        // 检查接收者是否已设置
        if(receiver == null){
            throw new IllegalStateException("接受者不存在！");
        }
        // 验证接收者是否为灯泡类型
        if(!(receiver instanceof LightBulb)){
            //不能解析为LightBulb
            throw  new IllegalArgumentException("接受器类型错误，应为LightBulb！");
        }

        // 执行实际亮度设置操作
        ((LightBulb)receiver).setBrightness(brightness);
        //更新状态
        receiver.notifyDeviceStateChanged();
        // 打印操作信息到控制台
        System.out.println("Excuting command: setBrightness with parameters: "+brightness);
        System.out.println(receiver.getName()+" brightness set to "+brightness);

        // 创建并添加运行日志
        Date now = new Date();
        RunningLog log = new RunningLog(now, Mdescription+": "+brightness, RunningLog.Type.INFO, "");
        receiver.addRunningLog(log);
    }
    /**
     * 获取命令的描述信息
     * 该方法返回该命令的静态描述字符串
     * @return String 返回命令的描述信息，此处固定为"setBrightness"
     */
    @Override
    public String getDescription() {
        return Mdescription;
    }
    /**
     * 获取命令的接收者设备对象
     * 该方法返回当前命令所关联的设备接收者
     * @return Device 返回当前命令的接收者设备对象，可能为null
     */
    @Override
    public Device getReceiver() {
        return receiver;
    }
    @Override
    public Command copy() {
        setBrightness command = new setBrightness();
        return command;
    }
}
