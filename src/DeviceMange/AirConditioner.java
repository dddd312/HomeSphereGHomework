package DeviceMange;

import PowerMange.EnergyReporting;

import java.util.Date;


public class AirConditioner extends Device implements EnergyReporting {
    /**当前温度*/
    private double currTemp;
    /**目标温度*/
    private double targetTemp;
    /**功率(W)*/
    private double power;

    /**
     * 空调设备构造函数
     *
     * @param deviceId 设备唯一标识符
     * @param name 设备名称
     * @param m 设备制造商信息
     *
     * 初始化空调设备时，默认设置:
     * - 当前温度为26℃
     * - 目标温度为26℃
     * - 功率为800W
     */
    public AirConditioner(int deviceId, String name, Manufacturer m) {
        super(deviceId, name, m);
        this.currTemp = 26;
        this.targetTemp = 26;
        this.power = 800;
    }

    /**
     * 获取空调当前温度
     *
     * @return 返回当前温度值，单位为摄氏度(℃)
     */
    public double getCurrTemp() {
        return currTemp;
    }
    /**
     * 获取空调设定的目标温度
     *
     * @return 返回设定的目标温度值，单位为摄氏度(℃)
     */
    public double getTargetTemp() {
        return targetTemp;
    }

    /**
     * 设置空调当前温度
     *
     * @param currTemp 要设置的当前温度值，单位为摄氏度(℃)
     */
    public void setCurrTemp(double currTemp) {
        this.currTemp = currTemp;
    }
    /**
     * 设置空调的目标温度
     *
     * @param targetTemp 要设置的目标温度值，单位为摄氏度(℃)
     *                   该值将作为空调运行的目标温度
     */
    public void setTargetTemp(double targetTemp) {
        this.targetTemp = targetTemp;
    }
    /**
     * 设置空调的功率值
     *
     * @param power 要设置的功率值，单位为瓦特(W)
     *              如果传入的功率值为负数，则不做任何操作
     */
    public void setPower(double power) {
        if(power<0) return;  // 忽略负值功率输入
        this.power = power;  // 设置新的功率值
    }

    /**
     * 开启空调设备电源
     * <p>
     * 通过调用父类Device的setPowerStatus方法，
     * 将设备电源状态设置为开启(true)
     */
    @Override
    public void powerOn() {
        setPowerStatus(true);
    }

    /**
     * 关闭空调设备电源
     * <p>
     * 通过调用父类Device的setPowerStatus方法，
     * 将设备电源状态设置为关闭(false)
     */
    @Override
    public void powerOff() {
        setPowerStatus(false);
    }

    /**
     * 计算并返回空调在指定时间段内的能耗报告
     * <p>
     * 该方法实现了EnergyReporting接口，用于计算空调设备在给定时间范围内的能耗。
     * 能耗计算基于设备功率和运行时间，返回值为千瓦时(kWh)
     *
     * @param startTime 能耗统计开始时间，不能为null
     * @param endTime 能耗统计结束时间，不能为null
     * @return 返回计算得到的能耗值，单位为千瓦时(kWh)
     * @throws IllegalStateException 如果startTime或endTime为null，或者开始时间晚于结束时间
     */
    @Override
    public double getReport(Date startTime, Date endTime) {
        // 检查时间参数是否为null
        if(startTime == null || endTime == null){
            throw new IllegalStateException("startTime and endTime can not be null");
        }
        // 检查开始时间是否早于结束时间
        if(startTime.after(endTime)){
            throw new IllegalStateException("startTime must be before endTime");
        }
        // 计算能耗：(开始时间戳 + 结束时间戳) * 功率 / 1000
        return (startTime.getTime() + endTime.getTime())*power/1000;
    }

    /**
     * 获取空调设备的当前功率值
     * <p>
     * 该方法返回空调设备当前的功率设置值，
     * 单位为瓦特(W)
     *
     * @return 返回空调设备的当前功率值
     */
    @Override
    public double getPower() {
        return power;
    }


}
