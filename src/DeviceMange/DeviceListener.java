package DeviceMange;

// 设备监听器接口(抽象观察者）
public  interface DeviceListener {
    void responseDeviceStateChanged(Device device);
}