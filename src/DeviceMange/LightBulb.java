package DeviceMange;

import PowerMange.EnergyReporting;

import java.util.Date;


public class LightBulb extends Device implements EnergyReporting {
    /**功率*/
    private double power;
    /**亮度*/
    private int brightness;
    /**色温*/
    private int colorTemp;

    /**
     * 灯泡设备的构造方法
     *
     * @param deviceId 设备唯一标识符
     * @param name 设备名称
     * @param m 设备制造商信息
     *
     * 初始化灯泡的默认参数：
     * 1. 功率默认为30瓦
     * 2. 亮度默认为300流明
     * 3. 色温默认为4000K(中性白光)
     */
    public LightBulb(int deviceId, String name, Manufacturer m) {
        super(deviceId, name, m);  // 调用父类Device的构造方法
        this.power = 30;          // 设置默认功率
        this.brightness = 300;     // 设置默认亮度
        this.colorTemp = 4000;     // 设置默认色温
    }

    /**
     * 获取当前灯泡的亮度值
     *
     * @return 返回当前灯泡的亮度值，单位为流明(lumen)
     */
    public int getBrightness() {
        return brightness;
    }
    /**
     * 获取当前灯泡的色温值
     *
     * @return 返回当前灯泡的色温值，单位为开尔文(K)
     */
    public int getColorTemp() {
        return colorTemp;
    }

    /**
     * 设置灯泡的功率值
     *
     * @param power 要设置的功率值（单位：瓦）
     *              如果传入的功率值为负数，则不做任何操作
     */
    public void setPower(double power) {
        if(power<0) return;
        this.power = power;
    }
    /**
     * 设置灯泡的亮度值
     *
     * @param brightness 要设置的亮度值（单位：流明）
     *                   如果传入的亮度值为负数，则不做任何操作
     */
    public void setBrightness(int brightness) {
        if(brightness < 0 ) return;  // 亮度值有效性检查，避免负值
        this.brightness = brightness;  // 设置新的亮度值
    }
    /**
     * 设置灯泡的色温值
     *
     * @param colorTemp 要设置的色温值（单位：开尔文K）
     *                  如果传入的色温值为负数，则不做任何操作
     */
    public void setColorTemp(int colorTemp) {
        if(colorTemp < 0 ) return;  // 色温值有效性检查，避免负值
        this.colorTemp = colorTemp;  // 设置新的色温值
    }

    /**
     * 打开灯泡电源
     * 通过调用父类Device的setPowerStatus方法将电源状态设置为true
     * 实现EnergyReporting接口的powerOn方法
     */
    @Override
    public void powerOn() {
        setPowerStatus(true);
    }
    /**
     * 关闭灯泡电源
     * 通过调用父类Device的setPowerStatus方法将电源状态设置为false
     * 实现EnergyReporting接口的powerOff方法
     */
    @Override
    public void powerOff() {
        setPowerStatus(false);
    }

    /**
     * 获取灯泡在指定时间范围内的能耗报告
     * 当前为简单实现，直接返回0，后续可根据实际能耗计算逻辑完善
     *
     * @param startTime 能耗统计开始时间
     * @param endTime 能耗统计结束时间
     * @return 返回灯泡在指定时间范围内的能耗值（单位：千瓦时）
     *         当前版本固定返回0，需后续实现具体能耗计算逻辑
     */
    @Override
    public double getReport(Date startTime, Date endTime) {
        return 0;
    }
    /**
     * 获取灯泡的当前功率值
     *
     * @return 返回灯泡的当前功率值，单位为瓦(W)
     */
    @Override
    public double getPower(){
        return power;
    }


}
