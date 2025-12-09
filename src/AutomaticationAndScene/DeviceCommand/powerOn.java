package AutomaticationAndScene.DeviceCommand;

import DeviceMange.Device;
import PowerMange.RunningLog;

import java.util.Date;

public class powerOn implements  Command{
    /**接收者*/
    Device receiver;
    /**描述*/
    private static final String Mdescription = "powerOn";
    /**构造方法*/
    public powerOn(){}
    /**
     * 设置命令接收者（设备对象）
     * @param receiver 要设置的设备接收者对象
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
     * 执行设备开机命令
     * 1. 调用接收者设备的开机方法
     * 2. 打印执行信息到控制台
     * 3. 生成并添加运行日志到设备
     */
    @Override
    public void execute() {
        receiver.powerOn();
        //更新状态
        receiver.notifyDeviceStateChanged();
        //打印信息
        System.out.println("Excuting command: powerOn with parameters: ");
        System.out.println(receiver.getName()+" powered on");
        //生成日志
        Date now = new Date();
        RunningLog log = new RunningLog(now, Mdescription, RunningLog.Type.INFO, "");
        receiver.addRunningLog(log);
    }
    /**
     * 获取命令的描述信息
     * @return String 返回命令的描述字符串
     */
    @Override
    public String getDescription() {
        return Mdescription;
    }
    /**
     * 获取当前命令的接收者设备对象
     * @return Device 返回当前命令关联的设备接收者对象
     */
    @Override
    public Device getReceiver() {
        return receiver;
    }
    @Override
    public Command copy() {
        powerOn command = new powerOn();
        return command;
    }
}
