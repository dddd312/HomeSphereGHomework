package DeviceMange;

import PowerMange.RunningLog;

import java.util.ArrayList;


public abstract class Device {
    /**设备id*/
    private int deviceId;
    /**设备名称*/
    private String name;
    /**在线状态*/
    private boolean isOnline;
    /**电源状态*/
    private boolean powerStatus;
    /**厂商*/
    private Manufacturer manufacturer;
    /**运行日志列表*/
    private final ArrayList<RunningLog> runningLogs = new ArrayList<>();

    /**
     * 构造方法，用于初始化设备的基本信息
     * @param deviceId 设备唯一标识ID
     * @param name 设备名称
     * @param m 设备制造商信息，包含厂商详情
     *
     * 初始化时默认设置：
     * - 设备在线状态(isOnline)为true
     * - 电源状态(powerStatus)为false
     */
    public Device(int deviceId, String name, Manufacturer m) {
        if(m==null){
            throw new IllegalStateException("manufacturer can not be null");
        }
        this.deviceId = deviceId;
        this.name = name;
        this.isOnline = true;
        this.powerStatus = false;
        this.manufacturer = m;
    }

    /**
     * 获取设备ID
     * @return 返回设备的唯一标识ID
     */
    public int getDeviceId() {
        return deviceId;
    }
    /**
     * 获取设备名称
     * @return 返回设备的名称字符串
     */
    public String getName() {
        return name;
    }
    /**
     * 获取设备在线状态
     * @return 返回设备的在线状态，true表示在线，false表示离线
     */
    public boolean getIsOnline() {
        return isOnline;
    }
    /**
     * 获取设备电源状态
     * @return 返回设备的电源状态，true表示电源开启，false表示电源关闭
     */
    public boolean isPowerStatus() {
        return powerStatus;
    }

    /**
     * 设置设备ID
     * @param deviceId 要设置的设备唯一标识ID，必须为正整数
     */
    public void setDeviceId(int deviceId) {
        if(deviceId < 0) return;
        this.deviceId = deviceId;
    }
    /**
     * 设置设备名称
     * @param name 要设置的设备名称，不能为null或空字符串
     *             如果参数不合法，则保持原有名称不变
     */
    public void setName(String name) {
        if (name == null || name.isEmpty()) return;
        this.name = name;
    }
    /**
     * 设置设备在线状态
     * @param isOnline 要设置的在线状态，true表示设备在线，false表示设备离线
     */
    public void setOnline(boolean isOnline) {
        this.isOnline = isOnline;
    }
    /**
     * 设置设备电源状态
     * @param powerStatus 要设置的电源状态，true表示开启电源，false表示关闭电源
     */
    public void setPowerStatus(boolean powerStatus) {
        this.powerStatus = powerStatus;
    }

    //抽象方法
    public abstract void powerOn();
    public abstract void powerOff();

    /**
     * 重写toString方法，返回设备的字符串表示形式
     * @return 返回包含设备基本信息的字符串，格式为：
     *         "Device{deviceId=xxx, name='xxx', isOnline=xxx, powerStatus=xxx}"
     *         其中：
     *         - deviceId: 设备唯一标识ID
     *         - name: 设备名称
     *         - isOnline: 设备在线状态
     *         - powerStatus: 设备电源状态
     */
    @Override
    public String toString(){
        return "Device{" +
                "deviceId=" + deviceId +
                ", name='" + name + '\'' +
                ", isOnline=" + isOnline +
                ", powerStatus=" + powerStatus +
                "}";
    }
    /**
     * 重写equals方法，用于判断两个设备对象是否相等
     * @param o 要比较的对象，可以是任意类型
     * @return 返回比较结果：
     *         - true：表示两个对象是同一个引用 或 是相同类型的设备且设备ID相同
     *         - false：表示对象不是Device类型 或 设备ID不相同
     *
     * 比较规则：
     * 1. 首先检查是否是同一对象引用（地址相同）
     * 2. 然后检查对象类型是否为Device或其子类
     * 3. 最后比较两个设备的deviceId是否相同
     */
    @Override
    public boolean equals(Object o){
        // 检查是否是同一对象引用
        if(this == o) return true;
        // 检查对象类型是否为Device或其子类
        if(!(o instanceof Device)) return false;
        // 类型转换后比较设备ID
        Device t = (Device) o;
        return this.deviceId == t.deviceId;
    }


}
