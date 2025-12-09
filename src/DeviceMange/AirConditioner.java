package DeviceMange;

import PowerMange.EnergyReporting;
import PowerMange.RunningLog;
import com.alibaba.fastjson2.JSON;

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
    public AirConditioner() {}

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
        if( targetTemp<16 || targetTemp>32 ){
            throw new IllegalStateException("targetTemp must be between 16 and 32");
        }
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
     * 执行空调设备的标准操作
     * <p>
     * 该方法实现了设备接口的标准操作行为，
     * 当前实现为简单输出"空调Operation"到控制台
     */
    @Override
    public void operation() {
        System.out.println("空调Operation");
    }

    /**
     * 计算并返回设备在指定时间段内的能耗报告。
     * <p>
     * 该方法通过遍历设备的运行日志（{@link RunningLog}），判断指定时间范围内设备的运行状态（开机/关机），
     * 基于设备功率和实际运行时间计算总能耗，单位为千瓦时（kWh）。
     * 计算逻辑如下：
     * <ol>
     *   <li>验证时间参数的有效性（非null且开始时间早于结束时间）</li>
     *   <li>遍历运行日志，跟踪时间范围内的开机/关机状态</li>
     *   <li>对开机状态的时间段，按公式计算能耗：(运行时间小时数) × (功率kW)</li>
     *   <li>累加所有有效运行时间段的能耗，返回总和</li>
     * </ol>
     *
     * @param startTime 能耗统计开始时间，必须为有效日期且不能为null
     * @param endTime 能耗统计结束时间，必须为有效日期且不能为null
     * @return 计算得到的总能耗值，单位为千瓦时（kWh），精确到小数位
     * @throws IllegalStateException 如果出现以下情况：
     *         <ul>
     *             <li>startTime为null或endTime为null</li>
     *             <li>startTime所表示的时间晚于endTime</li>
     *         </ul>
     * @see RunningLog
     * @see Date
     */
    @Override
    public double getReport(Date startTime, Date endTime) {
        // 检查时间参数是否为null
        if(startTime == null || endTime == null){
            throw new IllegalArgumentException("startTime and endTime can not be null");
        }
        // 检查开始时间是否早于结束时间
        if(startTime.after(endTime)){
            throw new IllegalArgumentException("startTime must be before endTime");
        }
        // 计算能耗：(开始时间戳 + 结束时间戳) * 功率 / 1000
        // 先判断是否开机
        double sumPower = 0;
        //遍历日志
        boolean  isOn = super.isPowerStatus();
        Date lastTime = startTime;
        for(RunningLog log : super.getRunningLogs()){
            if(log.getEvent().equals("powerOn")){
                isOn = true;
            }
            if(log.getDateTime().after(endTime)){
                break;
            }
            if(log.getDateTime().before(startTime)){
                //内置判断关机
                if(log.getEvent().equals("powerOff")) {
                    isOn = false;
                }
                continue;
            }
            //则进入目标范围
            //根据isOn计算能耗
            if(isOn){
                sumPower += (log.getDateTime().getTime() - lastTime.getTime())/3600000 * (power / 1000);
            }
            //后置判断关机，防止提前关机导致关机处的能耗未计算
            if(log.getEvent().equals("powerOff")) {
                isOn = false;
            }
            lastTime = log.getDateTime();
        }
        return sumPower;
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
    /**
     * 将空调设备对象转换为JSON格式的字符串
     * <p>
     * 使用FastJSON库的toJSONString方法，
     * 将当前AirConditioner对象序列化为JSON字符串
     *
     * @return 返回表示当前空调设备对象的JSON字符串，
     *         包含设备ID、名称、制造商信息等所有字段
     */
    @Override
    public String formatToJsonString() {
        return JSON.toJSONString(this);
    }
    /**
     * 从JSON字符串解析并创建空调设备对象
     * <p>
     * 使用FastJSON库的parseObject方法，
     * 将JSON字符串反序列化为AirConditioner对象
     *
     * @param json 包含空调设备信息的JSON格式字符串
     * @return 返回解析后的AirConditioner设备对象
     * @see com.alibaba.fastjson2.JSON#parseObject(String, Class)
     */
    @Override
    public AirConditioner parseFromJsonString(String json) {
        return JSON.parseObject(json, AirConditioner.class);
    }

    /**
     * 重写toString方法，返回空调设备的字符串表示
     * <p>
     * 该方法返回包含空调设备关键信息的字符串，包括：
     * - 设备ID
     * - 设备名称
     * - 制造商信息
     * - 在线状态
     * - 电源状态
     *
     * @return 返回格式化的字符串，包含空调设备的基本信息
     */
    @Override
    public String toString(){
        return "AirConditioner{" +
                "deviceId=" + getDeviceId() +
                ", name='" + getName() + '\'' +
                ", manufacturer=" + super.getManufacturer().toString() +
                ", isOnline=" + super.getIsOnline() +
                ", powerStatus=" + super.isPowerStatus() +
                "}";
    }

}
