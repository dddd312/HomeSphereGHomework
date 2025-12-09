package MyDeviceFactory;

import DeviceMange.BathroomScale;
import DeviceMange.Device;
import DeviceMange.Manufacturer;

public class BathroomScaleFactory implements DeviceFactory{
    /**
     * 创建浴室体重秤设备实例
     * @param deviceId 设备ID
     * @param name 设备名称
     * @param m 制造商对象，如果为null则使用默认制造商
     * @return 返回创建的浴室体重秤设备实例
     */
    @Override
    public Device createDevice(int deviceId, String name, Manufacturer m) {
        // 如果制造商参数为空，使用默认的浴室体重秤制造商
        if(m==null){
            m = new Manufacturer(4,"体重秤厂家","WIFI");
        }
        // 创建并返回新的浴室体重秤实例
        return new BathroomScale(deviceId, name, m);
    }
}
