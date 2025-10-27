package AutomaticationAndScene;

import DeviceMange.Device;


public class DeviceStatusTrigger implements Trigger{
    /**目标设备*/
    private Device device;
    /**触发状态*/
    private String condition;


    /**
     * 设备状态触发器的构造函数
     * @param device 目标设备对象，不能为null
     * @param condition 触发条件字符串，不能为null或空字符串
     * @throws IllegalStateException 当设备对象为null或条件字符串为null/空时抛出
     */
    public DeviceStatusTrigger(Device device, String condition) {
        // 参数有效性检查：设备和条件都不能为空
        if(device==null || condition == null || condition.isEmpty()){
            throw new IllegalStateException("device and condition can not be null or empty");
        }
        // 初始化设备引用和触发条件
        this.device = device;
        this.condition = condition;
    }

    /**
     * 获取当前触发器关联的目标设备对象
     * @return 当前关联的设备对象实例，不会返回null
     */
    public Device getDevice() {
        return device;
    }
    /**
     * 获取当前设备状态触发器设置的触发条件
     * @return 返回当前设置的触发条件字符串，保证不为null或空字符串
     */
    public String getCondition() {
        return condition;
    }

    /**
     * 设置目标设备对象
     * @param device 要设置的新设备对象，如果为null则不做任何操作
     */
    public void setDevice(Device device) {
        if(device == null) return;
        this.device = device;
    }
    /**
     * 设置设备状态触发器的触发条件
     * @param condition 要设置的新触发条件字符串，如果为null或空字符串则不做任何操作
     */
    public void setCondition(String condition) {
        // 检查输入条件是否有效，无效则直接返回
        if(condition == null || condition.isEmpty()) return;
        // 更新触发条件
        this.condition = condition;
    }


    /**
     * 评估触发器条件并执行相应操作
     * <p>
     * 当触发器条件满足时，执行预定义的自动化场景操作。
     * 当前实现仅输出执行信息
     * @implNote 该方法实现了 Trigger 接口的抽象方法
     * </p>
     */
    @Override
    public void evaluate() {
        System.out.println("设备状态触发器执行自动化场景。");
    }

}
