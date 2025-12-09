package MyDeviceFactory;

import DeviceMange.Device;
import DeviceMange.LightBulb;
import DeviceMange.Manufacturer;

public class LightBulbFactory implements DeviceFactory{
    /**
     * 创建并返回一个灯泡设备实例
     *
     * @param deviceId 设备ID，用于唯一标识设备
     * @param name 设备名称
     * @param m 设备制造商，如果为null会使用默认制造商
     * @return 新创建的LightBulb设备实例
     */
    @Override
    public Device createDevice(int deviceId, String name, Manufacturer m) {
        // 如果制造商参数为null，使用默认的灯泡制造商
        if(m==null){
            m = new Manufacturer(3,"灯泡厂家","WIFI");
        }
        // 创建并返回新的灯泡设备实例
        return new LightBulb(deviceId, name, m);
    }
}
