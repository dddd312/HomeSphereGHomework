package MyDeviceFactory;

import DeviceMange.Device;
import DeviceMange.Manufacturer;
import DeviceMange.SmartLock;

public class SmartLockFactory implements DeviceFactory{
    /**
     * 创建智能锁设备实例
     *
     * @param deviceId 设备ID
     * @param name 设备名称
     * @param m 制造商对象，如果为null则使用默认制造商
     * @return 返回创建的SmartLock设备实例
     */
    @Override
    public Device createDevice(int deviceId, String name, Manufacturer m) {
        // 如果制造商参数为空，使用默认的智能锁制造商
        if(m==null){
            m = new Manufacturer(2,"智能锁厂家","WIFI");
        }
        // 创建并返回新的智能锁实例
        return new SmartLock(deviceId, name, m);
    }
}
