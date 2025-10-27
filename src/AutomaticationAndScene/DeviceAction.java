package AutomaticationAndScene;

import DeviceMange.*;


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
        //判断设备类型（四个子类）
        if (device instanceof LightBulb) {
            switch (command) {
                case "powerOn":
                    device.powerOn();
                    break;
                case "powerOff":
                    device.powerOff();
                    break;
                case "setBrightness":
                    try {
                        if (parameters.isEmpty() || parameters == null) {
                            return;
                        }
                        int brightness = Integer.parseInt(parameters);
                        ((LightBulb) device).setBrightness(brightness);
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
                    break;
                case "powerOff":
                    device.powerOff();
                    break;
                case "setTemperature":
                    try {
                        if (parameters.isEmpty() || parameters == null) {
                            return;
                        }
                        double targetTemp = Double.parseDouble(parameters);
                        ((AirConditioner) device).setTargetTemp(targetTemp);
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
                    break;
                case "powerOff":
                    device.powerOff();
                    break;
                case "setLocked":
                    ((SmartLock) device).setLocked(Boolean.parseBoolean(parameters));
                default:
                    System.out.println("命令不存在");
            }
        } else if (device instanceof BathroomScale) {
            switch (command) {
                case "powerOn":
                    device.powerOn();
                    break;
                case "powerOff":
                    device.powerOff();
                    break;
                default:
                    System.out.println("命令不存在");
            }
        }else{
            System.out.println("设备类型暂不支持");
        }
    }

}
