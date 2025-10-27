package DeviceMange;


public class BathroomScale extends Device{
    /**体重*/
    private double bodyMass;
    /**电池百分比*/
    private int batteryLevel;

    /**
     * 构造方法，初始化浴室秤设备
     *
     * @param deviceId 设备唯一标识符
     * @param name 设备名称
     * @param m 设备制造商信息
     *
     * 初始化时默认设置：
     * - 体重(bodyMass)初始化为0
     * - 电池电量(batteryLevel)初始化为0
     */
    public BathroomScale(int deviceId, String name, Manufacturer m) {
        super(deviceId, name, m);
        this.bodyMass = 0;
        this.batteryLevel = 0;
    }

    /**
     * 获取当前测量的体重值
     *
     * @return double 返回当前记录的体重值，单位为千克(kg)
     */
    public double getBodyMass() {
        return bodyMass;
    }
    /**
     * 获取当前设备的电池电量百分比
     *
     * @return int 返回当前电池电量百分比，范围在0-100之间
     */
    public int getBatteryLevel() {
        return batteryLevel;
    }

    /**
     * 设置当前测量的体重值
     *
     * @param bodyMass 要设置的体重值，单位为千克(kg)
     *                 - 允许设置为任意非负双精度浮点数
     */
    public void setBodyMass(double bodyMass) {
        // 检查体重值是否为负数，如果是则忽略本次设置
        if(bodyMass < 0) return;
        // 更新当前记录的体重值
        this.bodyMass = bodyMass;
    }
    /**
     * 设置设备的电池电量百分比
     *
     * @param batteryLevel 要设置的电池电量百分比，范围应在0-100之间
     *                     - 如果输入值小于0或大于100，将忽略本次设置
     *                     - 当电量为0时，会自动调用powerOff()关闭设备
     */
    public void setBatteryLevel(int batteryLevel) {
        // 检查电量值是否在有效范围内(0-100)，不在范围内则直接返回
        if(batteryLevel < 0 || batteryLevel > 100) return;
        // 当电量为0时，自动关闭设备电源
        if(batteryLevel == 0) powerOff();
        // 更新当前电池电量
        this.batteryLevel = batteryLevel;
    }


    /**
     * 开启设备电源
     * - 通过调用父类的setPowerStatus方法将电源状态设置为true
     * - 继承自Device类的抽象方法实现
     */
    @Override
    public void powerOn() {
        setPowerStatus(true);
    }

    /**
     * 关闭设备电源
     * - 通过调用父类的setPowerStatus方法将电源状态设置为false
     * - 继承自Device类的抽象方法实现
     * - 当电池电量为0时，会自动调用此方法关闭设备（参见setBatteryLevel方法）
     */
    @Override
    public void powerOff() {
        setPowerStatus(false);
    }
}
