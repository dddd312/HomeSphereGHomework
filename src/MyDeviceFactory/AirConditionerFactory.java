package MyDeviceFactory;

import DeviceMange.AirConditioner;
import DeviceMange.Device;
import DeviceMange.Manufacturer;

public class AirConditionerFactory implements  DeviceFactory{
    /**
     * 创建空调设备实例
     * @param deviceId 设备ID
     * @param name 设备名称
     * @param m 制造商对象，如果为null会使用默认制造商
     * @return 返回创建的空调设备实例
     */
    @Override
    public Device createDevice(int deviceId, String name, Manufacturer m) {
        if(m==null){
            m = new Manufacturer(1,"空调厂家","WIFI");
        }
        return new AirConditioner(deviceId, name, m);
    }
}
