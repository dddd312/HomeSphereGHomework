package DeviceMange;


public class SmartLock extends Device{
    /**是否上锁*/
    private boolean isLocked;
    /**电池百分比*/
private int batteryLevel;

    /**
     * 智能门锁构造函数
     *
     * @param deviceId 设备唯一标识ID
     * @param name 设备名称
     * @param m 设备制造商信息
     *
     * 初始化时会默认将门锁状态设为已上锁(true)
     * 继承父类Device的构造方法进行基础属性设置
     */
    public SmartLock(int deviceId, String name, Manufacturer m) {
        super(deviceId, name, m);
        this.isLocked = true;
    }

    /**
     * 获取门锁当前状态
     *
     * @return boolean 返回门锁状态，true表示已上锁，false表示未上锁
     */
    public boolean isLocked() {
        return isLocked;
    }
    /**
     * 获取智能门锁的当前电池电量百分比
     *
     * @return int 返回电池电量百分比，范围在0到100之间
     */
    public int getBatteryLevel() {
        return batteryLevel;
    }

    /**
     * 设置门锁的上锁状态
     *
     * @param isLocked 要设置的门锁状态，true表示上锁，false表示解锁
     */
    public void setLocked(boolean isLocked) {
        this.isLocked = isLocked;
    }
    /**
     * 设置智能门锁的电池电量百分比
     * <p>
     * 会对输入参数进行有效性检查：
     * 1. 当电量值不在0-100范围内时，不做任何操作直接返回
     * 2. 当电量值为0时，会自动触发关机操作
     * 3. 有效电量值会更新到电池状态中
     *
     * @param batteryLevel 要设置的电池电量百分比，有效范围为0-100
     */
    public void setBatteryLevel(int batteryLevel) {
        // 检查电量值是否在有效范围内，无效则直接返回
        if(batteryLevel < 0 || batteryLevel > 100) return;
        // 当电量为0时自动关机
        if(batteryLevel == 0) powerOff();
        // 更新电池电量状态
        this.batteryLevel = batteryLevel;
    }

    /**
     * 开启设备电源
     * <p>
     * 重写父类Device的powerOn方法，通过调用setPowerStatus方法
     * 将设备电源状态设置为开启(true)
     */
    @Override
    public void powerOn() {
        setPowerStatus(true);
    }

    /**
     * 关闭设备电源
     * <p>
     * 重写父类Device的powerOff方法，通过调用setPowerStatus方法
     * 将设备电源状态设置为关闭(false)
     * 当电池电量为0时也会自动调用此方法
     */
    @Override
    public void powerOff() {
        setPowerStatus(false);
    }

}
