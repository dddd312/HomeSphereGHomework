package DeviceMange;

import PowerMange.EnergyReporting;
import PowerMange.RunningLog;
import com.alibaba.fastjson2.JSON;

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
    public  LightBulb() {}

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
        if(brightness < 0 || brightness > 100) {
            throw new IllegalStateException("brightness must be between 0 and 100");
        }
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
     * 执行灯泡设备的默认操作
     * <p>
     * 该方法实现了设备的基本操作行为，当前实现为简单打印"电灯Operation"信息到控制台。
     * @see Device#operation()
     */
    @Override
    public void operation() {
        System.out.println("电灯Operation");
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
                sumPower += (log.getDateTime().getTime() - startTime.getTime())/3600000 * (power / 1000);
            }
            //后置判断关机，防止提前关机导致关机处的能耗未计算
            if(log.getEvent().equals("powerOff")) {
                isOn = false;
            }
        }
        return sumPower;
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
    /**
     * 将智能灯设备对象转换为JSON格式的字符串
     * <p>
     * 使用FastJSON库的toJSONString方法，
     * 将当前LightBulb对象序列化为JSON字符串
     *
     * @return 返回表示当前智能灯设备对象的JSON字符串，
     *         包含设备ID、名称、制造商信息等所有字段
     */
    @Override
    public String formatToJsonString() {
        return JSON.toJSONString(this);
    }
    /**
     * 从JSON字符串解析并创建智能灯设备对象
     * <p>
     * 使用FastJSON库的parseObject方法，
     * 将JSON字符串反序列化为LightBulb对象
     *
     * @param json 包含智能灯设备信息的JSON格式字符串
     * @return 返回解析后的LightBulb设备对象
     * @see com.alibaba.fastjson2.JSON#parseObject(String, Class)
     */
    @Override
    public LightBulb parseFromJsonString(String json) {
        return JSON.parseObject(json, LightBulb.class);
    }

    /**
     * 重写Object类的toString方法，返回灯泡设备的详细信息字符串
     *
     * @return 返回包含灯泡设备信息的字符串，格式为：
     *         LightBulb{deviceId=设备ID, name='设备名称', manufacturer=制造商信息,
     *         isOnline=在线状态, powerStatus=电源状态}
     *         其中：
     *         1. deviceId - 从父类继承的设备唯一标识符
     *         2. name - 从父类继承的设备名称
     *         3. manufacturer - 从父类继承的制造商信息(调用其toString方法)
     *         4. isOnline - 从父类继承的设备在线状态
     *         5. powerStatus - 从父类继承的设备电源状态
     */
    @Override
    public String toString(){
        return "LightBulb{" +
                "deviceId=" + getDeviceId() +
                ", name='" + getName() + '\'' +
                ", manufacturer=" + super.getManufacturer().toString() +
                ", isOnline=" + super.getIsOnline() +
                ", powerStatus=" + super.isPowerStatus() +
                "}";
    }



}
