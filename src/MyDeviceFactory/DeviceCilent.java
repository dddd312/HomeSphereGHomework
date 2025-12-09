package MyDeviceFactory;


import java.util.HashMap;
import java.util.Map;

public class DeviceCilent {
    private static final Map<String, DeviceFactory> FACTORY_MAP;
    static{
        FACTORY_MAP = new HashMap<>();
        FACTORY_MAP.put("1", new AirConditionerFactory());
        FACTORY_MAP.put("2", new LightBulbFactory());
        FACTORY_MAP.put("3", new SmartLockFactory());
        FACTORY_MAP.put("4", new BathroomScaleFactory());
    }
    /**
     * 根据设备类型获取对应的设备工厂
     *
     * @param type 设备类型字符串（"1"-空调，"2"-灯泡，"3"-智能锁，"4"-浴室秤）
     * @return 对应的设备工厂实例
     * @throws IllegalArgumentException 当输入的类型不存在时抛出异常
     */
    public static DeviceFactory getFactory(String type){
        //获取目标，去除误输入的空格
        DeviceFactory factory = FACTORY_MAP.get(type.trim());
        // 检查工厂是否存在，不存在则抛出异常
        if(factory == null){
            throw new IllegalArgumentException("无效设备选择！");
        }
        return factory;
    }
}
