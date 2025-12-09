package DeviceMange;


import com.alibaba.fastjson2.JSON;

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
    public  BathroomScale() {}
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
    /**
     * 执行体重秤设备的操作
     * <p>
     * 实现Device类的抽象方法，定义体重秤设备的具体操作行为。
     * 当前实现为简单的控制台输出操作标识信息
     */
    @Override
    public void operation() {
        System.out.println("体重秤Operation");
    }
    /**
     * 将体重秤设备对象转换为JSON格式的字符串
     * <p>
     * 使用FastJSON库的toJSONString方法，
     * 将当前BathroomScale对象序列化为JSON字符串
     *
     * @return 返回表示当前体重秤设备对象的JSON字符串，
     *         包含设备ID、名称、制造商信息等所有字段
     */
    @Override
    public String formatToJsonString() {
        return JSON.toJSONString(this);
    }
    /**
     * 从JSON字符串解析并创建智体重秤设备对象
     * <p>
     * 使用FastJSON库的parseObject方法，
     * 将JSON字符串反序列化为BathroomScale对象
     *
     * @param json 包含体重秤设备信息的JSON格式字符串
     * @return 返回解析后的BathroomScale设备对象
     * @see com.alibaba.fastjson2.JSON#parseObject(String, Class)
     */
    @Override
    public BathroomScale parseFromJsonString(String json) {
        return JSON.parseObject(json, BathroomScale.class);
    }

    /**
     * 重写toString方法，返回浴室秤设备的详细信息字符串表示
     *
     * @return String 返回包含设备信息的格式化字符串，格式为：
     *         "BathroomScale{deviceId=xxx, name='xxx', manufacturer=xxx, isOnline=xxx, powerStatus=xxx}"
     *         其中：
     *         - deviceId: 设备唯一标识符
     *         - name: 设备名称
     *         - manufacturer: 制造商信息(调用Manufacturer类的toString方法)
     *         - isOnline: 设备在线状态
     *         - powerStatus: 设备电源状态
     */
    @Override
    public String toString(){
        // 使用字符串拼接构建设备信息字符串
        // 包含设备ID、名称、制造商信息、在线状态和电源状态
        return "BathroomScale{" +
                "deviceId=" + getDeviceId() +
                ", name='" + getName() + '\'' +
                ", manufacturer=" + super.getManufacturer().toString() +
                ", isOnline=" + super.getIsOnline() +
                ", powerStatus=" + super.isPowerStatus() +
                "}";
    }

}
