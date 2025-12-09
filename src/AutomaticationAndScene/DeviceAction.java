package AutomaticationAndScene;

import DeviceMange.*;
import PowerMange.RunningLog;

import java.util.Date;


public class DeviceAction {
    /**执行动作内容*/
    private String command;
    /**参数*/
    private String parameters;
    /**目标设备*/
    private Device device;

    /**
     * 构造方法，用于创建设备动作实例
     *
     * @param command 要执行的设备命令，如"powerOn"、"powerOff"等
     * @param parameters 命令执行所需的参数，如亮度值、温度值等
     * @param device 要执行动作的目标设备对象，必须是Device的子类实例
     *
     * @see LightBulb 灯泡设备实现类
     * @see AirConditioner 空调设备实现类
     * @see SmartLock 智能门锁实现类
     * @see BathroomScale 浴室秤实现类
     */
    public DeviceAction(String command, String parameters, Device device) {
        this.command = command;
        this.parameters = parameters;
        this.device = device;
    }

    /**
     * 获取设备动作的命令
     * @return String 返回当前设备动作要执行的命令字符串
     */
    public String getCommand() {
        return command;
    }
    /**
     * 获取设备动作的参数
     * @return String 返回当前设备动作的参数字符串，可能为空或包含具体参数值
     */
    public String getParameters() {
        return parameters;
    }
    /**
     * 获取当前设备动作关联的目标设备对象
     * @return Device 返回当前动作关联的设备对象，可能是LightBulb、AirConditioner等Device子类实例
     */
    public Device getDevice() {
        return device;
    }

