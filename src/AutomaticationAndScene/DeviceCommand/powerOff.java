package AutomaticationAndScene.DeviceCommand;

import DeviceMange.Device;
import PowerMange.RunningLog;

import java.util.Date;

public class powerOff implements Command{
    /**接收者*/
    Device receiver;
    /**描述*/
    private static final String Mdescription = "powerOff";
    /**构造函数*/
    public powerOff(){}
    /**
     * 设置命令的接收者设备
     * @param receiver 要设置的设备对象，该设备将执行关机命令
     */
    @Override
    public void setReceiver(Device receiver){
        this.receiver = receiver;
    }
    @Override
    public void setAttribute(Device receiver, String parameters) {
        this.receiver = receiver;
    }
    /**
     * 执行关机命令
     * 1. 调用接收者设备的关机方法
     * 2. 打印执行信息到控制台
     * 3. 创建运行日志并添加到设备日志中
     */
    @Override
    public void execute() {
        // 调用接收者设备的关机方法
        receiver.powerOff();

        // 打印命令执行信息
        System.out.println("Excuting command: powerOff with parameters: ");
        System.out.println(receiver.getName()+" powered off");
        //更新状态
        receiver.notifyDeviceStateChanged();
        // 创建并添加运行日志
        Date now = new Date();  // 获取当前时间
        // 创建INFO级别的运行日志对象
        RunningLog log = new RunningLog(now, Mdescription, RunningLog.Type.INFO, "");
        // 将日志添加到设备的运行日志中
        receiver.addRunningLog(log);
    }
    /**
     * 获取当前命令的描述信息
     * @return 返回命令的描述字符串，此处固定返回"powerOff"
     */
    @Override
    public String getDescription() {
        return Mdescription;
    }
    /**
     * 获取当前命令的接收者设备对象
     * @return 返回当前命令关联的设备接收者对象
     */
    @Override
    public Device getReceiver() {
        return receiver;
    }
    @Override
    public Command copy() {
        powerOff command = new powerOff();
        return command;
    }
}
