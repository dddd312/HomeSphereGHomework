package MyDeviceFactory;

import DeviceMange.Device;
import DeviceMange.Manufacturer;

public interface DeviceFactory {
    public Device createDevice(int deviceId, String name, Manufacturer m);
}