    /**
     * 设置设备动作的命令
     * @param command 要设置的命令字符串，如果为null或空字符串则不做任何修改
     */
    public void setCommand(String command) {
        if(command == null || command.isEmpty()) return;
        this.command = command;
    }
    /**
     * 设置设备动作的参数
     * @param parameters 要设置的参数字符串，如果为null或空字符串则不做任何修改
     *                   <p>参数格式取决于具体设备命令，例如：
     *                   <li>对于灯泡亮度设置应为整数字符串"50"</li>
     *                   <li>对于空调温度设置应为浮点数字符串"26.5"</li>
     *                   <li>对于智能门锁状态设置应为布尔字符串"true"</li>
     */
    public void setParameters(String parameters) {
        if(parameters == null || parameters.isEmpty()) return;
        this.parameters = parameters;
    }
    /**
     * 设置当前设备动作关联的目标设备
     * @param device 要设置的目标设备对象，必须是Device的子类实例
     *               <p>如果传入null值，则不做任何修改</p>
     * @see LightBulb 灯泡设备实现类
     * @see AirConditioner 空调设备实现类
     * @see SmartLock 智能门锁实现类
     * @see BathroomScale 浴室秤实现类
     */
    public void setDevice(Device device) {
        if(device == null) return;
        this.device = device;
    }
    /**
     * 执行设备动作
     * <p>根据设备类型和命令调用相应的设备操作方法</p>
     * <p>处理流程：</p>
     * <ol>
     *   <li>判断设备类型（LightBulb/AirConditioner/SmartLock/BathroomScale）</li>
     *   <li>根据命令类型执行对应操作</li>
     *   <li>处理参数转换和异常情况</li>
     * </ol>
     */
    public void execute() {
        System.out.println("Executing command: "+command+" with parameters: "+parameters);
        System.out.print(device.getName()+" ");
        //判断设备类型（四个子类）
        if (device instanceof LightBulb) {
            switch (command) {
                case "powerOn":
                    device.powerOn();
                    //打印信息
                    System.out.println("powered on");
                    //生成日志
                    Date nowL1 = new Date();
                    RunningLog logL1 = new RunningLog(nowL1, command, RunningLog.Type.INFO, "");
                    device.addRunningLog(logL1);
                    break;
                case "powerOff":
                    device.powerOff();
                    System.out.println("powered off");
                    //生成日志
                    Date nowL2 = new Date();
                    RunningLog logL2 = new RunningLog(nowL2, command, RunningLog.Type.INFO, "");
                    device.addRunningLog(logL2);
                    break;
                case "setBrightness":
                    try {
                        if (parameters.isEmpty() || parameters == null) {
                            return;
                        }
                        int brightness = Integer.parseInt(parameters);
                        ((LightBulb) device).setBrightness(brightness);
                        //打印信息
                        System.out.println("brightness set to "+brightness);
                        //生成日志
                        Date nowL3 = new Date();
                        RunningLog logL3 = new RunningLog(nowL3, command+": "+parameters, RunningLog.Type.INFO, "");
                        device.addRunningLog(logL3);
                    } catch (NumberFormatException e) {
                        System.out.println("参数格式错误");
                    }
                    break;
                case "setColor":
                    try {
                        if (parameters.isEmpty() || parameters == null) {
                            return;
                        }
                        int colorTemp = Integer.parseInt(parameters);
                        ((LightBulb) device).setColorTemp(colorTemp);
                        //打印信息
                        System.out.println("color set to "+colorTemp);
                        //生成日志
                        Date nowL4 = new Date();
                        RunningLog logL4 = new RunningLog(nowL4, command+": "+parameters, RunningLog.Type.INFO, "");
                        device.addRunningLog(logL4);
                    } catch (NumberFormatException e) {
                        System.out.println("参数格式错误");
                    }
                    break;
                default:
                    System.out.println("命令不存在");
            }
        } else if (device instanceof AirConditioner) {
            switch (command) {
                case "powerOn":
                    device.powerOn();
                    //打印信息
                    System.out.println("powered on");
                    //生成日志
                    Date nowAC1 = new Date();
                    RunningLog logAC1 = new RunningLog(nowAC1, command, RunningLog.Type.INFO, "");
                    device.addRunningLog(logAC1);
                    break;
                case "powerOff":
                    device.powerOff();
                    //打印信息
                    System.out.println("powered off");
                    //生成日志
                    Date nowAC2 = new Date();
                    RunningLog logAC2 = new RunningLog(nowAC2, command, RunningLog.Type.INFO, "");
                    device.addRunningLog(logAC2);
                    break;
                case "setTemperature":
                    try {
                        if (parameters.isEmpty() || parameters == null) {
                            return;
                        }
                        double targetTemp = Double.parseDouble(parameters);
                        ((AirConditioner) device).setTargetTemp(targetTemp);
                        //打印信息
                        System.out.println("target temperature set to "+targetTemp);
                        //生成日志
                        Date nowAC3 = new Date();
                        RunningLog logAC3 = new RunningLog(nowAC3, command+": "+parameters, RunningLog.Type.INFO, "");
                        device.addRunningLog(logAC3);
                    } catch (NumberFormatException e) {
                        System.out.println("参数格式错误");
                    }
                    break;
                default:
                    System.out.println("命令不存在");


            }
        } else if (device instanceof SmartLock) {
            switch (command) {
                case "powerOn":
                    device.powerOn();
                    //打印信息
                    System.out.println("powered on");
                    //生成日志
                    Date nowSL1 = new Date();
                    RunningLog logSL1 = new RunningLog(nowSL1, command, RunningLog.Type.INFO, "");
                    device.addRunningLog(logSL1);
                    break;
                case "powerOff":
                    device.powerOff();
                    //打印信息
                    System.out.println("powered off");
                    //生成日志
                    Date nowSL2 = new Date();
                    RunningLog logSL2 = new RunningLog(nowSL2, command, RunningLog.Type.INFO, "");
                    device.addRunningLog(logSL2);
                    break;
                case "setLocked":
                    ((SmartLock) device).setLocked(Boolean.parseBoolean(parameters));
                    //打印信息
                    System.out.println("locked set to "+parameters);
                    //生成日志
                    Date nowSL3 = new Date();
                    RunningLog logSL3 = new RunningLog(nowSL3, command+": "+parameters, RunningLog.Type.INFO, "");
                    device.addRunningLog(logSL3);
                default:
                    System.out.println("命令不存在");
            }
        } else if (device instanceof BathroomScale) {
            switch (command) {
                case "powerOn":
                    device.powerOn();
                    //打印信息
                    System.out.println("powered on");
                    //生成日志
                    Date nowBS1 = new Date();
                    RunningLog logBS1 = new RunningLog(nowBS1, command, RunningLog.Type.INFO, "");
                    device.addRunningLog(logBS1);
                    break;
                case "powerOff":
                    device.powerOff();
                    //打印信息
                    System.out.println("powered off");
                    //生成日志
                    Date nowBS2 = new Date();
                    RunningLog logBS2 = new RunningLog(nowBS2, command, RunningLog.Type.INFO, "");
                    device.addRunningLog(logBS2);
                    break;
                default:
                    System.out.println("命令不存在");
            }
        }else{
            System.out.println("设备类型暂不支持");
        }
    }

}
